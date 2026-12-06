package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g66 implements fh7 {
    public final uh5 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public g66(LaunchActivity launchActivity, uh5 uh5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = uh5Var;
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
            xj.r0((e) f10.g(1, launchActivity.e0), null, fg6.M0(2131748822, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            if4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof gw1) || ((gw1) eVar).a() != j) {
                if (eVar instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar;
                    if (gw1Var.a() == j && this.e == null) {
                        ul.C3(5.0f, gw1Var.A0, null);
                        by0.APP_ERROR.a();
                        ts1 ts1Var = gw1Var.a0;
                        for (int i = 0; i < ts1Var.getChildCount(); i++) {
                            ul.C3(5.0f, ts1Var.getChildAt(i), null);
                        }
                        a actionBar = gw1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            ul.C3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new gw1(this.f);
                ((ActionBarLayout) launchActivity.N()).S(eVar);
            }
            ul.f3(new ye7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
