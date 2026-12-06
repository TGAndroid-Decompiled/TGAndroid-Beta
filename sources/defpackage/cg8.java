package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class cg8 extends FrameLayout {
    public ag8[] a;
    public ss6[] b;
    public int c;
    public bg8 d;
    public Paint e;

    public final void a(int i, ss6 ss6Var) {
        this.b[i] = ss6Var;
        ag8[] ag8VarArr = this.a;
        if (ss6Var != null) {
            ct6 ct6Var = ss6Var.d;
            ag8 ag8Var = ag8VarArr[i];
            gf0 gf0Var = ag8Var.a;
            gf0Var.r();
            if (ct6Var != null && ct6Var.I != null) {
                gf0Var.s(ct6Var.J, ct6Var.K, true);
                boolean z = ct6Var.b;
                int i2 = ct6Var.C;
                if (z) {
                    StringBuilder m = to9.m(i2, "vthumb://", ":");
                    m.append(ct6Var.I);
                    gf0Var.p(m.toString(), null, svb.R4);
                } else {
                    StringBuilder m2 = to9.m(i2, "thumb://", ":");
                    m2.append(ct6Var.I);
                    gf0Var.p(m2.toString(), null, svb.R4);
                }
            } else {
                gf0Var.setImageDrawable(svb.R4);
            }
            ag8Var.b.setText(ss6Var.c);
            ag8Var.c.setText(String.format("%d", Integer.valueOf(ss6Var.e.size())));
            return;
        }
        ag8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (ul.Q1()) {
            M = ((ul.M(490.0f) - ul.M(12.0f)) - (ul.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((ul.q.x - ul.M(12.0f)) - (ul.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = ul.M(4.0f);
            layoutParams.leftMargin = (ul.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, er8.B(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            ag8[] ag8VarArr = this.a;
            if (i3 < ag8VarArr.length) {
                ag8 ag8Var = ag8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                ag8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(bg8 bg8Var) {
        this.d = bg8Var;
    }
}
