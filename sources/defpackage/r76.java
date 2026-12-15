package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class r76 implements ul7 {
    public final LaunchActivity a;
    public final int b;
    public final om3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final de h;

    public r76(LaunchActivity launchActivity, int i, om3 om3Var, boolean z, ArrayList arrayList, Uri uri, de deVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = om3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = deVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        de deVar = this.h;
        String str = LaunchActivity.D1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle j2 = zu2.j("scrollToTopOnResume", true);
            if (!bm.R1()) {
                sv7.f(this.b).k(sv7.s, new Object[0]);
            }
            if (si3.D(j)) {
                j2.putLong("user_id", j);
            } else {
                j2.putLong("chat_id", -j);
            }
            gw1 gw1Var = new gw1(j2);
            gw1Var.Q9 = true;
            gr5 N = launchActivity.N();
            om3 om3Var = this.c;
            if (om3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (om3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).T(gw1Var, z, z2);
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
            deVar.dismiss();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
