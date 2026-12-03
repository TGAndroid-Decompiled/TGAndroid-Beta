package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class me8 extends FrameLayout {
    public ke8[] a;
    public as6[] b;
    public int c;
    public le8 d;
    public Paint e;

    public final void a(int i, as6 as6Var) {
        this.b[i] = as6Var;
        ke8[] ke8VarArr = this.a;
        if (as6Var != null) {
            ks6 ks6Var = as6Var.d;
            ke8 ke8Var = ke8VarArr[i];
            af0 af0Var = ke8Var.a;
            af0Var.r();
            if (ks6Var != null && ks6Var.I != null) {
                af0Var.s(ks6Var.J, ks6Var.K, true);
                boolean z = ks6Var.b;
                int i2 = ks6Var.C;
                if (z) {
                    StringBuilder m = cn9.m(i2, "vthumb://", ":");
                    m.append(ks6Var.I);
                    af0Var.p(m.toString(), null, wtb.R4);
                } else {
                    StringBuilder m2 = cn9.m(i2, "thumb://", ":");
                    m2.append(ks6Var.I);
                    af0Var.p(m2.toString(), null, wtb.R4);
                }
            } else {
                af0Var.setImageDrawable(wtb.R4);
            }
            ke8Var.b.setText(as6Var.c);
            ke8Var.c.setText(String.format("%d", Integer.valueOf(as6Var.e.size())));
            return;
        }
        ke8VarArr[i].setVisibility(4);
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
        super.onMeasure(i, np8.E(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            ke8[] ke8VarArr = this.a;
            if (i3 < ke8VarArr.length) {
                ke8 ke8Var = ke8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                ke8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(le8 le8Var) {
        this.d = le8Var;
    }
}
