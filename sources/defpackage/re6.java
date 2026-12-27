package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class re6 implements zp7 {
    public final hc6 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public re6(LaunchActivity launchActivity, hc6 hc6Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = hc6Var;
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
            dl.r0((e) w50.g(1, launchActivity.h0), null, qo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void b() {
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof rx1) || ((rx1) eVar).a() != j) {
                if (eVar instanceof rx1) {
                    rx1 rx1Var = (rx1) eVar;
                    if (rx1Var.a() == j && this.e == null) {
                        an.F3(5.0f, rx1Var.E0, null);
                        oz0.APP_ERROR.a();
                        eu1 eu1Var = rx1Var.e0;
                        for (int i = 0; i < eu1Var.getChildCount(); i++) {
                            an.F3(5.0f, eu1Var.getChildAt(i), null);
                        }
                        a actionBar = rx1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            an.F3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new rx1(this.f);
                ((ActionBarLayout) launchActivity.O()).S(eVar);
            }
            an.i3(new sn7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
