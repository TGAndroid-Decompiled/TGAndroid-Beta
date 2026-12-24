package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class jq8 extends FrameLayout {
    public hq8[] a;
    public q17[] b;
    public int c;
    public iq8 d;
    public Paint e;

    public final void a(int i, q17 q17Var) {
        this.b[i] = q17Var;
        hq8[] hq8VarArr = this.a;
        if (q17Var != null) {
            a27 a27Var = q17Var.d;
            hq8 hq8Var = hq8VarArr[i];
            yg0 yg0Var = (yg0) hq8Var.b;
            yg0Var.r();
            if (a27Var != null && a27Var.I != null) {
                yg0Var.s(a27Var.J, a27Var.K, true);
                boolean z = a27Var.b;
                int i2 = a27Var.C;
                if (z) {
                    StringBuilder k = xyb.k(i2, "vthumb://", ":");
                    k.append(a27Var.I);
                    yg0Var.p(k.toString(), null, l8c.L4);
                } else {
                    StringBuilder k2 = xyb.k(i2, "thumb://", ":");
                    k2.append(a27Var.I);
                    yg0Var.p(k2.toString(), null, l8c.L4);
                }
            } else {
                yg0Var.setImageDrawable(l8c.L4);
            }
            ((TextView) hq8Var.c).setText(q17Var.c);
            ((TextView) hq8Var.d).setText(String.format("%d", Integer.valueOf(q17Var.e.size())));
            return;
        }
        hq8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (cn.S1()) {
            M = ((cn.M(490.0f) - cn.M(12.0f)) - (cn.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((cn.q.x - cn.M(12.0f)) - (cn.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = cn.M(4.0f);
            layoutParams.leftMargin = (cn.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(4.0f) + M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            hq8[] hq8VarArr = this.a;
            if (i3 < hq8VarArr.length) {
                hq8 hq8Var = hq8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                hq8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(iq8 iq8Var) {
        this.d = iq8Var;
    }
}
