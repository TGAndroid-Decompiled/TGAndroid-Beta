package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
public final class da1 extends FrameLayout {
    public final byte a;
    public int b;
    public final r18 c;

    public da1(r18 r18Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = r18Var;
        this.b = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((pa1) r18Var).P.f();
                    return;
                }
                return;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > cm.M(20.0f)) {
                    ah2 ah2Var = (ah2) r18Var;
                    ah2Var.b.E0(ah2Var.Z - 1);
                }
                this.b = i5;
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = cm.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    yl5 yl5Var = (yl5) r18Var;
                    yl5Var.y = false;
                    yl5Var.a();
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

    public da1(pa1 pa1Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = pa1Var;
    }
}
