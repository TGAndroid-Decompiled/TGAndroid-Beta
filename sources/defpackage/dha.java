package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class dha extends rb9 {
    public final byte i3;
    public final bia j3;

    public dha(bia biaVar, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.i3 = b;
        this.j3 = biaVar;
    }

    @Override
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        bia biaVar = this.j3;
        switch (b) {
            case 0:
                if (biaVar.b2 && biaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < pm.M(f2) + biaVar.A2.b) {
                    return false;
                }
                return true;
            default:
                if (biaVar.b2 && biaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < pm.M(f2) + biaVar.A2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.i3;
        float f = 58.0f;
        bia biaVar = this.j3;
        switch (b) {
            case 0:
                rb9 rb9Var = biaVar.y1;
                if (rb9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = biaVar.j2;
                    if (biaVar.b2 && biaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (rb9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                rb9 rb9Var2 = biaVar.y1;
                if (rb9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = biaVar.j2;
                    if (biaVar.b2 && biaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (rb9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
