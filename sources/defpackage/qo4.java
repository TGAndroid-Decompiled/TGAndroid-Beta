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
public final class qo4 extends View implements tqb {
    public Matrix E;
    public io F;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public qnb f;
    public qnb h;
    public qnb n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return nd6.M0(2131750740, null);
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
        qnb qnbVar = this.n;
        qnb qnbVar2 = this.f;
        io ioVar = this.F;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        qnb qnbVar3 = this.h;
        if (qnbVar3 != null) {
            canvas.save();
            float f7 = qnbVar3.c;
            CharSequence charSequence = ioVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = ioVar.c() + hm.L(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (qnbVar3.h() / 2.0f));
            qnbVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = ioVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = hm.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (qnbVar3.c + f2 + hm.L(4.66f)), (int) (measuredHeight - hm.L(9.0f)), (int) (ioVar.c() + qnbVar3.c + f2 + hm.L(f)), (int) (f4 + hm.L(9.0f)));
            RectF rectF = hm.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, hm.L(9.0f), hm.L(9.0f), paint);
            rect.offset(-hm.L(0.33f), -hm.L(0.66f));
            ioVar.setBounds(rect);
            ioVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float L = hm.L(30.0f);
        float f9 = (f2 - L) - qnbVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (qnbVar2.h() / f5)) + hm.L(1.0f));
        qnbVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (qnbVar != null) {
            canvas.save();
            canvas.translate(f10 + L, (f4 - (qnbVar.h() / f5)) + hm.L(1.0f));
            qnbVar.d(canvas);
            canvas.restore();
            f10 += L + qnbVar.c;
        }
        float L2 = hm.L(12.0f) + (qnbVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, L2, getMeasuredWidth(), 1.0f + L2, this.a);
        this.d.rewind();
        RectF rectF2 = hm.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - hm.L(4.0f), L2 - hm.L(4.0f), hm.L(4.0f) + f12, L2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(hm.L(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + hm.L(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - hm.L(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - hm.L(88.0f)), 0.0f);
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
            int i = brb.vi;
            textPaint2.setColor(brb.p1(0.8f, brb.w0(null, i, false)));
            int i2 = brb.o6;
            textPaint.setColor(brb.w0(null, i2, false));
            paint.setColor(brb.w0(null, brb.Ki, false));
            try {
                io ioVar = this.F;
                if (ioVar != null) {
                    ioVar.u(brb.w0(null, brb.d6, false));
                }
                int p1 = brb.p1(0.8f, brb.w0(null, i, false));
                qnb qnbVar = this.f;
                if (qnbVar != null) {
                    qnbVar.m(p1);
                }
                qnb qnbVar2 = this.h;
                if (qnbVar2 != null) {
                    qnbVar2.m(brb.w0(null, i2, false));
                }
                qnb qnbVar3 = this.n;
                if (qnbVar3 != null) {
                    qnbVar3.m(p1);
                }
            } catch (Exception e) {
                fd4.g(e, true);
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
