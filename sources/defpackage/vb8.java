package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class vb8 extends FrameLayout {
    public tb8[] a;
    public bq6[] b;
    public int c;
    public ub8 d;
    public Paint e;

    public final void a(int i, bq6 bq6Var) {
        this.b[i] = bq6Var;
        tb8[] tb8VarArr = this.a;
        if (bq6Var != null) {
            lq6 lq6Var = bq6Var.d;
            tb8 tb8Var = tb8VarArr[i];
            df0 df0Var = tb8Var.a;
            df0Var.r();
            if (lq6Var != null && lq6Var.I != null) {
                df0Var.s(lq6Var.J, lq6Var.K, true);
                boolean z = lq6Var.b;
                int i2 = lq6Var.C;
                if (z) {
                    StringBuilder m = mk9.m(i2, "vthumb://", ":");
                    m.append(lq6Var.I);
                    df0Var.p(m.toString(), null, brb.R4);
                } else {
                    StringBuilder m2 = mk9.m(i2, "thumb://", ":");
                    m2.append(lq6Var.I);
                    df0Var.p(m2.toString(), null, brb.R4);
                }
            } else {
                df0Var.setImageDrawable(brb.R4);
            }
            tb8Var.b.setText(bq6Var.c);
            tb8Var.c.setText(String.format("%d", Integer.valueOf(bq6Var.e.size())));
            return;
        }
        tb8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        View[] viewArr = this.a;
        if (hm.O1()) {
            L = ((hm.L(490.0f) - hm.L(12.0f)) - (hm.L(4.0f) * (this.c - 1))) / this.c;
        } else {
            L = ((hm.q.x - hm.L(12.0f)) - (hm.L(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = hm.L(4.0f);
            layoutParams.leftMargin = (hm.L(4.0f) + L) * i3;
            layoutParams.width = L;
            layoutParams.height = L;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, um8.E(4.0f, L, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            tb8[] tb8VarArr = this.a;
            if (i3 < tb8VarArr.length) {
                tb8 tb8Var = tb8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                tb8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(ub8 ub8Var) {
        this.d = ub8Var;
    }
}
