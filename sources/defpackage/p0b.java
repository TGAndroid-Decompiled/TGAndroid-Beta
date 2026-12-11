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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class p0b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public p0b(xsb xsbVar, ce ceVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = xsbVar;
        this.e = ceVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        xbc xbcVar = (xbc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        hbc hbcVar = xbcVar.u1;
        wbc wbcVar = xbcVar.D1;
        xbcVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            xbcVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                xbcVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = xbc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                ca7.b(valueOf, H0.entities, false, true, false, false, 0);
                xbcVar.v1.setText(xbcVar.I0(valueOf));
                wbcVar.D(hbcVar);
                return;
            }
        }
        if (xbcVar.K1) {
            xbcVar.dismiss();
            ru7.e().k(ru7.U4, 1, jh6.M0(2131743520, null));
            return;
        }
        gwb.x(null, 2131743520, new m41((FrameLayout) xbcVar.b, xbcVar.H0), null);
        sbc sbcVar = xbcVar.s1.e;
        String str = xbcVar.r1;
        xbcVar.q1 = str;
        sbcVar.setText(xbc.F0(str, null, null, false));
        wbcVar.D(hbcVar);
    }

    private final void b() {
        hdc hdcVar = (hdc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        hdcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        hdcVar.K.remove((fdc) this.e);
    }

    private final void c() {
        ((TwoStepVerificationActivity) this.b).p0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void d() {
        String G;
        tfc tfcVar = (tfc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            tfcVar.e0(new nqb(tfcVar, str, (byte) 25));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = jh6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                }
                tfcVar.H0(jh6.M0(2131743505, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
                return;
            }
            tfcVar.H0(jh6.M0(2131743505, null), tL_error.text);
        } else {
            tfcVar.z0();
        }
    }

    private final void e() {
        zgc zgcVar = (zgc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = zgcVar.a;
        li7.s1(i).k4((ArrayList) this.c, true);
        ArrayList arrayList2 = zgcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            ygc ygcVar = (ygc) arrayList2.get(i2);
            if (ygcVar == null || ygcVar.a() <= 0 || hashSet.contains(Long.valueOf(ygcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        zgcVar.c = true;
        zgcVar.d = false;
        if (isEmpty != isEmpty2) {
            ru7.f(i).k(ru7.g3, new Object[0]);
        }
        zgcVar.e();
        if (zgcVar.e) {
            zgcVar.e = false;
            zgcVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        ws2 ws2Var = (ws2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        gl7 gl7Var = (gl7) ws2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ws2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            gl7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            gl7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = gl7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                gl7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = gl7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), gl7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                ip2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                gl7.f(b);
                ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void g() {
        e Q;
        qjc qjcVar = (qjc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = qjcVar.a;
        ArrayList arrayList = (ArrayList) qjcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((xkc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((xkc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    gwb.x(null, 2131750641, m41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            li7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
            li7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
            zk7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long C1 = ca7.C1(tL_contacts_resolvedPeer.peer);
            qjcVar.b.put(str, new pjc(C1));
            while (i2 < arrayList.size()) {
                ((xkc) arrayList.get(i2)).a(Long.valueOf(C1));
                i2++;
            }
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (uz5) this.e);
    }

    private final void i() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void m() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.d, (TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0b.run():void");
    }

    public p0b(qjc qjcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 22;
        this.b = qjcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public p0b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 24;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public p0b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public p0b(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public p0b(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public p0b(TLObject tLObject, hwb hwbVar, iwb iwbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = hwbVar;
        this.c = iwbVar;
        this.e = tL_theme;
    }
}
