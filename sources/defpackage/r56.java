package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r56 implements og7 {
    public final ok5 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public r56(LaunchActivity launchActivity, ok5 ok5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = ok5Var;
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
            qj.r0((e) z00.g(1, launchActivity.e0), null, pf6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof bw1) || ((bw1) eVar).a() != j) {
                if (eVar instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar;
                    if (bw1Var.a() == j && this.e == null) {
                        ol.B3(5.0f, bw1Var.A0, null);
                        vx0.APP_ERROR.a();
                        ns1 ns1Var = bw1Var.a0;
                        for (int i = 0; i < ns1Var.getChildCount(); i++) {
                            ol.B3(5.0f, ns1Var.getChildAt(i), null);
                        }
                        a actionBar = bw1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            ol.B3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new bw1(this.f);
                ((ActionBarLayout) launchActivity.N()).S(eVar);
            }
            ol.e3(new fe7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
