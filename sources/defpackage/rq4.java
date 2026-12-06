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
public final class rq4 extends View implements kvb {
    public Matrix E;
    public zn F;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public hsb f;
    public hsb h;
    public hsb n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return fg6.M0(2131750765, null);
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
        hsb hsbVar = this.n;
        hsb hsbVar2 = this.f;
        zn znVar = this.F;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        hsb hsbVar3 = this.h;
        if (hsbVar3 != null) {
            canvas.save();
            float f7 = hsbVar3.c;
            CharSequence charSequence = znVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = znVar.c() + ul.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (hsbVar3.h() / 2.0f));
            hsbVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = znVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = ul.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (hsbVar3.c + f2 + ul.M(4.66f)), (int) (measuredHeight - ul.M(9.0f)), (int) (znVar.c() + hsbVar3.c + f2 + ul.M(f)), (int) (f4 + ul.M(9.0f)));
            RectF rectF = ul.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, ul.M(9.0f), ul.M(9.0f), paint);
            rect.offset(-ul.M(0.33f), -ul.M(0.66f));
            znVar.setBounds(rect);
            znVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = ul.M(30.0f);
        float f9 = (f2 - M) - hsbVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (hsbVar2.h() / f5)) + ul.M(1.0f));
        hsbVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (hsbVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (hsbVar.h() / f5)) + ul.M(1.0f));
            hsbVar.d(canvas);
            canvas.restore();
            f10 += M + hsbVar.c;
        }
        float M2 = ul.M(12.0f) + (hsbVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = ul.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - ul.M(4.0f), M2 - ul.M(4.0f), ul.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(ul.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + ul.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - ul.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - ul.M(88.0f)), 0.0f);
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
            int i = svb.ti;
            textPaint2.setColor(svb.r1(0.8f, svb.x0(null, i, false)));
            int i2 = svb.o6;
            textPaint.setColor(svb.x0(null, i2, false));
            paint.setColor(svb.x0(null, svb.Ii, false));
            try {
                zn znVar = this.F;
                if (znVar != null) {
                    znVar.u(svb.x0(null, svb.d6, false));
                }
                int r1 = svb.r1(0.8f, svb.x0(null, i, false));
                hsb hsbVar = this.f;
                if (hsbVar != null) {
                    hsbVar.m(r1);
                }
                hsb hsbVar2 = this.h;
                if (hsbVar2 != null) {
                    hsbVar2.m(svb.x0(null, i2, false));
                }
                hsb hsbVar3 = this.n;
                if (hsbVar3 != null) {
                    hsbVar3.m(r1);
                }
            } catch (Exception e) {
                if4.g(e, true);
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
