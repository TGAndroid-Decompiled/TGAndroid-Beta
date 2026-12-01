package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;
public final class nv3 extends w34 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final tv3 Y2;

    public nv3(tv3 tv3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, atb atbVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, atbVar, false, z4);
        this.Y2 = tv3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        tv3 tv3Var = this.Y2;
        int i = tv3Var.L;
        if (i == 2 || i == 3) {
            tv3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        tv3 tv3Var = this.Y2;
        if (tv3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && tv3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                zo8.t(animate().translationY(0.0f), gb.w, 250L);
                this.X2 = false;
            }
            this.W2 = tv3Var.y;
            this.V2 = i6;
        }
    }
}
