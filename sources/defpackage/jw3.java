package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;
public final class jw3 extends s44 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final pw3 Y2;

    public jw3(pw3 pw3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, hvb hvbVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, hvbVar, false, z4);
        this.Y2 = pw3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pw3 pw3Var = this.Y2;
        int i = pw3Var.L;
        if (i == 2 || i == 3) {
            pw3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        pw3 pw3Var = this.Y2;
        if (pw3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && pw3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                xq8.t(animate().translationY(0.0f), hb.w, 250L);
                this.X2 = false;
            }
            this.W2 = pw3Var.y;
            this.V2 = i6;
        }
    }
}
