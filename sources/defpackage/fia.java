package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class fia extends qb9 {
    public final byte f3;
    public final fja g3;

    public fia(fja fjaVar, Context context, vsb vsbVar, byte b) {
        super(context, vsbVar);
        this.f3 = b;
        this.g3 = fjaVar;
    }

    @Override
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        fja fjaVar = this.g3;
        switch (b) {
            case 0:
                if (fjaVar.Y1 && fjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < gl.M(f2) + fjaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (fjaVar.Y1 && fjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < gl.M(f2) + fjaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        fja fjaVar = this.g3;
        switch (b) {
            case 0:
                qb9 qb9Var = fjaVar.v1;
                if (qb9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = fjaVar.g2;
                    if (fjaVar.Y1 && fjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (qb9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                qb9 qb9Var2 = fjaVar.v1;
                if (qb9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = fjaVar.g2;
                    if (fjaVar.Y1 && fjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (qb9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
