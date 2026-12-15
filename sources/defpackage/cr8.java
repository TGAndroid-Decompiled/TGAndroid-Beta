package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class cr8 extends yd2 {
    public final byte je;
    public final int ke;
    public final int le;

    public cr8(Context context, int i, yxb yxbVar, int i2, int i3, byte b) {
        super(context, i, false, null, yxbVar);
        this.je = b;
        this.ke = i2;
        this.le = i3;
    }

    @Override
    public final void i1(Canvas canvas) {
        switch (this.je) {
            case 0:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.i1(canvas);
                return;
            default:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.i1(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.je) {
            case 0:
                setMeasuredDimension(this.ke, this.le);
                return;
            default:
                setMeasuredDimension(this.ke, this.le);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.je;
    }

    private final void m4(boolean z) {
    }

    private final void n4(boolean z) {
    }
}
