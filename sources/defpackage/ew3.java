package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;
public final class ew3 extends w34 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final jw3 a3;

    public ew3(jw3 jw3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, wue wueVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, wueVar, false, z4);
        this.a3 = jw3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jw3 jw3Var = this.a3;
        int i = jw3Var.O;
        if (i == 2 || i == 3) {
            jw3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        jw3 jw3Var = this.a3;
        if (jw3Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && jw3Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                qp8.u(animate().translationY(0.0f), kb.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = jw3Var.y;
            this.X2 = i6;
        }
    }
}
