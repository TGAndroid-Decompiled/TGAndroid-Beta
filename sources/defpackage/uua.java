package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class uua extends bn9 {
    public final byte j3;
    public final tva k3;

    public uua(tva tvaVar, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        this.k3 = tvaVar;
    }

    @Override
    public final boolean K0(float f) {
        byte b = this.j3;
        float f2 = 58.0f;
        tva tvaVar = this.k3;
        switch (b) {
            case 0:
                if (tvaVar.b2 && tvaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < cm.M(f2) + tvaVar.A2.b) {
                    return false;
                }
                return true;
            default:
                if (tvaVar.b2 && tvaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < cm.M(f2) + tvaVar.A2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.j3;
        float f = 58.0f;
        tva tvaVar = this.k3;
        switch (b) {
            case 0:
                bn9 bn9Var = tvaVar.y1;
                if (bn9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = tvaVar.j2;
                    if (tvaVar.b2 && tvaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bn9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                bn9 bn9Var2 = tvaVar.y1;
                if (bn9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = tvaVar.j2;
                    if (tvaVar.b2 && tvaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bn9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
