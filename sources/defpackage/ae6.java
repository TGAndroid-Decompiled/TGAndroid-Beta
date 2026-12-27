package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class ae6 implements us7 {
    public final LaunchActivity a;
    public final int b;
    public final zp3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final df h;

    public ae6(LaunchActivity launchActivity, int i, zp3 zp3Var, boolean z, ArrayList arrayList, Uri uri, df dfVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = zp3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = dfVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        df dfVar = this.h;
        String str = LaunchActivity.I1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle m = sw2.m("scrollToTopOnResume", true);
            if (!an.S1()) {
                e38.f(this.b).k(e38.s, new Object[0]);
            }
            if (dm3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            rx1 rx1Var = new rx1(m);
            rx1Var.X9 = true;
            yw5 O = launchActivity.O();
            zp3 zp3Var = this.c;
            if (zp3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (zp3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) O).U(rx1Var, z, z2);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.k0(true);
        }
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
