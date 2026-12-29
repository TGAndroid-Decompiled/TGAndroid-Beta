package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ona extends ch9 {
    public final byte i3;
    public final noa j3;

    public ona(noa noaVar, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.i3 = b;
        this.j3 = noaVar;
    }

    @Override
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        noa noaVar = this.j3;
        switch (b) {
            case 0:
                if (noaVar.b2 && noaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < nm.M(f2) + noaVar.A2.b) {
                    return false;
                }
                return true;
            default:
                if (noaVar.b2 && noaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < nm.M(f2) + noaVar.A2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.i3;
        float f = 58.0f;
        noa noaVar = this.j3;
        switch (b) {
            case 0:
                ch9 ch9Var = noaVar.y1;
                if (ch9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = noaVar.j2;
                    if (noaVar.b2 && noaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ch9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                ch9 ch9Var2 = noaVar.y1;
                if (ch9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = noaVar.j2;
                    if (noaVar.b2 && noaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ch9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
