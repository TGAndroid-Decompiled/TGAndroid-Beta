package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;
public final class ix3 extends n54 {
    public int U2;
    public boolean V2;
    public boolean W2;
    public final nx3 X2;

    public ix3(nx3 nx3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, k0c k0cVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, k0cVar, false, z4);
        this.X2 = nx3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nx3 nx3Var = this.X2;
        int i = nx3Var.L;
        if (i == 2 || i == 3) {
            nx3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        nx3 nx3Var = this.X2;
        if (nx3Var.b()) {
            int i6 = i4 - i2;
            if (!this.V2 && nx3Var.y) {
                this.W2 = true;
            }
            if (this.W2 && (i5 = this.U2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                vu8.u(animate().translationY(0.0f), kb.w, 250L);
                this.W2 = false;
            }
            this.V2 = nx3Var.y;
            this.U2 = i6;
        }
    }
}
