package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class gla extends ye9 {
    public final byte g3;
    public final gma h3;

    public gla(gma gmaVar, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.g3 = b;
        this.h3 = gmaVar;
    }

    @Override
    public final boolean J0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        gma gmaVar = this.h3;
        switch (b) {
            case 0:
                if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < am.M(f2) + gmaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < am.M(f2) + gmaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        gma gmaVar = this.h3;
        switch (b) {
            case 0:
                ye9 ye9Var = gmaVar.v1;
                if (ye9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = gmaVar.g2;
                    if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, am.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ye9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                ye9 ye9Var2 = gmaVar.v1;
                if (ye9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = gmaVar.g2;
                    if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, am.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ye9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
