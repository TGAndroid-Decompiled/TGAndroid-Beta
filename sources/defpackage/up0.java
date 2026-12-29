package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class up0 implements ubf {
    public final yp0 a;
    public final anc b;
    public final long c;
    public final long d;
    public final ymc e;

    public up0(yp0 yp0Var, anc ancVar, long j, long j2, ymc ymcVar) {
        this.a = yp0Var;
        this.b = ancVar;
        this.c = j;
        this.d = j2;
        this.e = ymcVar;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        yp0 yp0Var = this.a;
        yp0Var.dismiss();
        if (this.b != null) {
            e T = LaunchActivity.T();
            if (T != null) {
                yv1 ra = yv1.ra(this.c);
                ra.whenFullyVisible(new vp0(ra, this.d, (byte) 0));
                T.presentFragment(ra);
                return;
            }
            return;
        }
        nm.i3(new j20(yp0Var, this.e, (byte) 16), 220L);
    }
}
