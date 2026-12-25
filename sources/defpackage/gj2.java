package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class gj2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public gj2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        q92 q92Var;
        s92 s92Var = (s92) this.c;
        q92 q92Var2 = (q92) this.d;
        t92 t92Var = s92Var.T;
        if (!t92Var.N.M1 && s92Var.H == this.b && (q92Var = s92Var.J) == q92Var2) {
            t92Var.b0 = q92Var;
            t92Var.e0 = q92Var.a.a;
            t92Var.c0 = false;
            s92Var.K = 0.0f;
            s92Var.invalidate();
            ValueAnimator valueAnimator = t92Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            t92Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new o92(s92Var, (byte) 1));
            t92Var.d0.setDuration(200L);
            t92Var.d0.start();
            q92 q92Var3 = t92Var.b0;
            RectF e = q92Var3.e(q92Var3.c());
            RectF b = t92Var.b0.b();
            t92Var.V = (((t92Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            t92Var.U = (t92Var.T - e.top) / e.height();
            t92Var.W = b.width();
            t92Var.a0 = b.height();
            try {
                t92Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        ok2 ok2Var = (ok2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        ok2Var.getMessagesController().e0(ok2Var.Q, user);
        ok2Var.H0(this.b);
        if (ok2Var.n != null && user != null && b61.a(ok2Var)) {
            b61.D(ok2Var, user, ok2Var.n.title).j();
        }
    }

    private final void c() {
        ((se3) this.c).g.c(jzc.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        cn3 cn3Var = (cn3) this.c;
        bn3 bn3Var = (bn3) this.d;
        uob uobVar = cn3Var.s;
        ArrayList arrayList = cn3Var.y;
        eq3 eq3Var = cn3Var.i0;
        if (eq3Var != null && eq3Var.getParentActivity() != null) {
            int i = bn3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((zm3) arrayList.get(i2)).c;
                    if (j != yuc.h(cn3Var.f).n && uobVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (bn3Var.J && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(bn3Var.I));
                z3 = false;
                z2 = true;
            } else if (!bn3Var.J && uobVar.K(bn3Var.I)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((zm3) arrayList.get(i3)).c;
                    if (!bn3Var.J && uobVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == bn3Var.I) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (uobVar.J(((zm3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((zm3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            nvb orCreateStoryViewer = eq3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new jv(cn3Var, this.b, (byte) 13));
            Context context = cn3Var.getContext();
            cpb a = cpb.a(cn3Var.h);
            a.e = new r71((byte) 4, cn3Var, z2);
            if (cn3Var.b == 1) {
                z4 = true;
            }
            a.f = z4;
            a.h = z3;
            a.n = z2;
            a.r = true;
            orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
        }
    }

    private final void e() {
        eq3 eq3Var = (eq3) this.c;
        g60 g60Var = (g60) this.d;
        if (eq3Var.K.bot_admin_rights != null) {
            eq3Var.getMessagesController().j5(-this.b, eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L)), eq3Var.K.bot_admin_rights, null, false, eq3Var, true, true, null, g60Var, new uq2(g60Var, (byte) 25));
            return;
        }
        g60Var.run();
    }

    private final void f() {
        ((qq4) this.c).j.c(jzc.a((Exception) this.d, this.b));
    }

    private final void g() {
        ((h55) this.d).d = null;
        ((k55) this.c).m(this.b);
    }

    private final void h() {
        b95 b95Var = (b95) this.c;
        cxc cxcVar = (cxc) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        b95Var.dismiss();
        if (cxcVar != null) {
            cxcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        ul5 ul5Var = (ul5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        ul5Var.getClass();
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
        dh2 dh2Var = ul5Var.S2;
        if (dh2Var != null && i != 0) {
            HashMap hashMap = dh2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            ul5Var.z0(true);
        }
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            wx1 oa = wx1.oa(l.longValue());
            T.presentFragment(oa);
            TLRPC.Chat O0 = cq7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                cn.h3(new zd6(oa, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj2.run():void");
    }

    public gj2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
