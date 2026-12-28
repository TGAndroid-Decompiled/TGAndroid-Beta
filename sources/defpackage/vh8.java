package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class vh8 extends FrameLayout {
    public th8[] a;
    public lu6[] b;
    public int c;
    public uh8 d;
    public Paint e;

    public final void a(int i, lu6 lu6Var) {
        this.b[i] = lu6Var;
        th8[] th8VarArr = this.a;
        if (lu6Var != null) {
            uu6 uu6Var = lu6Var.d;
            th8 th8Var = th8VarArr[i];
            cg0 cg0Var = (cg0) th8Var.b;
            cg0Var.r();
            if (uu6Var != null && uu6Var.I != null) {
                cg0Var.s(uu6Var.J, uu6Var.K, true);
                boolean z = uu6Var.b;
                int i2 = uu6Var.C;
                if (z) {
                    StringBuilder m = emb.m(i2, "vthumb://", ":");
                    m.append(uu6Var.I);
                    cg0Var.p(m.toString(), null, aje.L4);
                } else {
                    StringBuilder m2 = emb.m(i2, "thumb://", ":");
                    m2.append(uu6Var.I);
                    cg0Var.p(m2.toString(), null, aje.L4);
                }
            } else {
                cg0Var.setImageDrawable(aje.L4);
            }
            ((TextView) th8Var.c).setText(lu6Var.c);
            ((TextView) th8Var.d).setText(String.format("%d", Integer.valueOf(lu6Var.e.size())));
            return;
        }
        th8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (nm.S1()) {
            M = ((nm.M(490.0f) - nm.M(12.0f)) - (nm.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((nm.q.x - nm.M(12.0f)) - (nm.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = nm.M(4.0f);
            layoutParams.leftMargin = (nm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(4.0f) + M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            th8[] th8VarArr = this.a;
            if (i3 < th8VarArr.length) {
                th8 th8Var = th8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                th8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(uh8 uh8Var) {
        this.d = uh8Var;
    }
}
