package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
public final class a91 extends FrameLayout {
    public final byte a;
    public int b;
    public final kp7 c;

    public a91(kp7 kp7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = kp7Var;
        this.b = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((m91) kp7Var).M.f();
                    return;
                }
                return;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > hm.L(20.0f)) {
                    we2 we2Var = (we2) kp7Var;
                    we2Var.b.A0(we2Var.W - 1);
                }
                this.b = i5;
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = hm.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    mc5 mc5Var = (mc5) kp7Var;
                    mc5Var.y = false;
                    mc5Var.a();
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

    public a91(m91 m91Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = m91Var;
    }
}
