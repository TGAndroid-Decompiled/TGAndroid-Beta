package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class uj8 extends FrameLayout {
    public sj8[] a;
    public mv6[] b;
    public int c;
    public tj8 d;
    public Paint e;

    public final void a(int i, mv6 mv6Var) {
        this.b[i] = mv6Var;
        sj8[] sj8VarArr = this.a;
        if (mv6Var != null) {
            xv6 xv6Var = mv6Var.d;
            sj8 sj8Var = sj8VarArr[i];
            mf0 mf0Var = (mf0) sj8Var.b;
            mf0Var.r();
            if (xv6Var != null && xv6Var.I != null) {
                mf0Var.s(xv6Var.J, xv6Var.K, true);
                boolean z = xv6Var.b;
                int i2 = xv6Var.C;
                if (z) {
                    StringBuilder m = nu9.m(i2, "vthumb://", ":");
                    m.append(xv6Var.I);
                    mf0Var.p(m.toString(), null, p0c.L4);
                } else {
                    StringBuilder m2 = nu9.m(i2, "thumb://", ":");
                    m2.append(xv6Var.I);
                    mf0Var.p(m2.toString(), null, p0c.L4);
                }
            } else {
                mf0Var.setImageDrawable(p0c.L4);
            }
            ((TextView) sj8Var.c).setText(mv6Var.c);
            ((TextView) sj8Var.d).setText(String.format("%d", Integer.valueOf(mv6Var.e.size())));
            return;
        }
        sj8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (bm.S1()) {
            M = ((bm.M(490.0f) - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((bm.q.x - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = bm.M(4.0f);
            layoutParams.leftMargin = (bm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(4.0f) + M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            sj8[] sj8VarArr = this.a;
            if (i3 < sj8VarArr.length) {
                sj8 sj8Var = sj8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                sj8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(tj8 tj8Var) {
        this.d = tj8Var;
    }
}
