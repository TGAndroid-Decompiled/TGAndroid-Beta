package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class eha extends ra9 {
    public final byte f3;
    public final dia g3;

    public eha(dia diaVar, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.f3 = b;
        this.g3 = diaVar;
    }

    @Override
    public final boolean H0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        dia diaVar = this.g3;
        switch (b) {
            case 0:
                if (diaVar.c2 && diaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < hl.M(f2) + diaVar.B2.b) {
                    return false;
                }
                return true;
            default:
                if (diaVar.c2 && diaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < hl.M(f2) + diaVar.B2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        dia diaVar = this.g3;
        switch (b) {
            case 0:
                ra9 ra9Var = diaVar.z1;
                if (ra9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = diaVar.k2;
                    if (diaVar.c2 && diaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ra9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                ra9 ra9Var2 = diaVar.z1;
                if (ra9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = diaVar.k2;
                    if (diaVar.c2 && diaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ra9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
