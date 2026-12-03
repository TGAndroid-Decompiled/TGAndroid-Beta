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
public final class kg2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public kg2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        bw1 bw1Var = ((lv1) this.c).a;
        i = ((e) bw1Var).currentAccount;
        qj.q0(cda.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, bw1Var.j7(), bw1Var.y5), null, bw1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.Y7;
        ((mz1) this.d).run();
        p5f.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        ky0 ky0Var;
        w22 w22Var = (w22) this.c;
        Context context = w22Var.getContext();
        y02 y02Var = new y02(w22Var, (byte) 17);
        rfd I = qj.I(context, this.b, y02Var, (rtb) this.d);
        if (I != null) {
            ky0Var = (ky0) I.a;
        } else {
            ky0Var = null;
        }
        w22Var.n1 = ky0Var;
    }

    private final void d() {
        m72 m72Var;
        o72 o72Var = (o72) this.c;
        m72 m72Var2 = (m72) this.d;
        p72 p72Var = o72Var.Q;
        if (!p72Var.K.J1 && o72Var.E == this.b && (m72Var = o72Var.G) == m72Var2) {
            p72Var.V = m72Var;
            p72Var.b0 = m72Var.a.a;
            p72Var.W = false;
            o72Var.H = 0.0f;
            o72Var.invalidate();
            ValueAnimator valueAnimator = p72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            p72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new k72(o72Var, (byte) 1));
            p72Var.a0.setDuration(200L);
            p72Var.a0.start();
            m72 m72Var3 = p72Var.V;
            RectF e = m72Var3.e(m72Var3.c());
            RectF b = p72Var.V.b();
            p72Var.S = (((p72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            p72Var.R = (p72Var.Q - e.top) / e.height();
            p72Var.T = b.width();
            p72Var.U = b.height();
            try {
                p72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        rh2 rh2Var = (rh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        rh2Var.getMessagesController().d0(rh2Var.N, user);
        rh2Var.z0(this.b);
        if (rh2Var.n != null && user != null && b41.a(rh2Var)) {
            b41.D(rh2Var, user, rh2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        ni3 ni3Var = (ni3) this.c;
        mi3 mi3Var = (mi3) this.d;
        wbb wbbVar = ni3Var.s;
        ArrayList arrayList = ni3Var.y;
        rl3 rl3Var = ni3Var.f0;
        if (rl3Var != null && rl3Var.getParentActivity() != null) {
            int i = mi3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((ki3) arrayList.get(i2)).c;
                    if (j != xgc.h(ni3Var.f).n && wbbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (mi3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(mi3Var.F));
                z3 = false;
                z2 = true;
            } else if (!mi3Var.G && wbbVar.K(mi3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((ki3) arrayList.get(i3)).c;
                    if (!mi3Var.G && wbbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == mi3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (wbbVar.J(((ki3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((ki3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            gib orCreateStoryViewer = rl3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new vt(ni3Var, this.b, (byte) 13));
            Context context = ni3Var.getContext();
            ecb a = ecb.a(ni3Var.h);
            a.e = new r51((byte) 4, ni3Var, z2);
            if (ni3Var.b == 1) {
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
        rl3 rl3Var = (rl3) this.c;
        k40 k40Var = (k40) this.d;
        if (rl3Var.H.bot_admin_rights != null) {
            rl3Var.getMessagesController().c5(-this.b, rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I)), rl3Var.H.bot_admin_rights, null, false, rl3Var, true, true, null, k40Var, new dv2(k40Var, (byte) 24));
            return;
        }
        k40Var.run();
    }

    private final void h() {
        g15 g15Var = (g15) this.c;
        pic picVar = (pic) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        g15Var.dismiss();
        if (picVar != null) {
            picVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        dd5 dd5Var = (dd5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        dd5Var.getClass();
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
        le2 le2Var = dd5Var.P2;
        if (le2Var != null && i != 0) {
            HashMap hashMap = le2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            dd5Var.y0(true);
        }
    }

    private final void j() {
        ((e06) this.c).Hd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            bw1 ga = bw1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = yg7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                ol.e3(new u46(ga, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.C1;
        ol.d3(new ow5(launchActivity, oj7.a0(launchActivity.P).i0(this.b), (f56) this.d, (byte) 9));
    }

    private final void m() {
        ug6 ug6Var = (ug6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (ug6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            ug6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            ug6Var.getMessagesController().i4(messages_messages.users, false);
            ug6Var.getMessagesController().b4(messages_messages.chats, false);
            zl6 zl6Var = ug6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            zl6Var.k(j, arrayList);
            ug6Var.getNotificationCenter().k(ds7.I4, Long.valueOf(j));
            ug6Var.k0(messages_messages.messages);
            ug6Var.getLocationController().j(ug6Var.m0);
            if (ug6Var.Q0 == null) {
                dg6 dg6Var = new dg6(ug6Var, (byte) 0);
                ug6Var.Q0 = dg6Var;
                ol.e3(dg6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.run():void");
    }

    public kg2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
