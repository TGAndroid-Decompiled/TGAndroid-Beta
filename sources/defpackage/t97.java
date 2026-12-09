package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;
public final class t97 extends pm1 {
    public final v97 A2;
    public final fn0 y2;
    public final TextPaint z2;

    public t97(v97 v97Var, Context context, x97 x97Var) {
        super(x97Var, context, false);
        this.A2 = v97Var;
        this.y2 = new fn0(v97Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.z2 = textPaint;
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override
    public final Paint N(String str) {
        float f;
        float f2;
        if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
            if ("paintChatActionBackground".equals(str)) {
                o48 o48Var = this.A2.h;
                o48Var.x0 = true;
                boolean z = o48Var.D0;
                fn0 fn0Var = this.y2;
                if (fn0Var.r != z) {
                    fn0Var.r = z;
                    if (fn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (fn0Var.r) {
                            f = 0.97f;
                        } else {
                            f = 0.92f;
                        }
                        bm.o2(colorMatrix, f);
                        if (fn0Var.r) {
                            f2 = 0.12f;
                        } else {
                            f2 = -0.06f;
                        }
                        bm.h(colorMatrix, f2);
                        fn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        fn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                Paint c = fn0Var.c(1.0f);
                if (c != null) {
                    return c;
                }
            }
            return super.N(str);
        }
        return this.z2;
    }
}
