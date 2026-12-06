package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class rka extends ce9 {
    public final byte g3;
    public final qla h3;

    public rka(qla qlaVar, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.g3 = b;
        this.h3 = qlaVar;
    }

    @Override
    public final boolean J0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        qla qlaVar = this.h3;
        switch (b) {
            case 0:
                if (qlaVar.Y1 && qlaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < ul.M(f2) + qlaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (qlaVar.Y1 && qlaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < ul.M(f2) + qlaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        qla qlaVar = this.h3;
        switch (b) {
            case 0:
                ce9 ce9Var = qlaVar.v1;
                if (ce9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = qlaVar.g2;
                    if (qlaVar.Y1 && qlaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, ul.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ce9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                ce9 ce9Var2 = qlaVar.v1;
                if (ce9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = qlaVar.g2;
                    if (qlaVar.Y1 && qlaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, ul.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ce9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
