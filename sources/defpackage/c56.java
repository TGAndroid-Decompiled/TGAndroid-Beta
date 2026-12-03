package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class c56 implements jj7 {
    public final LaunchActivity a;
    public final int b;
    public final sl3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final qd h;

    public c56(LaunchActivity launchActivity, int i, sl3 sl3Var, boolean z, ArrayList arrayList, Uri uri, qd qdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = sl3Var;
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
            Bundle k = zt2.k("scrollToTopOnResume", true);
            if (!pl.Q1()) {
                es7.f(this.b).k(es7.s, new Object[0]);
            }
            if (vh3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            cw1 cw1Var = new cw1(k);
            cw1Var.Q9 = true;
            so5 N = launchActivity.N();
            sl3 sl3Var = this.c;
            if (sl3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (sl3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).U(cw1Var, z, z2);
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
            ve4.g(e, true);
        }
    }
}
