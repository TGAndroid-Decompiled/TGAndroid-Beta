package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class uma extends eg9 {
    public final byte g3;
    public final una h3;

    public uma(una unaVar, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.g3 = b;
        this.h3 = unaVar;
    }

    @Override
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        una unaVar = this.h3;
        switch (b) {
            case 0:
                if (unaVar.Y1 && unaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + unaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (unaVar.Y1 && unaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + unaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        una unaVar = this.h3;
        switch (b) {
            case 0:
                eg9 eg9Var = unaVar.v1;
                if (eg9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = unaVar.g2;
                    if (unaVar.Y1 && unaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (eg9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                eg9 eg9Var2 = unaVar.v1;
                if (eg9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = unaVar.g2;
                    if (unaVar.Y1 && unaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (eg9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
