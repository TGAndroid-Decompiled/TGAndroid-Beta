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
public final class dxa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dxa(opb opbVar, hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = opbVar;
        this.e = hdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        r8c r8cVar = (r8c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        b8c b8cVar = r8cVar.u1;
        q8c q8cVar = r8cVar.D1;
        r8cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            r8cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                r8cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = r8c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                z77.b(valueOf, G0.entities, false, true, false, false, 0);
                r8cVar.v1.setText(r8cVar.H0(valueOf));
                q8cVar.D(b8cVar);
                return;
            }
        }
        if (r8cVar.K1) {
            r8cVar.dismiss();
            kr7.e().k(kr7.S4, 1, ue6.M0(2131743593, null));
            return;
        }
        ksb.y(null, 2131743593, new p31((FrameLayout) r8cVar.b, r8cVar.H0), null);
        m8c m8cVar = r8cVar.s1.e;
        String str = r8cVar.r1;
        r8cVar.q1 = str;
        m8cVar.setText(r8c.E0(str, null, null));
        q8cVar.D(b8cVar);
    }

    private final void b() {
        aac aacVar = (aac) this.b;
        z77 z77Var = (z77) this.c;
        h21 h21Var = (h21) this.d;
        z77Var.k.originalLanguage = "und";
        aacVar.getMessagesStorage().Z1(h21Var.a, z77Var.k);
        aacVar.L.remove(h21Var);
        ((cq2) this.e).a("und");
    }

    private final void c() {
        aac aacVar = (aac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        aacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        aacVar.J.remove((y9c) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        pcc pccVar = (pcc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            pccVar.k0(new ubc(pccVar, str, (byte) 3));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ue6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ue6.G(intValue / 60, "Minutes", new Object[0]);
                }
                pccVar.K0(ue6.M0(2131743578, null), ue6.a0("FloodWaitTime", null, 2131750638, G));
                return;
            }
            pccVar.K0(ue6.M0(2131743578, null), tL_error.text);
        } else {
            pccVar.C0();
        }
    }

    private final void f() {
        vdc vdcVar = (vdc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = vdcVar.a;
        fg7.s1(i).j4((ArrayList) this.c, true);
        ArrayList arrayList2 = vdcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            udc udcVar = (udc) arrayList2.get(i2);
            if (udcVar == null || udcVar.a() <= 0 || hashSet.contains(Long.valueOf(udcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        vdcVar.c = true;
        vdcVar.d = false;
        if (isEmpty != isEmpty2) {
            kr7.f(i).k(kr7.e3, new Object[0]);
        }
        vdcVar.e();
        if (vdcVar.e) {
            vdcVar.e = false;
            vdcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        as2 as2Var = (as2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        bj7 bj7Var = (bj7) as2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) as2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            bj7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            bj7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = bj7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                bj7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = bj7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), bj7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                lo2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                bj7.f(b);
                lo2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                lo2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        kgc kgcVar = (kgc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = kgcVar.a;
        ArrayList arrayList = (ArrayList) kgcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((phc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((phc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    ksb.y(null, 2131750639, p31.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            fg7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
            fg7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
            ui7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long B1 = z77.B1(tL_contacts_resolvedPeer.peer);
            kgcVar.b.put(str, new jgc(B1));
            while (i2 < arrayList.size()) {
                ((phc) arrayList.get(i2)).a(Long.valueOf(B1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (hx5) this.e);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    private final void m() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dxa.run():void");
    }

    public dxa(kgc kgcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = kgcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public dxa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public dxa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public dxa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public dxa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public dxa(TLObject tLObject, xsb xsbVar, ysb ysbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = xsbVar;
        this.c = ysbVar;
        this.e = tL_theme;
    }
}
