package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class u46 implements qi7 {
    public final LaunchActivity a;
    public final int b;
    public final jl3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final bf h;

    public u46(LaunchActivity launchActivity, int i, jl3 jl3Var, boolean z, ArrayList arrayList, Uri uri, bf bfVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = jl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = bfVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        bf bfVar = this.h;
        String str = LaunchActivity.I1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle m = os2.m("scrollToTopOnResume", true);
            if (!pm.S1()) {
                ws7.f(this.b).k(ws7.s, new Object[0]);
            }
            if (nth.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            wu1 wu1Var = new wu1(m);
            wu1Var.X9 = true;
            fo5 O = launchActivity.O();
            jl3 jl3Var = this.c;
            if (jl3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (jl3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) O).U(wu1Var, z, z2);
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
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
