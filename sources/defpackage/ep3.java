package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;
public final class ep3 implements mp3, v05 {
    public final byte a;
    public final lp3 b;

    public ep3(lp3 lp3Var, byte b) {
        this.a = b;
        this.b = lp3Var;
    }

    public final int a(float f, float f2) {
        lp3 lp3Var = this.b;
        RectF rectF = lp3Var.y;
        if (lp3Var.p(rectF)) {
            return lp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        lp3 lp3Var = this.b;
        switch (b) {
            case 3:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                d dVar = lp3Var.f;
                dVar.a.b2.getLocationInWindow(iArr);
                lp3Var.w.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
                dVar.a(canvas);
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                d dVar2 = lp3Var.f;
                dVar2.a.b2.getLocationInWindow(iArr3);
                lp3Var.w.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr3[0] - iArr4[0], iArr3[1] - iArr4[1]);
                dVar2.a(canvas);
                canvas.restore();
                return;
        }
    }
}
