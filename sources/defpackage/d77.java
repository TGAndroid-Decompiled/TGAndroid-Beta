package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;
public final class d77 extends rl1 {
    public final TextPaint A2;
    public final f77 B2;
    public final im0 z2;

    public d77(f77 f77Var, Context context, h77 h77Var) {
        super(h77Var, context, false);
        this.B2 = f77Var;
        this.z2 = new im0(f77Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(Math.max(16, wja.S0) - 2));
        textPaint.setColor(-1);
    }

    @Override
    public final Paint P(String str) {
        float f;
        float f2;
        if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
            if ("paintChatActionBackground".equals(str)) {
                d18 d18Var = this.B2.h;
                d18Var.x0 = true;
                boolean z = d18Var.D0;
                im0 im0Var = this.z2;
                if (im0Var.r != z) {
                    im0Var.r = z;
                    if (im0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (im0Var.r) {
                            f = 0.97f;
                        } else {
                            f = 0.92f;
                        }
                        gl.m2(colorMatrix, f);
                        if (im0Var.r) {
                            f2 = 0.12f;
                        } else {
                            f2 = -0.06f;
                        }
                        gl.h(colorMatrix, f2);
                        im0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        im0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                Paint c = im0Var.c(1.0f);
                if (c != null) {
                    return c;
                }
            }
            return super.P(str);
        }
        return this.A2;
    }
}
