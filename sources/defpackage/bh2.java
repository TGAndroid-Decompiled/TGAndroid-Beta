package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class bh2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public bh2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        ArrayList arrayList = (ArrayList) this.d;
        zv1 zv1Var = ((jv1) this.c).a;
        dk.q0(pia.B(zv1.F2(zv1Var)).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, zv1Var.i7(), zv1Var.z5), null, zv1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.V7;
        ((kz1) this.d).run();
        ndf.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        ry0 ry0Var;
        u22 u22Var = (u22) this.c;
        Context context = u22Var.getContext();
        x02 x02Var = new x02(u22Var, (byte) 17);
        mnd I = dk.I(context, this.b, x02Var, (k0c) this.d);
        if (I != null) {
            ry0Var = (ry0) I.b;
        } else {
            ry0Var = null;
        }
        u22Var.n1 = ry0Var;
    }

    private final void d() {
        n72 n72Var;
        p72 p72Var = (p72) this.c;
        n72 n72Var2 = (n72) this.d;
        q72 q72Var = p72Var.Q;
        if (!q72Var.K.J1 && p72Var.E == this.b && (n72Var = p72Var.G) == n72Var2) {
            q72Var.V = n72Var;
            q72Var.b0 = n72Var.a.a;
            q72Var.W = false;
            p72Var.H = 0.0f;
            p72Var.invalidate();
            ValueAnimator valueAnimator = q72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            q72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new l72(p72Var, (byte) 1));
            q72Var.a0.setDuration(200L);
            q72Var.a0.start();
            n72 n72Var3 = q72Var.V;
            RectF e = n72Var3.e(n72Var3.c());
            RectF b = q72Var.V.b();
            q72Var.S = (((q72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            q72Var.R = (q72Var.Q - e.top) / e.height();
            q72Var.T = b.width();
            q72Var.U = b.height();
            try {
                q72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        ji2 ji2Var = (ji2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        ji2Var.getMessagesController().d0(ji2Var.N, user);
        ji2Var.A0(this.b);
        if (ji2Var.n != null && user != null && j41.a(ji2Var)) {
            j41.D(ji2Var, user, ji2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        kj3 kj3Var = (kj3) this.c;
        jj3 jj3Var = (jj3) this.d;
        yhb yhbVar = kj3Var.s;
        ArrayList arrayList = kj3Var.y;
        om3 om3Var = kj3Var.f0;
        if (om3Var != null && om3Var.getParentActivity() != null) {
            int i = jj3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((hj3) arrayList.get(i2)).c;
                    if (j != znc.h(kj3Var.f).n && yhbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (jj3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(jj3Var.F));
                z3 = false;
                z2 = true;
            } else if (!jj3Var.G && yhbVar.K(jj3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((hj3) arrayList.get(i3)).c;
                    if (!jj3Var.G && yhbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == jj3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (yhbVar.J(((hj3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((hj3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            qob orCreateStoryViewer = om3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new hu(kj3Var, this.b, (byte) 13));
            Context context = kj3Var.getContext();
            gib a = gib.a(kj3Var.h);
            a.e = new z51((byte) 4, kj3Var, z2);
            if (kj3Var.b == 1) {
                z4 = true;
            }
            a.f = z4;
            a.h = z3;
            a.n = z2;
            a.r = true;
            orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
        }
    }

    private final void g() {
        om3 om3Var = (om3) this.c;
        w40 w40Var = (w40) this.d;
        if (om3Var.H.bot_admin_rights != null) {
            om3Var.getMessagesController().g5(-this.b, om3Var.getMessagesController().Z1(Long.valueOf(om3Var.I)), om3Var.H.bot_admin_rights, null, false, om3Var, true, true, null, w40Var, new uv2(w40Var, (byte) 24));
            return;
        }
        w40Var.run();
    }

    private final void h() {
        a45 a45Var = (a45) this.c;
        cqc cqcVar = (cqc) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        a45Var.dismiss();
        if (cqcVar != null) {
            cqcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        jg5 jg5Var = (jg5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        jg5Var.getClass();
        TLRPC.Update update = updates.update;
        int i = 0;
        if (update instanceof TL_update.TL_updateNewMessage) {
            TLRPC.Message message = ((TL_update.TL_updateNewMessage) update).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (update instanceof TL_update.TL_updateMessageID) {
            i = ((TL_update.TL_updateMessageID) update).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                TLRPC.Update update2 = updates.updates.get(i2);
                if (update2 instanceof TL_update.TL_updateNewMessage) {
                    TLRPC.Message message2 = ((TL_update.TL_updateNewMessage) update2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else if (update2 instanceof TL_update.TL_updateMessageID) {
                    i = ((TL_update.TL_updateMessageID) update2).id;
                    break;
                } else {
                    i2++;
                }
            }
        }
        ze2 ze2Var = jg5Var.P2;
        if (ze2Var != null && i != 0) {
            HashMap hashMap = ze2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            jg5Var.z0(true);
        }
    }

    private final void j() {
        ((i36) this.c).Md(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            zv1 fa = zv1.fa(l.longValue());
            T.presentFragment(fa);
            TLRPC.Chat M0 = pk7.u1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.h3(new u76(fa, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.G1;
        bm.g3(new sz5(launchActivity, en7.a0(launchActivity.P).i0(this.b), (j86) this.d, (byte) 8));
    }

    private final void m() {
        ck6 ck6Var = (ck6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (ck6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            ck6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
            ck6Var.getMessagesController().m4(messages_messages.users, false);
            ck6Var.getMessagesController().f4(messages_messages.chats, false);
            kp6 kp6Var = ck6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            kp6Var.k(j, arrayList);
            ck6Var.getNotificationCenter().k(xw7.N4, Long.valueOf(j));
            ck6Var.k0(messages_messages.messages);
            ck6Var.getLocationController().j(ck6Var.m0);
            if (ck6Var.Q0 == null) {
                lj6 lj6Var = new lj6(ck6Var, (byte) 0);
                ck6Var.Q0 = lj6Var;
                bm.h3(lj6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh2.run():void");
    }

    public bh2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
