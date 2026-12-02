package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class b56 implements jj7 {
    public final LaunchActivity a;
    public final int b;
    public final rl3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final pd h;

    public b56(LaunchActivity launchActivity, int i, rl3 rl3Var, boolean z, ArrayList arrayList, Uri uri, pd pdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = rl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = pdVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        pd pdVar = this.h;
        String str = LaunchActivity.C1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle l = wt2.l("scrollToTopOnResume", true);
            if (!ol.P1()) {
                es7.f(this.b).k(es7.s, new Object[0]);
            }
            if (uh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            bw1 bw1Var = new bw1(l);
            bw1Var.Q9 = true;
            ro5 N = launchActivity.N();
            rl3 rl3Var = this.c;
            if (rl3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (rl3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).U(bw1Var, z, z2);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.X = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.j0(true);
        }
        try {
            pdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
