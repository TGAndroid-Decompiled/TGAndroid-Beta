package defpackage;

import android.app.Activity;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class phf implements re, x26 {
    public final boolean a;
    public final Activity b;
    public final j5 c;
    public final tub d;
    public final String e;
    public final qzc f;
    public final boolean h;
    public final boolean n;
    public final e r;

    public phf(qzc qzcVar, tub tubVar, String str, boolean z, boolean z2, boolean z3, Activity activity, e eVar, j5 j5Var) {
        this.f = qzcVar;
        this.d = tubVar;
        this.e = str;
        this.a = z;
        this.h = z2;
        this.n = z3;
        this.b = activity;
        this.r = eVar;
        this.c = j5Var;
    }

    @Override
    public final void a(p5c p5cVar, boolean z, boolean z2, boolean z3) {
        boolean z4 = this.a;
        Activity activity = this.b;
        j5 j5Var = this.c;
        tub tubVar = this.d;
        String str = this.e;
        if (z4 && z2) {
            mg5.O0((LaunchActivity) activity, j5Var, tubVar, p5cVar, z, str);
            return;
        }
        qzc qzcVar = this.f;
        boolean z5 = this.h;
        boolean z6 = this.n;
        e eVar = this.r;
        if (!z && str != null) {
            xhf xhfVar = new xhf(activity, tubVar, qzcVar, tubVar, str, p5cVar, z5, z6, z4, activity, eVar, j5Var, z3);
            if (eVar != null) {
                eVar.showDialog(xhfVar);
                return;
            }
            return;
        }
        yhf.b(qzcVar, tubVar, str, p5cVar, z, z5, z6, z4, activity, eVar, j5Var, false, true, z3);
    }

    @Override
    public final void u(ze zeVar, int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        final qzc qzcVar = this.f;
        final tub tubVar = this.d;
        final String str = this.e;
        final boolean z = this.a;
        final boolean z2 = this.h;
        final boolean z3 = this.n;
        final Activity activity = this.b;
        final e eVar = this.r;
        final j5 j5Var = this.c;
        if (sharedInstance != null) {
            VoIPService.getSharedInstance().hangUp(new Runnable() {
                @Override
                public final void run() {
                    yhf.a = 0L;
                    yhf.b(qzc.this, tubVar, str, null, false, z, z2, z3, activity, eVar, j5Var, true, true, false);
                }
            });
        } else {
            yhf.b(qzcVar, tubVar, str, null, false, z, z2, z3, activity, eVar, j5Var, true, true, false);
        }
    }

    public phf(boolean z, Activity activity, j5 j5Var, tub tubVar, String str, qzc qzcVar, boolean z2, boolean z3, e eVar) {
        this.a = z;
        this.b = activity;
        this.c = j5Var;
        this.d = tubVar;
        this.e = str;
        this.f = qzcVar;
        this.h = z2;
        this.n = z3;
        this.r = eVar;
    }
}
