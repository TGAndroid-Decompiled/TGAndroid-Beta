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
public final class aya implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public aya(mqb mqbVar, qd qdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = mqbVar;
        this.e = qdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        p9c p9cVar = (p9c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        z8c z8cVar = p9cVar.u1;
        o9c o9cVar = p9cVar.D1;
        p9cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            p9cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                p9cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = p9c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                u87.b(valueOf, G0.entities, false, true, false, false, 0);
                p9cVar.v1.setText(p9cVar.H0(valueOf));
                o9cVar.D(z8cVar);
                return;
            }
        }
        if (p9cVar.K1) {
            p9cVar.dismiss();
            es7.e().k(es7.S4, 1, qf6.M0(2131743584, null));
            return;
        }
        zzb.x(null, 2131743584, new c41((FrameLayout) p9cVar.b, p9cVar.H0), null);
        k9c k9cVar = p9cVar.s1.e;
        String str = p9cVar.r1;
        p9cVar.q1 = str;
        k9cVar.setText(p9c.E0(str, null, null));
        o9cVar.D(z8cVar);
    }

    private final void b() {
        zac zacVar = (zac) this.b;
        u87 u87Var = (u87) this.c;
        u21 u21Var = (u21) this.d;
        u87Var.k.originalLanguage = "und";
        zacVar.getMessagesStorage().a2(u21Var.a, u87Var.k);
        zacVar.L.remove(u21Var);
        ((qq2) this.e).a("und");
    }

    private final void c() {
        zac zacVar = (zac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        zacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        zacVar.J.remove((xac) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        pdc pdcVar = (pdc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            pdcVar.l0(new cac(pdcVar, str, (byte) 4));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = qf6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = qf6.G(intValue / 60, "Minutes", new Object[0]);
                }
                pdcVar.L0(qf6.M0(2131743569, null), qf6.a0("FloodWaitTime", null, 2131750638, G));
                return;
            }
            pdcVar.L0(qf6.M0(2131743569, null), tL_error.text);
        } else {
            pdcVar.D0();
        }
    }

    private final void f() {
        vec vecVar = (vec) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = vecVar.a;
        ah7.s1(i).k4((ArrayList) this.c, true);
        ArrayList arrayList2 = vecVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            uec uecVar = (uec) arrayList2.get(i2);
            if (uecVar == null || uecVar.a() <= 0 || hashSet.contains(Long.valueOf(uecVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        vecVar.c = true;
        vecVar.d = false;
        if (isEmpty != isEmpty2) {
            es7.f(i).k(es7.e3, new Object[0]);
        }
        vecVar.e();
        if (vecVar.e) {
            vecVar.e = false;
            vecVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        os2 os2Var = (os2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        wj7 wj7Var = (wj7) os2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) os2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            wj7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            wj7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = wj7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                wj7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = wj7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), wj7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                zo2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                wj7.f(b);
                zo2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                zo2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        lhc lhcVar = (lhc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = lhcVar.a;
        ArrayList arrayList = (ArrayList) lhcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((qic) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((qic) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    zzb.x(null, 2131750639, c41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            ah7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
            ah7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
            pj7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long C1 = u87.C1(tL_contacts_resolvedPeer.peer);
            lhcVar.b.put(str, new khc(C1));
            while (i2 < arrayList.size()) {
                ((qic) arrayList.get(i2)).a(Long.valueOf(C1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (dy5) this.e);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aya.run():void");
    }

    public aya(lhc lhcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = lhcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public aya(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public aya(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public aya(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public aya(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public aya(TLObject tLObject, utb utbVar, vtb vtbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = utbVar;
        this.c = vtbVar;
        this.e = tL_theme;
    }
}
