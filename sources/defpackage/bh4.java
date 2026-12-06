package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class bh4 extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public int d;
    public int e;
    public hsb[] f;
    public RectF[] h;
    public float n;
    public t98 r;
    public int s;

    public bh4(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Path();
        this.d = -1;
        this.e = -1;
        this.s = -1;
    }

    public final void a(float f, int i, int i2, Canvas canvas) {
        hsb[] hsbVarArr = this.f;
        int length = hsbVarArr.length;
        int i3 = 0;
        float f2 = f;
        while (i3 < length) {
            hsb hsbVar = hsbVarArr[i3];
            int i4 = i2;
            hsbVar.c(f2, i / 2.0f, 1.0f, i4, canvas);
            f2 += hsbVar.j() + ul.M(24.0f);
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
        int M = ul.M(4.0f) + to9.y(24.0f, this.f.length, ul.M(4.0f));
        int i = 0;
        while (true) {
            hsb[] hsbVarArr = this.f;
            if (i >= hsbVarArr.length) {
                break;
            }
            M = (int) (hsbVarArr[i].j() + M);
            i++;
        }
        float M2 = (height - ul.M(36.0f)) / 2.0f;
        float M3 = (ul.M(36.0f) + height) / 2.0f;
        float f3 = (width - M) / 2.0f;
        float M4 = ul.M(16.0f) + f3;
        RectF rectF = ul.P;
        rectF.set(f3, M2, M + f3, M3);
        canvas.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), this.a);
        float M5 = f3 + ul.M(16.0f);
        int i2 = 0;
        while (i2 < this.f.length) {
            this.h[i2].set(M5 - ul.M(16.0f), M2, this.f[i2].j() + M5 + ul.M(16.0f), M3);
            M5 += this.f[i2].j() + ul.M(24.0f);
            i2++;
            f2 = f2;
        }
        ul.M(f2);
        int j = Utilities.j((int) Math.floor(this.n), this.f.length - 1, 0);
        int j2 = Utilities.j((int) Math.ceil(this.n), this.f.length - 1, 0);
        float M6 = this.h[j].left + ul.M(f);
        float M7 = this.h[j2].left + ul.M(f);
        float f4 = this.n;
        float T1 = ul.T1(M6, M7, (float) (f4 - Math.floor(f4)));
        float M8 = this.h[j].right - ul.M(f);
        float M9 = this.h[j2].right - ul.M(f);
        float f5 = this.n;
        float T12 = ul.T1(M8, M9, (float) (f5 - Math.floor(f5)));
        RectF rectF2 = ul.P;
        rectF2.set(T1, (height - ul.M(28.0f)) / 2.0f, T12, (ul.M(28.0f) + height) / 2.0f);
        this.c.rewind();
        this.c.addRoundRect(rectF2, ul.M(15.0f), ul.M(15.0f), Path.Direction.CW);
        canvas.drawRoundRect(rectF2, ul.M(15.0f), ul.M(15.0f), this.b);
        a(M4, height, this.d, canvas);
        canvas.save();
        canvas.clipPath(this.c);
        a(M4, height, this.e, canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        os1 os1Var;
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
            t98 t98Var = this.r;
            if (t98Var != null && (os1Var = t98Var.b.J) != null) {
                os1Var.E(i);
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
        this.f = new hsb[charSequenceArr.length];
        this.h = new RectF[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            this.f[i] = new hsb(charSequenceArr[i], 14.0f, ul.o());
            this.h[i] = new RectF();
        }
        invalidate();
    }

    public void setTextColor(int i) {
        this.d = i;
        invalidate();
    }
}
