package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class q56 implements ak7 {
    public final LaunchActivity a;
    public final int b;
    public final xl3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final wd h;

    public q56(LaunchActivity launchActivity, int i, xl3 xl3Var, boolean z, ArrayList arrayList, Uri uri, wd wdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = xl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = wdVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        wd wdVar = this.h;
        String str = LaunchActivity.C1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle k = gu2.k("scrollToTopOnResume", true);
            if (!ul.Q1()) {
                yt7.f(this.b).k(yt7.s, new Object[0]);
            }
            if (ai3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            gw1 gw1Var = new gw1(k);
            gw1Var.Q9 = true;
            fp5 N = launchActivity.N();
            xl3 xl3Var = this.c;
            if (xl3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (xl3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).U(gw1Var, z, z2);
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
            wdVar.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
