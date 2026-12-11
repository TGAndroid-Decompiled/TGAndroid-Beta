package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class s66 implements tk7 {
    public final LaunchActivity a;
    public final int b;
    public final am3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final ce h;

    public s66(LaunchActivity launchActivity, int i, am3 am3Var, boolean z, ArrayList arrayList, Uri uri, ce ceVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = am3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = ceVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        ce ceVar = this.h;
        String str = LaunchActivity.D1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle k = ku2.k("scrollToTopOnResume", true);
            if (!am.R1()) {
                ru7.f(this.b).k(ru7.s, new Object[0]);
            }
            if (fi3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            hw1 hw1Var = new hw1(k);
            hw1Var.Q9 = true;
            iq5 N = launchActivity.N();
            am3 am3Var = this.c;
            if (am3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (am3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).T(hw1Var, z, z2);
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
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
