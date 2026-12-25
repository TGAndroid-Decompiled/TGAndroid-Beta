package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class fe6 implements ks7 {
    public final LaunchActivity a;
    public final int b;
    public final eq3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final ef h;

    public fe6(LaunchActivity launchActivity, int i, eq3 eq3Var, boolean z, ArrayList arrayList, Uri uri, ef efVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = eq3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = efVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        ef efVar = this.h;
        String str = LaunchActivity.I1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle m = yw2.m("scrollToTopOnResume", true);
            if (!cn.S1()) {
                v28.f(this.b).k(v28.s, new Object[0]);
            }
            if (im3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            wx1 wx1Var = new wx1(m);
            wx1Var.W9 = true;
            dx5 O = launchActivity.O();
            eq3 eq3Var = this.c;
            if (eq3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (eq3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) O).U(wx1Var, z, z2);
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
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
