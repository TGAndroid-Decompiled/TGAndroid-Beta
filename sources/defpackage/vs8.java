package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class vs8 extends yd2 {
    public final int Ae;
    public final int Be;
    public final byte ze;

    public vs8(Context context, int i, k0c k0cVar, int i2, int i3, byte b) {
        super(context, i, false, null, k0cVar);
        this.ze = b;
        this.Ae = i2;
        this.Be = i3;
    }

    @Override
    public final void j1(Canvas canvas) {
        switch (this.ze) {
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
        switch (this.ze) {
            case 0:
                setMeasuredDimension(this.Ae, this.Be);
                return;
            default:
                setMeasuredDimension(this.Ae, this.Be);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.ze;
    }

    private final void w4(boolean z) {
    }

    private final void x4(boolean z) {
    }
}
