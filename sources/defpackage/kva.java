package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class kva extends un9 {
    public final byte i3;
    public final jwa j3;

    public kva(jwa jwaVar, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.i3 = b;
        this.j3 = jwaVar;
    }

    @Override
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        jwa jwaVar = this.j3;
        switch (b) {
            case 0:
                if (jwaVar.b2 && jwaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < cn.M(f2) + jwaVar.A2.b) {
                    return false;
                }
                return true;
            default:
                if (jwaVar.b2 && jwaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < cn.M(f2) + jwaVar.A2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.i3;
        float f = 58.0f;
        jwa jwaVar = this.j3;
        switch (b) {
            case 0:
                un9 un9Var = jwaVar.y1;
                if (un9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = jwaVar.j2;
                    if (jwaVar.b2 && jwaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cn.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (un9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                un9 un9Var2 = jwaVar.y1;
                if (un9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = jwaVar.j2;
                    if (jwaVar.b2 && jwaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cn.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (un9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
