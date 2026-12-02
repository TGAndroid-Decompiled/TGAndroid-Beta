package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class ne8 extends FrameLayout {
    public le8[] a;
    public bs6[] b;
    public int c;
    public me8 d;
    public Paint e;

    public final void a(int i, bs6 bs6Var) {
        this.b[i] = bs6Var;
        le8[] le8VarArr = this.a;
        if (bs6Var != null) {
            ls6 ls6Var = bs6Var.d;
            le8 le8Var = le8VarArr[i];
            af0 af0Var = le8Var.a;
            af0Var.r();
            if (ls6Var != null && ls6Var.I != null) {
                af0Var.s(ls6Var.J, ls6Var.K, true);
                boolean z = ls6Var.b;
                int i2 = ls6Var.C;
                if (z) {
                    StringBuilder m = dn9.m(i2, "vthumb://", ":");
                    m.append(ls6Var.I);
                    af0Var.p(m.toString(), null, xtb.R4);
                } else {
                    StringBuilder m2 = dn9.m(i2, "thumb://", ":");
                    m2.append(ls6Var.I);
                    af0Var.p(m2.toString(), null, xtb.R4);
                }
            } else {
                af0Var.setImageDrawable(xtb.R4);
            }
            le8Var.b.setText(bs6Var.c);
            le8Var.c.setText(String.format("%d", Integer.valueOf(bs6Var.e.size())));
            return;
        }
        le8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (ol.P1()) {
            M = ((ol.M(490.0f) - ol.M(12.0f)) - (ol.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((ol.q.x - ol.M(12.0f)) - (ol.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = ol.M(4.0f);
            layoutParams.leftMargin = (ol.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, op8.E(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            le8[] le8VarArr = this.a;
            if (i3 < le8VarArr.length) {
                le8 le8Var = le8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                le8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(me8 me8Var) {
        this.d = me8Var;
    }
}
