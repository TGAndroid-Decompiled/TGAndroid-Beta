package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class np0 implements yjf {
    public final rp0 a;
    public final wpc b;
    public final long c;
    public final long d;
    public final upc e;

    public np0(rp0 rp0Var, wpc wpcVar, long j, long j2, upc upcVar) {
        this.a = rp0Var;
        this.b = wpcVar;
        this.c = j;
        this.d = j2;
        this.e = upcVar;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        rp0 rp0Var = this.a;
        rp0Var.dismiss();
        if (this.b != null) {
            e T = LaunchActivity.T();
            if (T != null) {
                wu1 ra = wu1.ra(this.c);
                ra.whenFullyVisible(new op0(ra, this.d, (byte) 0));
                T.presentFragment(ra);
                return;
            }
            return;
        }
        pm.i3(new e20(rp0Var, this.e, (byte) 16), 220L);
    }
}
