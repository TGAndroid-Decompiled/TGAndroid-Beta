package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ep8 extends qd2 {
    public final byte Nd;
    public final int Od;
    public final int Pd;

    public ep8(Context context, int i, nvb nvbVar, int i2, int i3, byte b) {
        super(context, i, false, null, nvbVar);
        this.Nd = b;
        this.Od = i2;
        this.Pd = i3;
    }

    @Override
    public final void i1(Canvas canvas) {
        switch (this.Nd) {
            case 0:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.i1(canvas);
                return;
            default:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.i1(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Nd) {
            case 0:
                setMeasuredDimension(this.Od, this.Pd);
                return;
            default:
                setMeasuredDimension(this.Od, this.Pd);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.Nd;
    }

    private final void f4(boolean z) {
    }

    private final void g4(boolean z) {
    }
}
