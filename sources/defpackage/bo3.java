package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class bo3 implements zo5, fo9 {
    public final zp3 a;

    public bo3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    @Override
    public final void a(ap5 ap5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(zs7.a(-j, 0L));
        zp3 zp3Var = this.a;
        tp3 tp3Var = zp3Var.H2;
        if (zp3Var.G2) {
            zp3Var.removeSelfFromStack();
        }
        tp3Var.s(zp3Var, arrayList, null, true, zp3Var.O2, zp3Var.P2, zp3Var.Q2, null);
    }

    @Override
    public final boolean mo9d(float f, float f2, int i, View view) {
        boolean z = view instanceof pc9;
        zp3 zp3Var = this.a;
        if (z) {
            pc9 pc9Var = (pc9) view;
            if (pc9Var.r0) {
                zp3Var.q5(pc9Var.getDialogId(), view);
                return true;
            }
        }
        gp3 gp3Var = zp3Var.G0;
        tda tdaVar = gp3Var.e0;
        return zp3Var.L4(view, i, f, gp3Var.h0);
    }

    @Override
    public final void g() {
        Point point = an.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final void j(float f) {
        Point point = an.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
