package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class se8 extends FrameLayout {
    public qe8[] a;
    public ur6[] b;
    public int c;
    public re8 d;
    public Paint e;

    public final void a(int i, ur6 ur6Var) {
        this.b[i] = ur6Var;
        qe8[] qe8VarArr = this.a;
        if (ur6Var != null) {
            ds6 ds6Var = ur6Var.d;
            qe8 qe8Var = qe8VarArr[i];
            wf0 wf0Var = (wf0) qe8Var.b;
            wf0Var.r();
            if (ds6Var != null && ds6Var.I != null) {
                wf0Var.s(ds6Var.J, ds6Var.K, true);
                boolean z = ds6Var.b;
                int i2 = ds6Var.C;
                if (z) {
                    StringBuilder n = loa.n(i2, "vthumb://", ":");
                    n.append(ds6Var.I);
                    wf0Var.p(n.toString(), null, ave.L4);
                } else {
                    StringBuilder n2 = loa.n(i2, "thumb://", ":");
                    n2.append(ds6Var.I);
                    wf0Var.p(n2.toString(), null, ave.L4);
                }
            } else {
                wf0Var.setImageDrawable(ave.L4);
            }
            ((TextView) qe8Var.c).setText(ur6Var.c);
            ((TextView) qe8Var.d).setText(String.format("%d", Integer.valueOf(ur6Var.e.size())));
            return;
        }
        qe8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (pm.S1()) {
            M = ((pm.M(490.0f) - pm.M(12.0f)) - (pm.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((pm.q.x - pm.M(12.0f)) - (pm.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = pm.M(4.0f);
            layoutParams.leftMargin = (pm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(4.0f) + M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            qe8[] qe8VarArr = this.a;
            if (i3 < qe8VarArr.length) {
                qe8 qe8Var = qe8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                qe8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(re8 re8Var) {
        this.d = re8Var;
    }
}
