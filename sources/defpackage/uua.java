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
public final class uua implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public uua(dnb dnbVar, hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = dnbVar;
        this.e = hdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        i6c i6cVar = (i6c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        s5c s5cVar = i6cVar.y1;
        h6c h6cVar = i6cVar.H1;
        i6cVar.l1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            i6cVar.U0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                i6cVar.O1 = false;
                TLRPC.TL_textWithEntities M0 = i6c.M0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                y57.b(valueOf, M0.entities, false, true, false, false, 0);
                i6cVar.z1.setText(i6cVar.N0(valueOf));
                h6cVar.D(s5cVar);
                return;
            }
        }
        if (i6cVar.O1) {
            i6cVar.dismiss();
            ep7.e().k(ep7.S4, 1, sc6.M0(2131743593, null));
            return;
        }
        mqb.x(null, 2131743593, new e31((FrameLayout) i6cVar.b, i6cVar.J0), null);
        d6c d6cVar = i6cVar.w1.e;
        String str = i6cVar.v1;
        i6cVar.u1 = str;
        d6cVar.setText(i6c.K0(str, null, null));
        h6cVar.D(s5cVar);
    }

    private final void b() {
        r7c r7cVar = (r7c) this.b;
        y57 y57Var = (y57) this.c;
        w11 w11Var = (w11) this.d;
        y57Var.k.originalLanguage = "und";
        r7cVar.getMessagesStorage().Z1(w11Var.a, y57Var.k);
        r7cVar.L.remove(w11Var);
        ((ip2) this.e).a("und");
    }

    private final void c() {
        r7c r7cVar = (r7c) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        r7cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        r7cVar.J.remove((p7c) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).m0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        gac gacVar = (gac) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            gacVar.j0(new n9c(gacVar, str, (byte) 2));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = sc6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = sc6.G(intValue / 60, "Minutes", new Object[0]);
                }
                gacVar.K0(sc6.M0(2131743578, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
                return;
            }
            gacVar.K0(sc6.M0(2131743578, null), tL_error.text);
        } else {
            gacVar.C0();
        }
    }

    private final void f() {
        mbc mbcVar = (mbc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = mbcVar.a;
        ce7.s1(i).j4((ArrayList) this.c, true);
        ArrayList arrayList2 = mbcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            lbc lbcVar = (lbc) arrayList2.get(i2);
            if (lbcVar == null || lbcVar.a() <= 0 || hashSet.contains(Long.valueOf(lbcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        mbcVar.c = true;
        mbcVar.d = false;
        if (isEmpty != isEmpty2) {
            ep7.f(i).k(ep7.f3, new Object[0]);
        }
        mbcVar.e();
        if (mbcVar.e) {
            mbcVar.e = false;
            mbcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        ce4 ce4Var = (ce4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        yg7 yg7Var = (yg7) ce4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ce4Var.g;
        if (((String) atomicMarkableReference.getReference()) != null) {
            yg7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            yg7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = yg7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                yg7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = yg7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), yg7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                sn2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                yg7.f(b);
                sn2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                sn2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        bec becVar = (bec) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = becVar.a;
        ArrayList arrayList = (ArrayList) becVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((gfc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((gfc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    mqb.x(null, 2131750639, e31.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            ce7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
            ce7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
            rg7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long B1 = y57.B1(tL_contacts_resolvedPeer.peer);
            becVar.b.put(str, new aec(B1));
            while (i2 < arrayList.size()) {
                ((gfc) arrayList.get(i2)).a(Long.valueOf(B1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (gv5) this.e);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uua.run():void");
    }

    public uua(bec becVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = becVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public uua(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public uua(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public uua(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public uua(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public uua(TLObject tLObject, nqb nqbVar, oqb oqbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = nqbVar;
        this.c = oqbVar;
        this.e = tL_theme;
    }
}
