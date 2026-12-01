package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
public final class np4 extends View implements vsb {
    public Matrix E;
    public gn F;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public spb f;
    public spb h;
    public spb n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return ve6.M0(2131750764, null);
        }
        return charSequence;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Paint paint = this.c;
        Matrix matrix = this.E;
        Matrix matrix2 = this.y;
        spb spbVar = this.n;
        spb spbVar2 = this.f;
        gn gnVar = this.F;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        spb spbVar3 = this.h;
        if (spbVar3 != null) {
            canvas.save();
            float f7 = spbVar3.c;
            CharSequence charSequence = gnVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = gnVar.c() + gl.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (spbVar3.h() / 2.0f));
            spbVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = gnVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = gl.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (spbVar3.c + f2 + gl.M(4.66f)), (int) (measuredHeight - gl.M(9.0f)), (int) (gnVar.c() + spbVar3.c + f2 + gl.M(f)), (int) (f4 + gl.M(9.0f)));
            RectF rectF = gl.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, gl.M(9.0f), gl.M(9.0f), paint);
            rect.offset(-gl.M(0.33f), -gl.M(0.66f));
            gnVar.setBounds(rect);
            gnVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = gl.M(30.0f);
        float f9 = (f2 - M) - spbVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (spbVar2.h() / f5)) + gl.M(1.0f));
        spbVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (spbVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (spbVar.h() / f5)) + gl.M(1.0f));
            spbVar.d(canvas);
            canvas.restore();
            f10 += M + spbVar.c;
        }
        float M2 = gl.M(12.0f) + (spbVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = gl.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - gl.M(4.0f), M2 - gl.M(4.0f), gl.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(gl.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + gl.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - gl.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - gl.M(88.0f)), 0.0f);
        this.s.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, measuredWidth, getMeasuredHeight(), this.w);
        canvas.drawRect(measuredWidth, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.x);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void updateColors() {
        Paint paint = this.c;
        TextPaint textPaint = this.b;
        TextPaint textPaint2 = this.a;
        if (textPaint2 != null && textPaint != null && paint != null) {
            int i = ctb.vi;
            textPaint2.setColor(ctb.p1(0.8f, ctb.w0(null, i, false)));
            int i2 = ctb.o6;
            textPaint.setColor(ctb.w0(null, i2, false));
            paint.setColor(ctb.w0(null, ctb.Ki, false));
            try {
                gn gnVar = this.F;
                if (gnVar != null) {
                    gnVar.u(ctb.w0(null, ctb.d6, false));
                }
                int p1 = ctb.p1(0.8f, ctb.w0(null, i, false));
                spb spbVar = this.f;
                if (spbVar != null) {
                    spbVar.m(p1);
                }
                spb spbVar2 = this.h;
                if (spbVar2 != null) {
                    spbVar2.m(ctb.w0(null, i2, false));
                }
                spb spbVar3 = this.n;
                if (spbVar3 != null) {
                    spbVar3.m(p1);
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.F && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
