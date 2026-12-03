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
public final class lg2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public lg2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        cw1 cw1Var = ((mv1) this.c).a;
        i = ((e) cw1Var).currentAccount;
        rj.q0(dda.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, cw1Var.j7(), cw1Var.y5), null, cw1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.Y7;
        ((nz1) this.d).run();
        p5f.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        ly0 ly0Var;
        x22 x22Var = (x22) this.c;
        Context context = x22Var.getContext();
        z02 z02Var = new z02(x22Var, (byte) 17);
        rfd I = rj.I(context, this.b, z02Var, (stb) this.d);
        if (I != null) {
            ly0Var = (ly0) I.a;
        } else {
            ly0Var = null;
        }
        x22Var.n1 = ly0Var;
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
        sh2 sh2Var = (sh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        sh2Var.getMessagesController().d0(sh2Var.N, user);
        sh2Var.z0(this.b);
        if (sh2Var.n != null && user != null && c41.a(sh2Var)) {
            c41.D(sh2Var, user, sh2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        oi3 oi3Var = (oi3) this.c;
        ni3 ni3Var = (ni3) this.d;
        xbb xbbVar = oi3Var.s;
        ArrayList arrayList = oi3Var.y;
        sl3 sl3Var = oi3Var.f0;
        if (sl3Var != null && sl3Var.getParentActivity() != null) {
            int i = ni3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((li3) arrayList.get(i2)).c;
                    if (j != ygc.h(oi3Var.f).n && xbbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (ni3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(ni3Var.F));
                z3 = false;
                z2 = true;
            } else if (!ni3Var.G && xbbVar.K(ni3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((li3) arrayList.get(i3)).c;
                    if (!ni3Var.G && xbbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == ni3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (xbbVar.J(((li3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((li3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            hib orCreateStoryViewer = sl3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new wt(oi3Var, this.b, (byte) 13));
            Context context = oi3Var.getContext();
            fcb a = fcb.a(oi3Var.h);
            a.e = new s51((byte) 4, oi3Var, z2);
            if (oi3Var.b == 1) {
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
        sl3 sl3Var = (sl3) this.c;
        l40 l40Var = (l40) this.d;
        if (sl3Var.H.bot_admin_rights != null) {
            sl3Var.getMessagesController().e5(-this.b, sl3Var.getMessagesController().X1(Long.valueOf(sl3Var.I)), sl3Var.H.bot_admin_rights, null, false, sl3Var, true, true, null, l40Var, new ev2(l40Var, (byte) 24));
            return;
        }
        l40Var.run();
    }

    private final void h() {
        i15 i15Var = (i15) this.c;
        qic qicVar = (qic) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        i15Var.dismiss();
        if (qicVar != null) {
            qicVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        fd5 fd5Var = (fd5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        fd5Var.getClass();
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
        me2 me2Var = fd5Var.P2;
        if (me2Var != null && i != 0) {
            HashMap hashMap = me2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            fd5Var.y0(true);
        }
    }

    private final void j() {
        ((g06) this.c).Hd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            cw1 ga = cw1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = ah7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                pl.f3(new w46(ga, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.C1;
        pl.e3(new qw5(launchActivity, pj7.a0(launchActivity.P).i0(this.b), (h56) this.d, (byte) 9));
    }

    private final void m() {
        wg6 wg6Var = (wg6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (wg6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            wg6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
            wg6Var.getMessagesController().k4(messages_messages.users, false);
            wg6Var.getMessagesController().d4(messages_messages.chats, false);
            bm6 bm6Var = wg6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            bm6Var.k(j, arrayList);
            wg6Var.getNotificationCenter().k(es7.I4, Long.valueOf(j));
            wg6Var.k0(messages_messages.messages);
            wg6Var.getLocationController().j(wg6Var.m0);
            if (wg6Var.Q0 == null) {
                fg6 fg6Var = new fg6(wg6Var, (byte) 0);
                wg6Var.Q0 = fg6Var;
                pl.f3(fg6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg2.run():void");
    }

    public lg2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
