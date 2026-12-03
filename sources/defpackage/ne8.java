package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class ne8 extends FrameLayout {
    public le8[] a;
    public cs6[] b;
    public int c;
    public me8 d;
    public Paint e;

    public final void a(int i, cs6 cs6Var) {
        this.b[i] = cs6Var;
        le8[] le8VarArr = this.a;
        if (cs6Var != null) {
            ms6 ms6Var = cs6Var.d;
            le8 le8Var = le8VarArr[i];
            bf0 bf0Var = le8Var.a;
            bf0Var.r();
            if (ms6Var != null && ms6Var.I != null) {
                bf0Var.s(ms6Var.J, ms6Var.K, true);
                boolean z = ms6Var.b;
                int i2 = ms6Var.C;
                if (z) {
                    StringBuilder l = ep9.l(i2, "vthumb://", ":");
                    l.append(ms6Var.I);
                    bf0Var.p(l.toString(), null, wtb.R4);
                } else {
                    StringBuilder l2 = ep9.l(i2, "thumb://", ":");
                    l2.append(ms6Var.I);
                    bf0Var.p(l2.toString(), null, wtb.R4);
                }
            } else {
                bf0Var.setImageDrawable(wtb.R4);
            }
            le8Var.b.setText(cs6Var.c);
            le8Var.c.setText(String.format("%d", Integer.valueOf(cs6Var.e.size())));
            return;
        }
        le8VarArr[i].setVisibility(4);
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
