package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class mb8 extends FrameLayout {
    public kb8[] a;
    public hp6[] b;
    public int c;
    public lb8 d;
    public Paint e;

    public final void a(int i, hp6 hp6Var) {
        String str;
        this.b[i] = hp6Var;
        kb8[] kb8VarArr = this.a;
        if (hp6Var != null) {
            rp6 rp6Var = hp6Var.d;
            kb8 kb8Var = kb8VarArr[i];
            de0 de0Var = kb8Var.a;
            de0Var.r();
            if (rp6Var != null && (str = rp6Var.I) != null) {
                de0Var.s(rp6Var.J, rp6Var.K, true);
                boolean z = rp6Var.b;
                int i2 = rp6Var.C;
                if (z) {
                    de0Var.p(a2f.d("vthumb://", i2, ":", str), null, pqb.R4);
                } else {
                    de0Var.p(a2f.d("thumb://", i2, ":", str), null, pqb.R4);
                }
            } else {
                de0Var.setImageDrawable(pqb.R4);
            }
            kb8Var.b.setText(hp6Var.c);
            kb8Var.c.setText(String.format("%d", Integer.valueOf(hp6Var.e.size())));
            return;
        }
        kb8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (gl.P1()) {
            M = ((gl.M(490.0f) - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((gl.q.x - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = gl.M(4.0f);
            layoutParams.leftMargin = (gl.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, km8.E(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            kb8[] kb8VarArr = this.a;
            if (i3 < kb8VarArr.length) {
                kb8 kb8Var = kb8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                kb8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(lb8 lb8Var) {
        this.d = lb8Var;
    }
}
