package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;
public final class g97 extends mm1 {
    public final i97 A2;
    public final gn0 y2;
    public final TextPaint z2;

    public g97(i97 i97Var, Context context, k97 k97Var) {
        super(k97Var, context, false);
        this.A2 = i97Var;
        this.y2 = new gn0(i97Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.z2 = textPaint;
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override
    public final Paint N(String str) {
        float f;
        float f2;
        if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
            if ("paintChatActionBackground".equals(str)) {
                c48 c48Var = this.A2.h;
                c48Var.x0 = true;
                boolean z = c48Var.D0;
                gn0 gn0Var = this.y2;
                if (gn0Var.r != z) {
                    gn0Var.r = z;
                    if (gn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (gn0Var.r) {
                            f = 0.97f;
                        } else {
                            f = 0.92f;
                        }
                        am.o2(colorMatrix, f);
                        if (gn0Var.r) {
                            f2 = 0.12f;
                        } else {
                            f2 = -0.06f;
                        }
                        am.h(colorMatrix, f2);
                        gn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        gn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                Paint c = gn0Var.c(1.0f);
                if (c != null) {
                    return c;
                }
            }
            return super.N(str);
        }
        return this.z2;
    }
}
