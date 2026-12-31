package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class bf2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public bf2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        h62 h62Var;
        j62 j62Var = (j62) this.c;
        h62 h62Var2 = (h62) this.d;
        k62 k62Var = j62Var.T;
        if (!k62Var.N.M1 && j62Var.H == this.b && (h62Var = j62Var.J) == h62Var2) {
            k62Var.b0 = h62Var;
            k62Var.e0 = h62Var.a.a;
            k62Var.c0 = false;
            j62Var.K = 0.0f;
            j62Var.invalidate();
            ValueAnimator valueAnimator = k62Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            k62Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new f62(j62Var, (byte) 1));
            k62Var.d0.setDuration(200L);
            k62Var.d0.start();
            h62 h62Var3 = k62Var.b0;
            RectF e = h62Var3.e(h62Var3.c());
            RectF b = k62Var.b0.b();
            k62Var.V = (((k62Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            k62Var.U = (k62Var.T - e.top) / e.height();
            k62Var.W = b.width();
            k62Var.a0 = b.height();
            try {
                k62Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        ig2 ig2Var = (ig2) this.c;
        s8d s8dVar = (s8d) this.d;
        ig2Var.getMessagesController().e0(ig2Var.Q, s8dVar);
        ig2Var.H0(this.b);
        if (ig2Var.n != null && s8dVar != null && j41.a(ig2Var)) {
            j41.D(ig2Var, s8dVar, ig2Var.n.title).j();
        }
    }

    private final void c() {
        ((ba3) this.c).g.d(kmf.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        ji3 ji3Var = (ji3) this.c;
        ii3 ii3Var = (ii3) this.d;
        t8b t8bVar = ji3Var.s;
        ArrayList arrayList = ji3Var.y;
        jl3 jl3Var = ji3Var.i0;
        if (jl3Var != null && jl3Var.getParentActivity() != null) {
            int i = ii3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((gi3) arrayList.get(i2)).c;
                    if (j != zhf.h(ji3Var.f).n && t8bVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (ii3Var.J && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(ii3Var.I));
                z3 = false;
                z2 = true;
            } else if (!ii3Var.J && t8bVar.K(ii3Var.I)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((gi3) arrayList.get(i3)).c;
                    if (!ii3Var.J && t8bVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == ii3Var.I) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (t8bVar.J(((gi3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((gi3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            efb orCreateStoryViewer = jl3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new uu(ji3Var, this.b, (byte) 12));
            Context context = ji3Var.getContext();
            b9b a = b9b.a(ji3Var.h);
            a.e = new y51(ji3Var, z2, (byte) 4);
            if (ji3Var.b == 1) {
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
        jl3 jl3Var = (jl3) this.c;
        k50 k50Var = (k50) this.d;
        if (jl3Var.K.bot_admin_rights != null) {
            jl3Var.getMessagesController().i5(-this.b, jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L)), jl3Var.K.bot_admin_rights, null, false, jl3Var, true, true, null, k50Var, new mm2(k50Var, (byte) 25));
            return;
        }
        k50Var.run();
    }

    private final void f() {
        ((dk4) this.c).j.d(kmf.a((Exception) this.d, this.b));
    }

    private final void g() {
        ((oy4) this.d).d = null;
        ((ry4) this.c).m(this.b);
    }

    private final void h() {
        d25 d25Var = (d25) this.c;
        yjf yjfVar = (yjf) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        d25Var.dismiss();
        if (yjfVar != null) {
            yjfVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        rd5 rd5Var = (rd5) this.c;
        g8d g8dVar = (g8d) this.d;
        rd5Var.getClass();
        a2d a2dVar = g8dVar.update;
        int i = 0;
        if (a2dVar instanceof h5d) {
            fac facVar = ((h5d) a2dVar).message;
            if (facVar != null && (facVar.action instanceof gbc)) {
                i = facVar.id;
            }
        } else if (a2dVar instanceof v4d) {
            i = ((v4d) a2dVar).id;
        } else if (g8dVar.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= g8dVar.updates.size()) {
                    break;
                }
                a2d a2dVar2 = g8dVar.updates.get(i2);
                if (a2dVar2 instanceof h5d) {
                    fac facVar2 = ((h5d) a2dVar2).message;
                    if (facVar2 != null && (facVar2.action instanceof gbc)) {
                        i = facVar2.id;
                        break;
                    }
                    i2++;
                } else if (a2dVar2 instanceof v4d) {
                    i = ((v4d) a2dVar2).id;
                    break;
                } else {
                    i2++;
                }
            }
        }
        ed2 ed2Var = rd5Var.S2;
        if (ed2Var != null && i != 0) {
            HashMap hashMap = ed2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            rd5Var.y0(true);
        }
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            wu1 ra = wu1.ra(l.longValue());
            T.presentFragment(ra);
            iqb O0 = gg7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                pm.i3(new m46(ra, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.run():void");
    }

    public bf2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
