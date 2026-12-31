package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class g25 extends whf {
    public final ky2 f0;
    public upc g0;

    public g25(Context context) {
        super(context, 0, 0, false);
        this.f0 = new ky2(context);
    }

    public upc getPrepaidGiveaway() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    public void setImage(upc upcVar) {
        this.g0 = upcVar;
        boolean z = upcVar instanceof wpc;
        ky2 ky2Var = this.f0;
        nd0 nd0Var = this.I;
        if (z) {
            nd0Var.f(26);
            String valueOf = String.valueOf(((wpc) upcVar).stars / 500);
            ky2Var.c = valueOf;
            ky2Var.e = ky2Var.b.measureText(valueOf);
            ky2Var.invalidateSelf();
        } else if (upcVar instanceof vpc) {
            nd0Var.f(16);
            int i = ((vpc) upcVar).months;
            if (i == 12) {
                nd0Var.h(-31392, -2796986);
            } else if (i == 6) {
                nd0Var.h(-10703110, -12481584);
            } else {
                nd0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(fp0.h() * upcVar.quantity);
            ky2Var.c = valueOf2;
            ky2Var.e = ky2Var.b.measureText(valueOf2);
            ky2Var.invalidateSelf();
        }
        this.b.i(ky2Var);
    }
}
