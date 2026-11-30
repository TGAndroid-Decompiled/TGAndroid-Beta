package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;
public final class en3 implements mn3, vw4 {
    public final byte a;
    public final ln3 b;

    public en3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    public final int a(float f, float f2) {
        ln3 ln3Var = this.b;
        RectF rectF = ln3Var.y;
        if (ln3Var.p(rectF)) {
            return ln3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 3:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                d dVar = ln3Var.f;
                dVar.a.b2.getLocationInWindow(iArr);
                ln3Var.w.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
                dVar.a(canvas);
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                d dVar2 = ln3Var.f;
                dVar2.a.b2.getLocationInWindow(iArr3);
                ln3Var.w.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr3[0] - iArr4[0], iArr3[1] - iArr4[1]);
                dVar2.a(canvas);
                canvas.restore();
                return;
        }
    }
}
