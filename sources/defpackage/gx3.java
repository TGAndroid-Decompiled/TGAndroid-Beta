package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;
public final class gx3 extends p54 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final mx3 Y2;

    public gx3(mx3 mx3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, ayb aybVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, aybVar, false, z4);
        this.Y2 = mx3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mx3 mx3Var = this.Y2;
        int i = mx3Var.L;
        if (i == 2 || i == 3) {
            mx3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        mx3 mx3Var = this.Y2;
        if (mx3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && mx3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                dt8.u(animate().translationY(0.0f), kb.w, 250L);
                this.X2 = false;
            }
            this.W2 = mx3Var.y;
            this.V2 = i6;
        }
    }
}
