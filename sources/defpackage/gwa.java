package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.widget.FrameLayout;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gwa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gwa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        s6c s6cVar = (s6c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        c6c c6cVar = s6cVar.y1;
        r6c r6cVar = s6cVar.H1;
        s6cVar.l1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            s6cVar.U0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                s6cVar.O1 = false;
                TLRPC.TL_textWithEntities M0 = s6c.M0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                s67.b(valueOf, M0.entities, false, true, false, false, 0);
                s6cVar.z1.setText(s6cVar.N0(valueOf));
                r6cVar.D(c6cVar);
                return;
            }
        }
        if (s6cVar.O1) {
            s6cVar.dismiss();
            op7.e().k(op7.S4, 1, nd6.M0(2131743569, null));
            return;
        }
        yqb.x(null, 2131743569, new d41((FrameLayout) s6cVar.b, s6cVar.J0), null);
        n6c n6cVar = s6cVar.w1.e;
        String str = s6cVar.v1;
        s6cVar.u1 = str;
        n6cVar.setText(s6c.K0(str, null, null));
        r6cVar.D(c6cVar);
    }

    private final void b() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void c() {
        String G;
        rac racVar = (rac) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
            racVar.l0(new mac(racVar, str, (byte) 0));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = nd6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = nd6.G(intValue / 60, "Minutes", new Object[0]);
                }
                racVar.L0(nd6.M0(2131743554, null), nd6.a0("FloodWaitTime", null, 2131750614, G));
                return;
            }
            racVar.L0(nd6.M0(2131743554, null), tL_error.text);
        } else {
            racVar.D0();
        }
    }

    private final void d() {
        xbc xbcVar = (xbc) this.b;
        HashSet hashSet = (HashSet) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        int i = xbcVar.a;
        ye7.t1(i).k4((ArrayList) this.d, true);
        ArrayList arrayList2 = xbcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            wbc wbcVar = (wbc) arrayList2.get(i2);
            if (wbcVar == null || wbcVar.a() <= 0 || hashSet.contains(Long.valueOf(wbcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        xbcVar.c = true;
        xbcVar.d = false;
        if (isEmpty != isEmpty2) {
            op7.f(i).k(op7.e3, new Object[0]);
        }
        xbcVar.e();
        if (xbcVar.e) {
            xbcVar.e = false;
            xbcVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        je4 je4Var = (je4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        uh7 uh7Var = (uh7) je4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) je4Var.g;
        if (((String) atomicMarkableReference.getReference()) != null) {
            uh7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            uh7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = uh7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                uh7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = uh7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), uh7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                po2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                uh7.f(b);
                po2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                po2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void f() {
        e Q;
        mec mecVar = (mec) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = mecVar.a;
        ArrayList arrayList = (ArrayList) mecVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((rfc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((rfc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    yqb.x(null, 2131750615, d41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            ye7.t1(i).k4(tL_contacts_resolvedPeer.users, false);
            ye7.t1(i).d4(tL_contacts_resolvedPeer.chats, false);
            nh7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long B1 = s67.B1(tL_contacts_resolvedPeer.peer);
            mecVar.b.put(str, new lec(B1));
            while (i2 < arrayList.size()) {
                ((rfc) arrayList.get(i2)).a(Long.valueOf(B1));
                i2++;
            }
        }
    }

    private final void g() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (bw5) this.e);
    }

    private final void h() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
    }

    private final void i() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TL_phone.exportGroupCallInvite) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwa.run():void");
    }

    public gwa(Object obj, ArrayList arrayList, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
        this.e = obj3;
    }
}
