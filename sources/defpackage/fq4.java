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
public final class fq4 extends View implements otb {
    public Matrix E;
    public tn F;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public mqb f;
    public mqb h;
    public mqb n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return of6.M0(2131750764, null);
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
        mqb mqbVar = this.n;
        mqb mqbVar2 = this.f;
        tn tnVar = this.F;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        mqb mqbVar3 = this.h;
        if (mqbVar3 != null) {
            canvas.save();
            float f7 = mqbVar3.c;
            CharSequence charSequence = tnVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = tnVar.c() + ol.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (mqbVar3.h() / 2.0f));
            mqbVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = tnVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = ol.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (mqbVar3.c + f2 + ol.M(4.66f)), (int) (measuredHeight - ol.M(9.0f)), (int) (tnVar.c() + mqbVar3.c + f2 + ol.M(f)), (int) (f4 + ol.M(9.0f)));
            RectF rectF = ol.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, ol.M(9.0f), ol.M(9.0f), paint);
            rect.offset(-ol.M(0.33f), -ol.M(0.66f));
            tnVar.setBounds(rect);
            tnVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = ol.M(30.0f);
        float f9 = (f2 - M) - mqbVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (mqbVar2.h() / f5)) + ol.M(1.0f));
        mqbVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (mqbVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (mqbVar.h() / f5)) + ol.M(1.0f));
            mqbVar.d(canvas);
            canvas.restore();
            f10 += M + mqbVar.c;
        }
        float M2 = ol.M(12.0f) + (mqbVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = ol.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - ol.M(4.0f), M2 - ol.M(4.0f), ol.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(ol.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + ol.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - ol.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - ol.M(88.0f)), 0.0f);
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
            int i = wtb.vi;
            textPaint2.setColor(wtb.p1(0.8f, wtb.w0(null, i, false)));
            int i2 = wtb.o6;
            textPaint.setColor(wtb.w0(null, i2, false));
            paint.setColor(wtb.w0(null, wtb.Ki, false));
            try {
                tn tnVar = this.F;
                if (tnVar != null) {
                    tnVar.u(wtb.w0(null, wtb.d6, false));
                }
                int p1 = wtb.p1(0.8f, wtb.w0(null, i, false));
                mqb mqbVar = this.f;
                if (mqbVar != null) {
                    mqbVar.m(p1);
                }
                mqb mqbVar2 = this.h;
                if (mqbVar2 != null) {
                    mqbVar2.m(wtb.w0(null, i2, false));
                }
                mqb mqbVar3 = this.n;
                if (mqbVar3 != null) {
                    mqbVar3.m(p1);
                }
            } catch (Exception e) {
                ue4.g(e, true);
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
