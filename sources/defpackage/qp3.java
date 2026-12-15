package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;
public final class qp3 implements yp3, l15 {
    public final byte a;
    public final xp3 b;

    public qp3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    public final int a(float f, float f2) {
        xp3 xp3Var = this.b;
        RectF rectF = xp3Var.y;
        if (xp3Var.p(rectF)) {
            return xp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        xp3 xp3Var = this.b;
        switch (b) {
            case 3:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                d dVar = xp3Var.f;
                dVar.a.b2.getLocationInWindow(iArr);
                xp3Var.w.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
                dVar.a(canvas);
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                d dVar2 = xp3Var.f;
                dVar2.a.b2.getLocationInWindow(iArr3);
                xp3Var.w.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr3[0] - iArr4[0], iArr3[1] - iArr4[1]);
                dVar2.a(canvas);
                canvas.restore();
                return;
        }
    }
}
