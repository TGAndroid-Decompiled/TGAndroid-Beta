package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ega extends u99 {
    public final byte f3;
    public final dha g3;

    public ega(dha dhaVar, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.f3 = b;
        this.g3 = dhaVar;
    }

    @Override
    public final boolean G0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        dha dhaVar = this.g3;
        switch (b) {
            case 0:
                if (dhaVar.c2 && dhaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < hm.L(f2) + dhaVar.B2.b) {
                    return false;
                }
                return true;
            default:
                if (dhaVar.c2 && dhaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < hm.L(f2) + dhaVar.B2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        dha dhaVar = this.g3;
        switch (b) {
            case 0:
                u99 u99Var = dhaVar.z1;
                if (u99Var.getVisibility() != 8) {
                    canvas.save();
                    int i = dhaVar.k2;
                    if (dhaVar.c2 && dhaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hm.L(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (u99Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                u99 u99Var2 = dhaVar.z1;
                if (u99Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = dhaVar.k2;
                    if (dhaVar.c2 && dhaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hm.L(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (u99Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
