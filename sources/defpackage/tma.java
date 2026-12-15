package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class tma extends dg9 {
    public final byte g3;
    public final tna h3;

    public tma(tna tnaVar, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.g3 = b;
        this.h3 = tnaVar;
    }

    @Override
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        tna tnaVar = this.h3;
        switch (b) {
            case 0:
                if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + tnaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + tnaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        tna tnaVar = this.h3;
        switch (b) {
            case 0:
                dg9 dg9Var = tnaVar.v1;
                if (dg9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = tnaVar.g2;
                    if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (dg9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                dg9 dg9Var2 = tnaVar.v1;
                if (dg9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = tnaVar.g2;
                    if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (dg9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
