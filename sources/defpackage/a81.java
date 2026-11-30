package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
public final class a81 extends FrameLayout {
    public final byte a;
    public int b;
    public final hq7 c;

    public a81(hq7 hq7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = hq7Var;
        this.b = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((l81) hq7Var).M.f();
                    return;
                }
                return;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > hl.M(20.0f)) {
                    zd2 zd2Var = (zd2) hq7Var;
                    zd2Var.b.B0(zd2Var.W - 1);
                }
                this.b = i5;
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = hl.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    tc5 tc5Var = (tc5) hq7Var;
                    tc5Var.y = false;
                    tc5Var.a();
                }
                this.b = i7;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                if (i == 8) {
                    this.b = -1;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public a81(l81 l81Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = l81Var;
    }
}
