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
public final class hq4 extends View implements ptb {
    public Matrix E;
    public un F;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public nqb f;
    public nqb h;
    public nqb n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return qf6.M0(2131750764, null);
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
        nqb nqbVar = this.n;
        nqb nqbVar2 = this.f;
        un unVar = this.F;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        nqb nqbVar3 = this.h;
        if (nqbVar3 != null) {
            canvas.save();
            float f7 = nqbVar3.c;
            CharSequence charSequence = unVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = unVar.c() + pl.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (nqbVar3.h() / 2.0f));
            nqbVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = unVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = pl.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (nqbVar3.c + f2 + pl.M(4.66f)), (int) (measuredHeight - pl.M(9.0f)), (int) (unVar.c() + nqbVar3.c + f2 + pl.M(f)), (int) (f4 + pl.M(9.0f)));
            RectF rectF = pl.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, pl.M(9.0f), pl.M(9.0f), paint);
            rect.offset(-pl.M(0.33f), -pl.M(0.66f));
            unVar.setBounds(rect);
            unVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = pl.M(30.0f);
        float f9 = (f2 - M) - nqbVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (nqbVar2.h() / f5)) + pl.M(1.0f));
        nqbVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (nqbVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (nqbVar.h() / f5)) + pl.M(1.0f));
            nqbVar.d(canvas);
            canvas.restore();
            f10 += M + nqbVar.c;
        }
        float M2 = pl.M(12.0f) + (nqbVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = pl.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - pl.M(4.0f), M2 - pl.M(4.0f), pl.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(pl.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + pl.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - pl.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - pl.M(88.0f)), 0.0f);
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
                un unVar = this.F;
                if (unVar != null) {
                    unVar.u(wtb.w0(null, wtb.d6, false));
                }
                int p1 = wtb.p1(0.8f, wtb.w0(null, i, false));
                nqb nqbVar = this.f;
                if (nqbVar != null) {
                    nqbVar.m(p1);
                }
                nqb nqbVar2 = this.h;
                if (nqbVar2 != null) {
                    nqbVar2.m(wtb.w0(null, i2, false));
                }
                nqb nqbVar3 = this.n;
                if (nqbVar3 != null) {
                    nqbVar3.m(p1);
                }
            } catch (Exception e) {
                ve4.g(e, true);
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
