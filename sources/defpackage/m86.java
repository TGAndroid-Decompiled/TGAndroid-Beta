package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class m86 implements cj7 {
    public final d86 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public m86(LaunchActivity launchActivity, d86 d86Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = d86Var;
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
            dk.r0((e) o40.h(1, launchActivity.e0), null, ki6.M0(2131748796, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            cg4.g(e, true);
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
                        bm.D3(5.0f, gw1Var.A0, null);
                        gy0.APP_ERROR.a();
                        ws1 ws1Var = gw1Var.a0;
                        for (int i = 0; i < ws1Var.getChildCount(); i++) {
                            bm.D3(5.0f, ws1Var.getChildAt(i), null);
                        }
                        a actionBar = gw1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            bm.D3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new gw1(this.f);
                ((ActionBarLayout) launchActivity.N()).R(eVar);
            }
            bm.g3(new ug7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
