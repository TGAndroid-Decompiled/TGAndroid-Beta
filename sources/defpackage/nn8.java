package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class nn8 extends ld2 {
    public final byte Pd;
    public final int Qd;
    public final int Rd;

    public nn8(Context context, int i, rtb rtbVar, int i2, int i3, byte b) {
        super(context, i, false, null, rtbVar);
        this.Pd = b;
        this.Qd = i2;
        this.Rd = i3;
    }

    @Override
    public final void j1(Canvas canvas) {
        switch (this.Pd) {
            case 0:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.j1(canvas);
                return;
            default:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.j1(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Pd) {
            case 0:
                setMeasuredDimension(this.Qd, this.Rd);
                return;
            default:
                setMeasuredDimension(this.Qd, this.Rd);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.Pd;
    }

    private final void i4(boolean z) {
    }

    private final void j4(boolean z) {
    }
}
