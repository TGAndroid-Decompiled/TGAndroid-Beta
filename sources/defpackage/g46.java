package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class g46 implements pi7 {
    public final LaunchActivity a;
    public final int b;
    public final yk3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final hd h;

    public g46(LaunchActivity launchActivity, int i, yk3 yk3Var, boolean z, ArrayList arrayList, Uri uri, hd hdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = yk3Var;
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
            Bundle l = et2.l("scrollToTopOnResume", true);
            if (!gl.P1()) {
                or7.f(this.b).k(or7.s, new Object[0]);
            }
            if (bh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            ov1 ov1Var = new ov1(l);
            ov1Var.Q9 = true;
            wn5 N = launchActivity.N();
            yk3 yk3Var = this.c;
            if (yk3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (yk3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).U(ov1Var, z, z2);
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
            zd4.g(e, true);
        }
    }
}
