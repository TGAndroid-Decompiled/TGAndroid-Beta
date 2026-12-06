package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;
public final class o87 extends km1 {
    public final q87 A2;
    public final an0 y2;
    public final TextPaint z2;

    public o87(q87 q87Var, Context context, s87 s87Var) {
        super(s87Var, context, false);
        this.A2 = q87Var;
        this.y2 = new an0(q87Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.z2 = textPaint;
        textPaint.setTypeface(ul.o());
        textPaint.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override
    public final Paint Q(String str) {
        float f;
        float f2;
        if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
            if ("paintChatActionBackground".equals(str)) {
                h38 h38Var = this.A2.h;
                h38Var.x0 = true;
                boolean z = h38Var.D0;
                an0 an0Var = this.y2;
                if (an0Var.r != z) {
                    an0Var.r = z;
                    if (an0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (an0Var.r) {
                            f = 0.97f;
                        } else {
                            f = 0.92f;
                        }
                        ul.n2(colorMatrix, f);
                        if (an0Var.r) {
                            f2 = 0.12f;
                        } else {
                            f2 = -0.06f;
                        }
                        ul.h(colorMatrix, f2);
                        an0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        an0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                Paint c = an0Var.c(1.0f);
                if (c != null) {
                    return c;
                }
            }
            return super.Q(str);
        }
        return this.z2;
    }
}
