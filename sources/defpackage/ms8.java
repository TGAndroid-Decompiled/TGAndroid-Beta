package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ms8 extends pd2 {
    public final byte Ye;
    public final int Ze;
    public final int af;

    public ms8(Context context, int i, ule uleVar, int i2, int i3, byte b) {
        super(context, i, false, null, uleVar);
        this.Ye = b;
        this.Ze = i2;
        this.af = i3;
    }

    @Override
    public final void l1(Canvas canvas) {
        switch (this.Ye) {
            case 0:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.l1(canvas);
                return;
            default:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.l1(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Ye) {
            case 0:
                setMeasuredDimension(this.Ze, this.af);
                return;
            default:
                setMeasuredDimension(this.Ze, this.af);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.Ye;
    }

    private final void E4(boolean z) {
    }

    private final void F4(boolean z) {
    }
}
