package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class fe6 implements ys7 {
    public final LaunchActivity a;
    public final int b;
    public final gq3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final ef h;

    public fe6(LaunchActivity launchActivity, int i, gq3 gq3Var, boolean z, ArrayList arrayList, Uri uri, ef efVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = gq3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = efVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        ef efVar = this.h;
        String str = LaunchActivity.J1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle m = ax2.m("scrollToTopOnResume", true);
            if (!cn.S1()) {
                j38.f(this.b).k(j38.s, new Object[0]);
            }
            if (km3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            yx1 yx1Var = new yx1(m);
            yx1Var.W9 = true;
            hx5 O = launchActivity.O();
            gq3 gq3Var = this.c;
            if (gq3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (gq3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) O).U(yx1Var, z, z2);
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
            tk4.g(e, true);
        }
    }
}
