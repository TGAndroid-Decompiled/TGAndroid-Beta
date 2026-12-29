package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class og2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public og2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        m72 m72Var;
        o72 o72Var = (o72) this.c;
        m72 m72Var2 = (m72) this.d;
        p72 p72Var = o72Var.T;
        if (!p72Var.N.M1 && o72Var.H == this.b && (m72Var = o72Var.J) == m72Var2) {
            p72Var.b0 = m72Var;
            p72Var.e0 = m72Var.a.a;
            p72Var.c0 = false;
            o72Var.K = 0.0f;
            o72Var.invalidate();
            ValueAnimator valueAnimator = p72Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            p72Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new k72(o72Var, (byte) 1));
            p72Var.d0.setDuration(200L);
            p72Var.d0.start();
            m72 m72Var3 = p72Var.b0;
            RectF e = m72Var3.e(m72Var3.c());
            RectF b = p72Var.b0.b();
            p72Var.V = (((p72Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            p72Var.U = (p72Var.T - e.top) / e.height();
            p72Var.W = b.width();
            p72Var.a0 = b.height();
            try {
                p72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        vh2 vh2Var = (vh2) this.c;
        k2d k2dVar = (k2d) this.d;
        vh2Var.getMessagesController().e0(vh2Var.Q, k2dVar);
        vh2Var.H0(this.b);
        if (vh2Var.n != null && k2dVar != null && v41.a(vh2Var)) {
            v41.D(vh2Var, k2dVar, vh2Var.n.title).j();
        }
    }

    private final void c() {
        ((qb3) this.c).g.d(hef.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        ak3 ak3Var = (ak3) this.c;
        zj3 zj3Var = (zj3) this.d;
        xfb xfbVar = ak3Var.s;
        ArrayList arrayList = ak3Var.y;
        an3 an3Var = ak3Var.i0;
        if (an3Var != null && an3Var.getParentActivity() != null) {
            int i = zj3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((xj3) arrayList.get(i2)).c;
                    if (j != t9f.h(ak3Var.f).n && xfbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (zj3Var.J && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(zj3Var.I));
                z3 = false;
                z2 = true;
            } else if (!zj3Var.J && xfbVar.K(zj3Var.I)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((xj3) arrayList.get(i3)).c;
                    if (!zj3Var.J && xfbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == zj3Var.I) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (xfbVar.J(((xj3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((xj3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            lmb orCreateStoryViewer = an3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new tu(ak3Var, this.b, (byte) 12));
            Context context = ak3Var.getContext();
            fgb a = fgb.a(ak3Var.h);
            a.e = new k61(ak3Var, z2, (byte) 4);
            if (ak3Var.b == 1) {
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
        an3 an3Var = (an3) this.c;
        p50 p50Var = (p50) this.d;
        if (an3Var.K.bot_admin_rights != null) {
            an3Var.getMessagesController().i5(-this.b, an3Var.getMessagesController().b2(Long.valueOf(an3Var.L)), an3Var.K.bot_admin_rights, null, false, an3Var, true, true, null, p50Var, new ao2(p50Var, (byte) 25));
            return;
        }
        p50Var.run();
    }

    private final void f() {
        ((qm4) this.c).j.d(hef.a((Exception) this.d, this.b));
    }

    private final void g() {
        ((e15) this.d).d = null;
        ((h15) this.c).m(this.b);
    }

    private final void h() {
        x45 x45Var = (x45) this.c;
        ubf ubfVar = (ubf) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        x45Var.dismiss();
        if (ubfVar != null) {
            ubfVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        og5 og5Var = (og5) this.c;
        y1d y1dVar = (y1d) this.d;
        og5Var.getClass();
        rvc rvcVar = y1dVar.update;
        int i = 0;
        if (rvcVar instanceof zyc) {
            TLRPC.Message message = ((zyc) rvcVar).message;
            if (message != null && (message.action instanceof yec)) {
                i = message.id;
            }
        } else if (rvcVar instanceof nyc) {
            i = ((nyc) rvcVar).id;
        } else if (y1dVar.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= y1dVar.updates.size()) {
                    break;
                }
                rvc rvcVar2 = y1dVar.updates.get(i2);
                if (rvcVar2 instanceof zyc) {
                    TLRPC.Message message2 = ((zyc) rvcVar2).message;
                    if (message2 != null && (message2.action instanceof yec)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else if (rvcVar2 instanceof nyc) {
                    i = ((nyc) rvcVar2).id;
                    break;
                } else {
                    i2++;
                }
            }
        }
        oe2 oe2Var = og5Var.S2;
        if (oe2Var != null && i != 0) {
            HashMap hashMap = oe2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            og5Var.z0(true);
        }
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            yv1 ra = yv1.ra(l.longValue());
            T.presentFragment(ra);
            bxb O0 = mk7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                nm.i3(new x76(ra, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og2.run():void");
    }

    public og2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
