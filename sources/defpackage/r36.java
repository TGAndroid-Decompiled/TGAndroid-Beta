package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r36 implements ne7 {
    public final hi5 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public r36(LaunchActivity launchActivity, hi5 hi5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = hi5Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            jk.r0((e) b10.g(1, launchActivity.e0), null, nd6.M0(2131748797, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof zv1) || ((zv1) eVar).a() != j) {
                if (eVar instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar;
                    if (zv1Var.a() == j && this.e == null) {
                        hm.A3(5.0f, zv1Var.A0, null);
                        xx0.APP_ERROR.a();
                        ns1 ns1Var = zv1Var.a0;
                        for (int i = 0; i < ns1Var.getChildCount(); i++) {
                            hm.A3(5.0f, ns1Var.getChildAt(i), null);
                        }
                        a actionBar = zv1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            hm.A3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new zv1(this.f);
                ((ActionBarLayout) launchActivity.N()).S(eVar);
            }
            hm.d3(new gc7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
