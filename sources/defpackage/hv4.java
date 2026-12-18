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
public final class hv4 extends View implements c6c {
    public Matrix H;
    public jo I;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public y2c f;
    public y2c h;
    public y2c n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return on6.M0(2131750766, null);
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
        y2c y2cVar = this.n;
        y2c y2cVar2 = this.f;
        jo joVar = this.I;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        y2c y2cVar3 = this.h;
        if (y2cVar3 != null) {
            canvas.save();
            float f7 = y2cVar3.c;
            CharSequence charSequence = joVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = joVar.c() + cm.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (y2cVar3.h() / 2.0f));
            y2cVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = joVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = cm.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (y2cVar3.c + f2 + cm.M(4.66f)), (int) (measuredHeight - cm.M(9.0f)), (int) (joVar.c() + y2cVar3.c + f2 + cm.M(f)), (int) (f4 + cm.M(9.0f)));
            RectF rectF = cm.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, cm.M(9.0f), cm.M(9.0f), paint);
            rect.offset(-cm.M(0.33f), -cm.M(0.66f));
            joVar.setBounds(rect);
            joVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = cm.M(30.0f);
        float f9 = (f2 - M) - y2cVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (y2cVar2.h() / f5)) + cm.M(1.0f));
        y2cVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (y2cVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (y2cVar.h() / f5)) + cm.M(1.0f));
            y2cVar.d(canvas);
            canvas.restore();
            f10 += M + y2cVar.c;
        }
        float M2 = cm.M(12.0f) + (y2cVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = cm.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - cm.M(4.0f), M2 - cm.M(4.0f), cm.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(cm.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + cm.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - cm.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - cm.M(88.0f)), 0.0f);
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
            int i = j6c.ni;
            textPaint2.setColor(j6c.p1(0.8f, j6c.v0(null, i, false)));
            int i2 = j6c.i6;
            textPaint.setColor(j6c.v0(null, i2, false));
            paint.setColor(j6c.v0(null, j6c.Ci, false));
            try {
                jo joVar = this.I;
                if (joVar != null) {
                    joVar.u(j6c.v0(null, j6c.X5, false));
                }
                int p1 = j6c.p1(0.8f, j6c.v0(null, i, false));
                y2c y2cVar = this.f;
                if (y2cVar != null) {
                    y2cVar.m(p1);
                }
                y2c y2cVar2 = this.h;
                if (y2cVar2 != null) {
                    y2cVar2.m(j6c.v0(null, i2, false));
                }
                y2c y2cVar3 = this.n;
                if (y2cVar3 != null) {
                    y2cVar3.m(p1);
                }
            } catch (Exception e) {
                pj4.g(e, true);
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
