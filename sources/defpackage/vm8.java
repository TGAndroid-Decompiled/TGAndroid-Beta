package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class vm8 extends yc2 {
    public final byte Md;
    public final int Nd;
    public final int Od;

    public vm8(Context context, int i, vsb vsbVar, int i2, int i3, byte b) {
        super(context, i, false, null, vsbVar);
        this.Md = b;
        this.Nd = i2;
        this.Od = i3;
    }

    @Override
    public final void j1(Canvas canvas) {
        switch (this.Md) {
            case 0:
                this.S4 = 0;
                this.T4 = this.Q4.size() - 1;
                super.j1(canvas);
                return;
            default:
                this.S4 = 0;
                this.T4 = this.Q4.size() - 1;
                super.j1(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Md) {
            case 0:
                setMeasuredDimension(this.Nd, this.Od);
                return;
            default:
                setMeasuredDimension(this.Nd, this.Od);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.Md;
    }

    private final void h4(boolean z) {
    }

    private final void i4(boolean z) {
    }
}
