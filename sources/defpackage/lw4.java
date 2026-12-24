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
public final class lw4 extends View implements e8c {
    public Matrix H;
    public jp I;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public z4c f;
    public z4c h;
    public z4c n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return xo6.M0(2131750730, null);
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
        z4c z4cVar = this.n;
        z4c z4cVar2 = this.f;
        jp jpVar = this.I;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        z4c z4cVar3 = this.h;
        if (z4cVar3 != null) {
            canvas.save();
            float f7 = z4cVar3.c;
            CharSequence charSequence = jpVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = jpVar.c() + cn.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (z4cVar3.h() / 2.0f));
            z4cVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = jpVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = cn.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (z4cVar3.c + f2 + cn.M(4.66f)), (int) (measuredHeight - cn.M(9.0f)), (int) (jpVar.c() + z4cVar3.c + f2 + cn.M(f)), (int) (f4 + cn.M(9.0f)));
            RectF rectF = cn.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, cn.M(9.0f), cn.M(9.0f), paint);
            rect.offset(-cn.M(0.33f), -cn.M(0.66f));
            jpVar.setBounds(rect);
            jpVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = cn.M(30.0f);
        float f9 = (f2 - M) - z4cVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (z4cVar2.h() / f5)) + cn.M(1.0f));
        z4cVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (z4cVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (z4cVar.h() / f5)) + cn.M(1.0f));
            z4cVar.d(canvas);
            canvas.restore();
            f10 += M + z4cVar.c;
        }
        float M2 = cn.M(12.0f) + (z4cVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = cn.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - cn.M(4.0f), M2 - cn.M(4.0f), cn.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(cn.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + cn.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - cn.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - cn.M(88.0f)), 0.0f);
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
            int i = l8c.ni;
            textPaint2.setColor(l8c.q1(0.8f, l8c.v0(null, i, false)));
            int i2 = l8c.i6;
            textPaint.setColor(l8c.v0(null, i2, false));
            paint.setColor(l8c.v0(null, l8c.Ci, false));
            try {
                jp jpVar = this.I;
                if (jpVar != null) {
                    jpVar.u(l8c.v0(null, l8c.X5, false));
                }
                int q1 = l8c.q1(0.8f, l8c.v0(null, i, false));
                z4c z4cVar = this.f;
                if (z4cVar != null) {
                    z4cVar.m(q1);
                }
                z4c z4cVar2 = this.h;
                if (z4cVar2 != null) {
                    z4cVar2.m(l8c.v0(null, i2, false));
                }
                z4c z4cVar3 = this.n;
                if (z4cVar3 != null) {
                    z4cVar3.m(q1);
                }
            } catch (Exception e) {
                tk4.g(e, true);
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
