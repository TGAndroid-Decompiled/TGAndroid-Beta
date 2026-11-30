package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class g26 implements mg7 {
    public final LaunchActivity a;
    public final int b;
    public final dk3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final hd h;

    public g26(LaunchActivity launchActivity, int i, dk3 dk3Var, boolean z, ArrayList arrayList, Uri uri, hd hdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = dk3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = hdVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        hd hdVar = this.h;
        String str = LaunchActivity.C1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle l = ks2.l("scrollToTopOnResume", true);
            if (!gl.P1()) {
                ep7.f(this.b).k(ep7.s, new Object[0]);
            }
            if (fg3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            cv1 cv1Var = new cv1(l);
            cv1Var.P9 = true;
            vl5 N = launchActivity.N();
            dk3 dk3Var = this.c;
            if (dk3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (dk3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).U(cv1Var, z, z2);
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
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
