package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class iv7 implements Runnable {
    public final byte a;
    public final ov7 b;
    public final long c;

    public iv7(ov7 ov7Var, long j, byte b) {
        this.a = b;
        this.b = ov7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ov7 ov7Var = this.b;
        switch (b) {
            case 0:
                ule uleVar = ov7Var.b;
                FrameLayout b2 = ov7Var.b();
                e eVar = ov7Var.a;
                Context context = eVar.getContext();
                if (b2 != null) {
                    eVar = null;
                }
                o41 v = v41.v(context, eVar, b2, 1, this.c, 1, yle.u0(yle.oj, uleVar), yle.u0(yle.qj, uleVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 1:
                ov7Var.getClass();
                ov7Var.k(yv1.ra(j));
                return;
            default:
                ov7Var.getClass();
                ov7Var.k(ProfileActivity.m3(j));
                return;
        }
    }
}
