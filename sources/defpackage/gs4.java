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
public final class gs4 extends View implements tie {
    public Matrix H;
    public uo I;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public qfe f;
    public qfe h;
    public qfe n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return ki6.M0(2131750730, null);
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
        qfe qfeVar = this.n;
        qfe qfeVar2 = this.f;
        uo uoVar = this.I;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        qfe qfeVar3 = this.h;
        if (qfeVar3 != null) {
            canvas.save();
            float f7 = qfeVar3.c;
            CharSequence charSequence = uoVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = uoVar.c() + nm.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (qfeVar3.h() / 2.0f));
            qfeVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = uoVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = nm.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (qfeVar3.c + f2 + nm.M(4.66f)), (int) (measuredHeight - nm.M(9.0f)), (int) (uoVar.c() + qfeVar3.c + f2 + nm.M(f)), (int) (f4 + nm.M(9.0f)));
            RectF rectF = nm.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, nm.M(9.0f), nm.M(9.0f), paint);
            rect.offset(-nm.M(0.33f), -nm.M(0.66f));
            uoVar.setBounds(rect);
            uoVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = nm.M(30.0f);
        float f9 = (f2 - M) - qfeVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (qfeVar2.h() / f5)) + nm.M(1.0f));
        qfeVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (qfeVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (qfeVar.h() / f5)) + nm.M(1.0f));
            qfeVar.d(canvas);
            canvas.restore();
            f10 += M + qfeVar.c;
        }
        float M2 = nm.M(12.0f) + (qfeVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = nm.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - nm.M(4.0f), M2 - nm.M(4.0f), nm.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(nm.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + nm.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - nm.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - nm.M(88.0f)), 0.0f);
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
            int i = aje.ni;
            textPaint2.setColor(aje.q1(0.8f, aje.v0(null, i, false)));
            int i2 = aje.i6;
            textPaint.setColor(aje.v0(null, i2, false));
            paint.setColor(aje.v0(null, aje.Ci, false));
            try {
                uo uoVar = this.I;
                if (uoVar != null) {
                    uoVar.u(aje.v0(null, aje.X5, false));
                }
                int q1 = aje.q1(0.8f, aje.v0(null, i, false));
                qfe qfeVar = this.f;
                if (qfeVar != null) {
                    qfeVar.m(q1);
                }
                qfe qfeVar2 = this.h;
                if (qfeVar2 != null) {
                    qfeVar2.m(aje.v0(null, i2, false));
                }
                qfe qfeVar3 = this.n;
                if (qfeVar3 != null) {
                    qfeVar3.m(q1);
                }
            } catch (Exception e) {
                tg4.g(e, true);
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
