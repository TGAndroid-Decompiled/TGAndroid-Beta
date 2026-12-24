package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class uoa extends bi9 {
    public final byte f3;
    public final tpa g3;

    public uoa(tpa tpaVar, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = tpaVar;
    }

    @Override
    public final boolean L0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        tpa tpaVar = this.g3;
        switch (b) {
            case 0:
                if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + tpaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + tpaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        tpa tpaVar = this.g3;
        switch (b) {
            case 0:
                bi9 bi9Var = tpaVar.v1;
                if (bi9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = tpaVar.g2;
                    if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bi9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                bi9 bi9Var2 = tpaVar.v1;
                if (bi9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = tpaVar.g2;
                    if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bi9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
