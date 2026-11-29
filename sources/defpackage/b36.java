package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class b36 implements ih7 {
    public final LaunchActivity a;
    public final int b;
    public final bl3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final ie h;

    public b36(LaunchActivity launchActivity, int i, bl3 bl3Var, boolean z, ArrayList arrayList, Uri uri, ie ieVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = bl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = ieVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        ie ieVar = this.h;
        String str = LaunchActivity.C1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle l = ht2.l("scrollToTopOnResume", true);
            if (!hm.O1()) {
                op7.f(this.b).k(op7.s, new Object[0]);
            }
            if (fh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            zv1 zv1Var = new zv1(l);
            zv1Var.P9 = true;
            qm5 N = launchActivity.N();
            bl3 bl3Var = this.c;
            if (bl3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (bl3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).U(zv1Var, z, z2);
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
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
