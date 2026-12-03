package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class ng4 extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public int d;
    public int e;
    public nqb[] f;
    public RectF[] h;
    public float n;
    public e88 r;
    public int s;

    public ng4(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Path();
        this.d = -1;
        this.e = -1;
        this.s = -1;
    }

    public final void a(float f, int i, int i2, Canvas canvas) {
        nqb[] nqbVarArr = this.f;
        int length = nqbVarArr.length;
        int i3 = 0;
        float f2 = f;
        while (i3 < length) {
            nqb nqbVar = nqbVarArr[i3];
            int i4 = i2;
            nqbVar.c(f2, i / 2.0f, 1.0f, i4, canvas);
            f2 += nqbVar.j() + pl.M(24.0f);
            i3++;
            i2 = i4;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.f == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f2 = 4.0f;
        int M = pl.M(4.0f) + ep9.x(24.0f, this.f.length, pl.M(4.0f));
        int i = 0;
        while (true) {
            nqb[] nqbVarArr = this.f;
            if (i >= nqbVarArr.length) {
                break;
            }
            M = (int) (nqbVarArr[i].j() + M);
            i++;
        }
        float M2 = (height - pl.M(36.0f)) / 2.0f;
        float M3 = (pl.M(36.0f) + height) / 2.0f;
        float f3 = (width - M) / 2.0f;
        float M4 = pl.M(16.0f) + f3;
        RectF rectF = pl.P;
        rectF.set(f3, M2, M + f3, M3);
        canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), this.a);
        float M5 = f3 + pl.M(16.0f);
        int i2 = 0;
        while (i2 < this.f.length) {
            this.h[i2].set(M5 - pl.M(16.0f), M2, this.f[i2].j() + M5 + pl.M(16.0f), M3);
            M5 += this.f[i2].j() + pl.M(24.0f);
            i2++;
            f2 = f2;
        }
        pl.M(f2);
        int j = Utilities.j((int) Math.floor(this.n), this.f.length - 1, 0);
        int j2 = Utilities.j((int) Math.ceil(this.n), this.f.length - 1, 0);
        float M6 = this.h[j].left + pl.M(f);
        float M7 = this.h[j2].left + pl.M(f);
        float f4 = this.n;
        float T1 = pl.T1(M6, M7, (float) (f4 - Math.floor(f4)));
        float M8 = this.h[j].right - pl.M(f);
        float M9 = this.h[j2].right - pl.M(f);
        float f5 = this.n;
        float T12 = pl.T1(M8, M9, (float) (f5 - Math.floor(f5)));
        RectF rectF2 = pl.P;
        rectF2.set(T1, (height - pl.M(28.0f)) / 2.0f, T12, (pl.M(28.0f) + height) / 2.0f);
        this.c.rewind();
        this.c.addRoundRect(rectF2, pl.M(15.0f), pl.M(15.0f), Path.Direction.CW);
        canvas.drawRoundRect(rectF2, pl.M(15.0f), pl.M(15.0f), this.b);
        a(M4, height, this.d, canvas);
        canvas.save();
        canvas.clipPath(this.c);
        a(M4, height, this.e, canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        js1 js1Var;
        int i = 0;
        if (this.f == null || this.h == null) {
            return false;
        }
        while (true) {
            RectF[] rectFArr = this.h;
            if (i < rectFArr.length) {
                if (rectFArr[i].contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0 && i != this.s) {
            this.s = i;
            e88 e88Var = this.r;
            if (e88Var != null && (js1Var = e88Var.b.J) != null) {
                js1Var.D(i);
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.s = -1;
        }
        if (motionEvent.getAction() == 0 && i >= 0) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setBackgroundColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public void setSelected(float f) {
        if (Math.abs(f - this.n) > 0.001f) {
            invalidate();
        }
        this.n = f;
    }

    public void setSelectedColor(int i) {
        this.b.setColor(i);
        invalidate();
    }

    public void setSelectedTextColor(int i) {
        this.e = i;
        invalidate();
    }

    public void setTabs(CharSequence... charSequenceArr) {
        this.f = new nqb[charSequenceArr.length];
        this.h = new RectF[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            this.f[i] = new nqb(charSequenceArr[i], 14.0f, pl.o());
            this.h[i] = new RectF();
        }
        invalidate();
    }

    public void setTextColor(int i) {
        this.d = i;
        invalidate();
    }
}
