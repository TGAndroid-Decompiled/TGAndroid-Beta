package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class iia extends tb9 {
    public final byte f3;
    public final ija g3;

    public iia(ija ijaVar, Context context, ysb ysbVar, byte b) {
        super(context, ysbVar);
        this.f3 = b;
        this.g3 = ijaVar;
    }

    @Override
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        ija ijaVar = this.g3;
        switch (b) {
            case 0:
                if (ijaVar.Y1 && ijaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < gl.M(f2) + ijaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (ijaVar.Y1 && ijaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < gl.M(f2) + ijaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        ija ijaVar = this.g3;
        switch (b) {
            case 0:
                tb9 tb9Var = ijaVar.v1;
                if (tb9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = ijaVar.g2;
                    if (ijaVar.Y1 && ijaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (tb9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                tb9 tb9Var2 = ijaVar.v1;
                if (tb9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = ijaVar.g2;
                    if (ijaVar.Y1 && ijaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (tb9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
