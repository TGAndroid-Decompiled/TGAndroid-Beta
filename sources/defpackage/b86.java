package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class b86 implements rl7 {
    public final LaunchActivity a;
    public final int b;
    public final zm3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final ze h;

    public b86(LaunchActivity launchActivity, int i, zm3 zm3Var, boolean z, ArrayList arrayList, Uri uri, ze zeVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = zm3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = zeVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        ze zeVar = this.h;
        String str = LaunchActivity.I1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle m = du2.m("scrollToTopOnResume", true);
            if (!nm.S1()) {
                yv7.f(this.b).k(yv7.s, new Object[0]);
            }
            if (fj3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            yv1 yv1Var = new yv1(m);
            yv1Var.X9 = true;
            jr5 O = launchActivity.O();
            zm3 zm3Var = this.c;
            if (zm3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (zm3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) O).U(yv1Var, z, z2);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.k0(true);
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
