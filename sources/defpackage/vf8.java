package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class vf8 extends FrameLayout {
    public tf8[] a;
    public ms6[] b;
    public int c;
    public uf8 d;
    public Paint e;

    public final void a(int i, ms6 ms6Var) {
        this.b[i] = ms6Var;
        tf8[] tf8VarArr = this.a;
        if (ms6Var != null) {
            ws6 ws6Var = ms6Var.d;
            tf8 tf8Var = tf8VarArr[i];
            bf0 bf0Var = tf8Var.a;
            bf0Var.r();
            if (ws6Var != null && ws6Var.I != null) {
                bf0Var.s(ws6Var.J, ws6Var.K, true);
                boolean z = ws6Var.b;
                int i2 = ws6Var.C;
                if (z) {
                    StringBuilder l = io9.l(i2, "vthumb://", ":");
                    l.append(ws6Var.I);
                    bf0Var.p(l.toString(), null, lvb.R4);
                } else {
                    StringBuilder l2 = io9.l(i2, "thumb://", ":");
                    l2.append(ws6Var.I);
                    bf0Var.p(l2.toString(), null, lvb.R4);
                }
            } else {
                bf0Var.setImageDrawable(lvb.R4);
            }
            tf8Var.b.setText(ms6Var.c);
            tf8Var.c.setText(String.format("%d", Integer.valueOf(ms6Var.e.size())));
            return;
        }
        tf8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (pl.Q1()) {
            M = ((pl.M(490.0f) - pl.M(12.0f)) - (pl.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((pl.q.x - pl.M(12.0f)) - (pl.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = pl.M(4.0f);
            layoutParams.leftMargin = (pl.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, xq8.E(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            tf8[] tf8VarArr = this.a;
            if (i3 < tf8VarArr.length) {
                tf8 tf8Var = tf8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                tf8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(uf8 uf8Var) {
        this.d = uf8Var;
    }
}
