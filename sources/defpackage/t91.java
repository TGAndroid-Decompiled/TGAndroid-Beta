package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
public final class t91 extends FrameLayout {
    public final byte a;
    public int b;
    public final ax7 c;

    public t91(ax7 ax7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = ax7Var;
        this.b = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((ea1) ax7Var).P.f();
                    return;
                }
                return;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > nm.M(20.0f)) {
                    mf2 mf2Var = (mf2) ax7Var;
                    mf2Var.b.E0(mf2Var.Z - 1);
                }
                this.b = i5;
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = nm.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    th5 th5Var = (th5) ax7Var;
                    th5Var.y = false;
                    th5Var.a();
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

    public t91(ea1 ea1Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = ea1Var;
    }
}
