package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s56 implements pg7 {
    public final pk5 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public s56(LaunchActivity launchActivity, pk5 pk5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = pk5Var;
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
            rj.r0((e) a10.g(1, launchActivity.e0), null, qf6.M0(2131748821, null), null);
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
            if (str == null || !(eVar instanceof cw1) || ((cw1) eVar).a() != j) {
                if (eVar instanceof cw1) {
                    cw1 cw1Var = (cw1) eVar;
                    if (cw1Var.a() == j && this.e == null) {
                        pl.C3(5.0f, cw1Var.A0, null);
                        wx0.APP_ERROR.a();
                        os1 os1Var = cw1Var.a0;
                        for (int i = 0; i < os1Var.getChildCount(); i++) {
                            pl.C3(5.0f, os1Var.getChildAt(i), null);
                        }
                        a actionBar = cw1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            pl.C3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new cw1(this.f);
                ((ActionBarLayout) launchActivity.N()).S(eVar);
            }
            pl.f3(new ae7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
