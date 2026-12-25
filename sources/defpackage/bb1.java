package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
public final class bb1 extends FrameLayout {
    public final byte a;
    public int b;
    public final r28 c;

    public bb1(r28 r28Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = r28Var;
        this.b = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((mb1) r28Var).P.f();
                    return;
                }
                return;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > cn.M(20.0f)) {
                    bi2 bi2Var = (bi2) r28Var;
                    bi2Var.b.E0(bi2Var.Z - 1);
                }
                this.b = i5;
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = cn.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    bn5 bn5Var = (bn5) r28Var;
                    bn5Var.y = false;
                    bn5Var.a();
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

    public bb1(mb1 mb1Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = mb1Var;
    }
}
