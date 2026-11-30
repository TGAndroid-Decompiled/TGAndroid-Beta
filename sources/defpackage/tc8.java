package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class tc8 extends FrameLayout {
    public rc8[] a;
    public kq6[] b;
    public int c;
    public sc8 d;
    public Paint e;

    public final void a(int i, kq6 kq6Var) {
        this.b[i] = kq6Var;
        rc8[] rc8VarArr = this.a;
        if (kq6Var != null) {
            uq6 uq6Var = kq6Var.d;
            rc8 rc8Var = rc8VarArr[i];
            de0 de0Var = rc8Var.a;
            de0Var.r();
            if (uq6Var != null && uq6Var.I != null) {
                de0Var.s(uq6Var.J, uq6Var.K, true);
                boolean z = uq6Var.b;
                int i2 = uq6Var.C;
                if (z) {
                    StringBuilder l = jl9.l(i2, "vthumb://", ":");
                    l.append(uq6Var.I);
                    de0Var.p(l.toString(), null, xrb.R4);
                } else {
                    StringBuilder l2 = jl9.l(i2, "thumb://", ":");
                    l2.append(uq6Var.I);
                    de0Var.p(l2.toString(), null, xrb.R4);
                }
            } else {
                de0Var.setImageDrawable(xrb.R4);
            }
            rc8Var.b.setText(kq6Var.c);
            rc8Var.c.setText(String.format("%d", Integer.valueOf(kq6Var.e.size())));
            return;
        }
        rc8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (hl.P1()) {
            M = ((hl.M(490.0f) - hl.M(12.0f)) - (hl.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((hl.q.x - hl.M(12.0f)) - (hl.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = hl.M(4.0f);
            layoutParams.leftMargin = (hl.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, tn8.E(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            rc8[] rc8VarArr = this.a;
            if (i3 < rc8VarArr.length) {
                rc8 rc8Var = rc8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                rc8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(sc8 sc8Var) {
        this.d = sc8Var;
    }
}
