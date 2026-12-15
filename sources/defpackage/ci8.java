package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ci8 extends FrameLayout {
    public ai8[] a;
    public iu6[] b;
    public int c;
    public bi8 d;
    public Paint e;

    public final void a(int i, iu6 iu6Var) {
        this.b[i] = iu6Var;
        ai8[] ai8VarArr = this.a;
        if (iu6Var != null) {
            tu6 tu6Var = iu6Var.d;
            ai8 ai8Var = ai8VarArr[i];
            mf0 mf0Var = (mf0) ai8Var.b;
            mf0Var.r();
            if (tu6Var != null && tu6Var.I != null) {
                mf0Var.s(tu6Var.J, tu6Var.K, true);
                boolean z = tu6Var.b;
                int i2 = tu6Var.C;
                if (z) {
                    StringBuilder l = ps9.l(i2, "vthumb://", ":");
                    l.append(tu6Var.I);
                    mf0Var.p(l.toString(), null, cyb.L4);
                } else {
                    StringBuilder l2 = ps9.l(i2, "thumb://", ":");
                    l2.append(tu6Var.I);
                    mf0Var.p(l2.toString(), null, cyb.L4);
                }
            } else {
                mf0Var.setImageDrawable(cyb.L4);
            }
            ((TextView) ai8Var.c).setText(iu6Var.c);
            ((TextView) ai8Var.d).setText(String.format("%d", Integer.valueOf(iu6Var.e.size())));
            return;
        }
        ai8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (bm.R1()) {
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
            ai8[] ai8VarArr = this.a;
            if (i3 < ai8VarArr.length) {
                ai8 ai8Var = ai8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                ai8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(bi8 bi8Var) {
        this.d = bi8Var;
    }
}
