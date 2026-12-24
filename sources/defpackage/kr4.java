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
public final class kr4 extends View implements h0c {
    public Matrix E;
    public io F;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public dxb f;
    public dxb h;
    public dxb n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        if ("ALL_CHATS".equals(charSequence.toString())) {
            return wi6.M0(2131750763, null);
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
        dxb dxbVar = this.n;
        dxb dxbVar2 = this.f;
        io ioVar = this.F;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        dxb dxbVar3 = this.h;
        if (dxbVar3 != null) {
            canvas.save();
            float f7 = dxbVar3.c;
            CharSequence charSequence = ioVar.i;
            if (charSequence != null && charSequence.length() != 0) {
                f6 = ioVar.c() + bm.M(15.32f);
            } else {
                f6 = 0.0f;
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (dxbVar3.h() / 2.0f));
            dxbVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = ioVar.i;
        if (charSequence2 != null && charSequence2.length() != 0) {
            Rect rect = bm.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (dxbVar3.c + f2 + bm.M(4.66f)), (int) (measuredHeight - bm.M(9.0f)), (int) (ioVar.c() + dxbVar3.c + f2 + bm.M(f)), (int) (f4 + bm.M(9.0f)));
            RectF rectF = bm.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint);
            rect.offset(-bm.M(0.33f), -bm.M(0.66f));
            ioVar.setBounds(rect);
            ioVar.draw(canvas);
        } else {
            f4 = measuredHeight;
            f5 = 2.0f;
        }
        float M = bm.M(30.0f);
        float f9 = (f2 - M) - dxbVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (dxbVar2.h() / f5)) + bm.M(1.0f));
        dxbVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (dxbVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (dxbVar.h() / f5)) + bm.M(1.0f));
            dxbVar.d(canvas);
            canvas.restore();
            f10 += M + dxbVar.c;
        }
        float M2 = bm.M(12.0f) + (dxbVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = bm.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - bm.M(4.0f), M2 - bm.M(4.0f), bm.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(bm.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + bm.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - bm.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - bm.M(88.0f)), 0.0f);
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
            int i = p0c.ni;
            textPaint2.setColor(p0c.p1(0.8f, p0c.v0(null, i, false)));
            int i2 = p0c.i6;
            textPaint.setColor(p0c.v0(null, i2, false));
            paint.setColor(p0c.v0(null, p0c.Ci, false));
            try {
                io ioVar = this.F;
                if (ioVar != null) {
                    ioVar.u(p0c.v0(null, p0c.X5, false));
                }
                int p1 = p0c.p1(0.8f, p0c.v0(null, i, false));
                dxb dxbVar = this.f;
                if (dxbVar != null) {
                    dxbVar.m(p1);
                }
                dxb dxbVar2 = this.h;
                if (dxbVar2 != null) {
                    dxbVar2.m(p0c.v0(null, i2, false));
                }
                dxb dxbVar3 = this.n;
                if (dxbVar3 != null) {
                    dxbVar3.m(p1);
                }
            } catch (Exception e) {
                zf4.g(e, true);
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
