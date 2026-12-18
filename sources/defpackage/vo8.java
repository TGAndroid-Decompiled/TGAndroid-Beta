package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class vo8 extends FrameLayout {
    public to8[] a;
    public f07[] b;
    public int c;
    public uo8 d;
    public Paint e;

    public final void a(int i, f07 f07Var) {
        this.b[i] = f07Var;
        to8[] to8VarArr = this.a;
        if (f07Var != null) {
            p07 p07Var = f07Var.d;
            to8 to8Var = to8VarArr[i];
            xf0 xf0Var = (xf0) to8Var.b;
            xf0Var.r();
            if (p07Var != null && p07Var.I != null) {
                xf0Var.s(p07Var.J, p07Var.K, true);
                boolean z = p07Var.b;
                int i2 = p07Var.C;
                if (z) {
                    StringBuilder m = le9.m(i2, "vthumb://", ":");
                    m.append(p07Var.I);
                    xf0Var.p(m.toString(), null, j6c.L4);
                } else {
                    StringBuilder m2 = le9.m(i2, "thumb://", ":");
                    m2.append(p07Var.I);
                    xf0Var.p(m2.toString(), null, j6c.L4);
                }
            } else {
                xf0Var.setImageDrawable(j6c.L4);
            }
            ((TextView) to8Var.c).setText(f07Var.c);
            ((TextView) to8Var.d).setText(String.format("%d", Integer.valueOf(f07Var.e.size())));
            return;
        }
        to8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (cm.R1()) {
            M = ((cm.M(490.0f) - cm.M(12.0f)) - (cm.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((cm.q.x - cm.M(12.0f)) - (cm.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = cm.M(4.0f);
            layoutParams.leftMargin = (cm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(4.0f) + M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            to8[] to8VarArr = this.a;
            if (i3 < to8VarArr.length) {
                to8 to8Var = to8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                to8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(uo8 uo8Var) {
        this.d = uo8Var;
    }
}
