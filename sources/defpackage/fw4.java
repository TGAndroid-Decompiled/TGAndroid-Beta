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
public final class fw4 extends View implements hrd {
    public Matrix H;
    public hp I;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public eod f;
    public eod h;
    public eod n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return qo6.M0(2131750730, null);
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
        Matrix matrix = this.H;
        Matrix matrix2 = this.y;
        eod eodVar = this.n;
        eod eodVar2 = this.f;
        hp hpVar = this.I;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        eod eodVar3 = this.h;
        if (eodVar3 != null) {
            canvas.save();
            float f7 = eodVar3.c;
            CharSequence charSequence = hpVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = hpVar.c() + an.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (eodVar3.h() / 2.0f));
            eodVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = hpVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = an.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (eodVar3.c + f2 + an.M(4.66f)), (int) (measuredHeight - an.M(9.0f)), (int) (hpVar.c() + eodVar3.c + f2 + an.M(f)), (int) (f4 + an.M(9.0f)));
            RectF rectF = an.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, an.M(9.0f), an.M(9.0f), paint);
            rect.offset(-an.M(0.33f), -an.M(0.66f));
            hpVar.setBounds(rect);
            hpVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = an.M(30.0f);
        float f9 = (f2 - M) - eodVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (eodVar2.h() / f5)) + an.M(1.0f));
        eodVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (eodVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (eodVar.h() / f5)) + an.M(1.0f));
            eodVar.d(canvas);
            canvas.restore();
            f10 += M + eodVar.c;
        }
        float M2 = an.M(12.0f) + (eodVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = an.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - an.M(4.0f), M2 - an.M(4.0f), an.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(an.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + an.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - an.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - an.M(88.0f)), 0.0f);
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
            int i = ord.ni;
            textPaint2.setColor(ord.q1(0.8f, ord.v0(null, i, false)));
            int i2 = ord.i6;
            textPaint.setColor(ord.v0(null, i2, false));
            paint.setColor(ord.v0(null, ord.Ci, false));
            try {
                hp hpVar = this.I;
                if (hpVar != null) {
                    hpVar.u(ord.v0(null, ord.X5, false));
                }
                int q1 = ord.q1(0.8f, ord.v0(null, i, false));
                eod eodVar = this.f;
                if (eodVar != null) {
                    eodVar.m(q1);
                }
                eod eodVar2 = this.h;
                if (eodVar2 != null) {
                    eodVar2.m(ord.v0(null, i2, false));
                }
                eod eodVar3 = this.n;
                if (eodVar3 != null) {
                    eodVar3.m(q1);
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.I && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
