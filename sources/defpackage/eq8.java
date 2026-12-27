package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class eq8 extends FrameLayout {
    public cq8[] a;
    public j17[] b;
    public int c;
    public dq8 d;
    public Paint e;

    public final void a(int i, j17 j17Var) {
        this.b[i] = j17Var;
        cq8[] cq8VarArr = this.a;
        if (j17Var != null) {
            t17 t17Var = j17Var.d;
            cq8 cq8Var = cq8VarArr[i];
            vg0 vg0Var = (vg0) cq8Var.b;
            vg0Var.r();
            if (t17Var != null && t17Var.I != null) {
                vg0Var.s(t17Var.J, t17Var.K, true);
                boolean z = t17Var.b;
                int i2 = t17Var.C;
                if (z) {
                    StringBuilder l = ayb.l(i2, "vthumb://", ":");
                    l.append(t17Var.I);
                    vg0Var.p(l.toString(), null, ord.L4);
                } else {
                    StringBuilder l2 = ayb.l(i2, "thumb://", ":");
                    l2.append(t17Var.I);
                    vg0Var.p(l2.toString(), null, ord.L4);
                }
            } else {
                vg0Var.setImageDrawable(ord.L4);
            }
            ((TextView) cq8Var.c).setText(j17Var.c);
            ((TextView) cq8Var.d).setText(String.format("%d", Integer.valueOf(j17Var.e.size())));
            return;
        }
        cq8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (an.S1()) {
            M = ((an.M(490.0f) - an.M(12.0f)) - (an.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((an.q.x - an.M(12.0f)) - (an.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = an.M(4.0f);
            layoutParams.leftMargin = (an.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(4.0f) + M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            cq8[] cq8VarArr = this.a;
            if (i3 < cq8VarArr.length) {
                cq8 cq8Var = cq8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                cq8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(dq8 dq8Var) {
        this.d = dq8Var;
    }
}
