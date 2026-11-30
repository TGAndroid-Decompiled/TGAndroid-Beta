package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class j36 implements ph7 {
    public final LaunchActivity a;
    public final int b;
    public final gk3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final id h;

    public j36(LaunchActivity launchActivity, int i, gk3 gk3Var, boolean z, ArrayList arrayList, Uri uri, id idVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = gk3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = idVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        id idVar = this.h;
        String str = LaunchActivity.C1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle l = ls2.l("scrollToTopOnResume", true);
            if (!hl.P1()) {
                lq7.f(this.b).k(lq7.s, new Object[0]);
            }
            if (ig3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            cv1 cv1Var = new cv1(l);
            cv1Var.Q9 = true;
            zm5 N = launchActivity.N();
            gk3 gk3Var = this.c;
            if (gk3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (gk3Var == null) {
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
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
