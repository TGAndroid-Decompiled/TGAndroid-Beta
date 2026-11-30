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
public final class qo4 extends View implements qrb {
    public Matrix E;
    public hn F;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public mob f;
    public mob h;
    public mob n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return xd6.M0(2131750764, null);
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
        mob mobVar = this.n;
        mob mobVar2 = this.f;
        hn hnVar = this.F;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        mob mobVar3 = this.h;
        if (mobVar3 != null) {
            canvas.save();
            float f7 = mobVar3.c;
            CharSequence charSequence = hnVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = hnVar.c() + hl.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (mobVar3.h() / 2.0f));
            mobVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = hnVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = hl.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (mobVar3.c + f2 + hl.M(4.66f)), (int) (measuredHeight - hl.M(9.0f)), (int) (hnVar.c() + mobVar3.c + f2 + hl.M(f)), (int) (f4 + hl.M(9.0f)));
            RectF rectF = hl.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, hl.M(9.0f), hl.M(9.0f), paint);
            rect.offset(-hl.M(0.33f), -hl.M(0.66f));
            hnVar.setBounds(rect);
            hnVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = hl.M(30.0f);
        float f9 = (f2 - M) - mobVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (mobVar2.h() / f5)) + hl.M(1.0f));
        mobVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (mobVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (mobVar.h() / f5)) + hl.M(1.0f));
            mobVar.d(canvas);
            canvas.restore();
            f10 += M + mobVar.c;
        }
        float M2 = hl.M(12.0f) + (mobVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = hl.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - hl.M(4.0f), M2 - hl.M(4.0f), hl.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(hl.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + hl.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - hl.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - hl.M(88.0f)), 0.0f);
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
            int i = xrb.vi;
            textPaint2.setColor(xrb.p1(0.8f, xrb.w0(null, i, false)));
            int i2 = xrb.o6;
            textPaint.setColor(xrb.w0(null, i2, false));
            paint.setColor(xrb.w0(null, xrb.Ki, false));
            try {
                hn hnVar = this.F;
                if (hnVar != null) {
                    hnVar.u(xrb.w0(null, xrb.d6, false));
                }
                int p1 = xrb.p1(0.8f, xrb.w0(null, i, false));
                mob mobVar = this.f;
                if (mobVar != null) {
                    mobVar.m(p1);
                }
                mob mobVar2 = this.h;
                if (mobVar2 != null) {
                    mobVar2.m(xrb.w0(null, i2, false));
                }
                mob mobVar3 = this.n;
                if (mobVar3 != null) {
                    mobVar3.m(p1);
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
