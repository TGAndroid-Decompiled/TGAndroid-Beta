package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class k76 implements zh7 {
    public final b76 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public k76(LaunchActivity launchActivity, b76 b76Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = b76Var;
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
            ck.r0((e) j10.g(1, launchActivity.e0), null, jh6.M0(2131748805, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof hw1) || ((hw1) eVar).a() != j) {
                if (eVar instanceof hw1) {
                    hw1 hw1Var = (hw1) eVar;
                    if (hw1Var.a() == j && this.e == null) {
                        am.D3(5.0f, hw1Var.A0, null);
                        gy0.APP_ERROR.a();
                        ws1 ws1Var = hw1Var.a0;
                        for (int i = 0; i < ws1Var.getChildCount(); i++) {
                            am.D3(5.0f, ws1Var.getChildAt(i), null);
                        }
                        a actionBar = hw1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            am.D3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new hw1(this.f);
                ((ActionBarLayout) launchActivity.N()).R(eVar);
            }
            am.g3(new rf7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
