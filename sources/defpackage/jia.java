package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class jia extends ub9 {
    public final byte f3;
    public final jja g3;

    public jia(jja jjaVar, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.f3 = b;
        this.g3 = jjaVar;
    }

    @Override
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        jja jjaVar = this.g3;
        switch (b) {
            case 0:
                if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < gl.M(f2) + jjaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < gl.M(f2) + jjaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        jja jjaVar = this.g3;
        switch (b) {
            case 0:
                ub9 ub9Var = jjaVar.v1;
                if (ub9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = jjaVar.g2;
                    if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ub9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                ub9 ub9Var2 = jjaVar.v1;
                if (ub9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = jjaVar.g2;
                    if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ub9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
