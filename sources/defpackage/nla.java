package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class nla extends hf9 {
    public final byte g3;
    public final nma h3;

    public nla(nma nmaVar, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.g3 = b;
        this.h3 = nmaVar;
    }

    @Override
    public final boolean J0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        nma nmaVar = this.h3;
        switch (b) {
            case 0:
                if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + nmaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + nmaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        nma nmaVar = this.h3;
        switch (b) {
            case 0:
                hf9 hf9Var = nmaVar.v1;
                if (hf9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = nmaVar.g2;
                    if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (hf9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                hf9 hf9Var2 = nmaVar.v1;
                if (hf9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = nmaVar.g2;
                    if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (hf9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
