package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;
public final class nt3 implements vt3, y65 {
    public final byte a;
    public final ut3 b;

    public nt3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    public final int a(float f, float f2) {
        ut3 ut3Var = this.b;
        RectF rectF = ut3Var.y;
        if (ut3Var.p(rectF)) {
            return ut3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 3:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                e eVar = ut3Var.f;
                eVar.a.e2.getLocationInWindow(iArr);
                ut3Var.w.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
                eVar.a(canvas);
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                e eVar2 = ut3Var.f;
                eVar2.a.e2.getLocationInWindow(iArr3);
                ut3Var.w.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr3[0] - iArr4[0], iArr3[1] - iArr4[1]);
                eVar2.a(canvas);
                canvas.restore();
                return;
        }
    }
}
