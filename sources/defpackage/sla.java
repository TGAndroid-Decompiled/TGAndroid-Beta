package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class sla extends kf9 {
    public final byte i3;
    public final rma j3;

    public sla(rma rmaVar, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.i3 = b;
        this.j3 = rmaVar;
    }

    @Override
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        rma rmaVar = this.j3;
        switch (b) {
            case 0:
                if (rmaVar.b2 && rmaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < nm.M(f2) + rmaVar.A2.b) {
                    return false;
                }
                return true;
            default:
                if (rmaVar.b2 && rmaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < nm.M(f2) + rmaVar.A2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.i3;
        float f = 58.0f;
        rma rmaVar = this.j3;
        switch (b) {
            case 0:
                kf9 kf9Var = rmaVar.y1;
                if (kf9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = rmaVar.j2;
                    if (rmaVar.b2 && rmaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (kf9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                kf9 kf9Var2 = rmaVar.y1;
                if (kf9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = rmaVar.j2;
                    if (rmaVar.b2 && rmaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (kf9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
