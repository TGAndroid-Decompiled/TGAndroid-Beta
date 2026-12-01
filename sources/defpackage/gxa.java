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
public final class gxa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gxa(rpb rpbVar, hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = rpbVar;
        this.e = hdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        u8c u8cVar = (u8c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        e8c e8cVar = u8cVar.u1;
        t8c t8cVar = u8cVar.D1;
        u8cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            u8cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                u8cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = u8c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                a87.b(valueOf, G0.entities, false, true, false, false, 0);
                u8cVar.v1.setText(u8cVar.H0(valueOf));
                t8cVar.D(e8cVar);
                return;
            }
        }
        if (u8cVar.K1) {
            u8cVar.dismiss();
            nr7.e().k(nr7.S4, 1, ve6.M0(2131743593, null));
            return;
        }
        nsb.y(null, 2131743593, new p31((FrameLayout) u8cVar.b, u8cVar.H0), null);
        p8c p8cVar = u8cVar.s1.e;
        String str = u8cVar.r1;
        u8cVar.q1 = str;
        p8cVar.setText(u8c.E0(str, null, null));
        t8cVar.D(e8cVar);
    }

    private final void b() {
        dac dacVar = (dac) this.b;
        a87 a87Var = (a87) this.c;
        h21 h21Var = (h21) this.d;
        a87Var.k.originalLanguage = "und";
        dacVar.getMessagesStorage().Z1(h21Var.a, a87Var.k);
        dacVar.L.remove(h21Var);
        ((cq2) this.e).a("und");
    }

    private final void c() {
        dac dacVar = (dac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        dacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        dacVar.J.remove((bac) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        scc sccVar = (scc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            sccVar.k0(new xbc(sccVar, str, (byte) 3));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ve6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ve6.G(intValue / 60, "Minutes", new Object[0]);
                }
                sccVar.K0(ve6.M0(2131743578, null), ve6.a0("FloodWaitTime", null, 2131750638, G));
                return;
            }
            sccVar.K0(ve6.M0(2131743578, null), tL_error.text);
        } else {
            sccVar.C0();
        }
    }

    private final void f() {
        ydc ydcVar = (ydc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ydcVar.a;
        fg7.s1(i).j4((ArrayList) this.c, true);
        ArrayList arrayList2 = ydcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            xdc xdcVar = (xdc) arrayList2.get(i2);
            if (xdcVar == null || xdcVar.a() <= 0 || hashSet.contains(Long.valueOf(xdcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        ydcVar.c = true;
        ydcVar.d = false;
        if (isEmpty != isEmpty2) {
            nr7.f(i).k(nr7.e3, new Object[0]);
        }
        ydcVar.e();
        if (ydcVar.e) {
            ydcVar.e = false;
            ydcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        as2 as2Var = (as2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        cj7 cj7Var = (cj7) as2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) as2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            cj7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            cj7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = cj7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                cj7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = cj7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), cj7.b));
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
                cj7.f(b);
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
        ngc ngcVar = (ngc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = ngcVar.a;
        ArrayList arrayList = (ArrayList) ngcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((shc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((shc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    nsb.y(null, 2131750639, p31.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            fg7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
            fg7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
            vi7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long B1 = a87.B1(tL_contacts_resolvedPeer.peer);
            ngcVar.b.put(str, new mgc(B1));
            while (i2 < arrayList.size()) {
                ((shc) arrayList.get(i2)).a(Long.valueOf(B1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (ix5) this.e);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxa.run():void");
    }

    public gxa(ngc ngcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = ngcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public gxa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public gxa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public gxa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public gxa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public gxa(TLObject tLObject, atb atbVar, btb btbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = atbVar;
        this.c = btbVar;
        this.e = tL_theme;
    }
}
