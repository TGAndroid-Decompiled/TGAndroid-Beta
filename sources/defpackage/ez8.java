package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ez8 extends wf2 {
    public final byte Ke;
    public final int Le;
    public final int Me;

    public ez8(Context context, int i, krd krdVar, int i2, int i3, byte b) {
        super(context, i, false, null, krdVar);
        this.Ke = b;
        this.Le = i2;
        this.Me = i3;
    }

    @Override
    public final void l1(Canvas canvas) {
        switch (this.Ke) {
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
        switch (this.Ke) {
            case 0:
                setMeasuredDimension(this.Le, this.Me);
                return;
            default:
                setMeasuredDimension(this.Le, this.Me);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.Ke;
    }

    private final void A4(boolean z) {
    }

    private final void B4(boolean z) {
    }
}
