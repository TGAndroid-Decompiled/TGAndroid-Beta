package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class l56 implements uj7 {
    public final LaunchActivity a;
    public final int b;
    public final rl3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final qd h;

    public l56(LaunchActivity launchActivity, int i, rl3 rl3Var, boolean z, ArrayList arrayList, Uri uri, qd qdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = rl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = qdVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        qd qdVar = this.h;
        String str = LaunchActivity.C1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle l = zt2.l("scrollToTopOnResume", true);
            if (!pl.Q1()) {
                rt7.f(this.b).k(rt7.s, new Object[0]);
            }
            if (uh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            bw1 bw1Var = new bw1(l);
            bw1Var.Q9 = true;
            zo5 N = launchActivity.N();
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
            qdVar.dismiss();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
