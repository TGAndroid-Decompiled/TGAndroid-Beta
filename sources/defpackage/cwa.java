package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class cwa extends oo9 {
    public final byte i3;
    public final bxa j3;

    public cwa(bxa bxaVar, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.i3 = b;
        this.j3 = bxaVar;
    }

    @Override
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        bxa bxaVar = this.j3;
        switch (b) {
            case 0:
                if (bxaVar.b2 && bxaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < an.M(f2) + bxaVar.A2.b) {
                    return false;
                }
                return true;
            default:
                if (bxaVar.b2 && bxaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < an.M(f2) + bxaVar.A2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.i3;
        float f = 58.0f;
        bxa bxaVar = this.j3;
        switch (b) {
            case 0:
                oo9 oo9Var = bxaVar.y1;
                if (oo9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = bxaVar.j2;
                    if (bxaVar.b2 && bxaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, an.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (oo9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                oo9 oo9Var2 = bxaVar.y1;
                if (oo9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = bxaVar.j2;
                    if (bxaVar.b2 && bxaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, an.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (oo9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
