package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class kg4 extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public int d;
    public int e;
    public ore[] f;
    public RectF[] h;
    public float n;
    public v88 r;
    public int s;

    public kg4(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Path();
        this.d = -1;
        this.e = -1;
        this.s = -1;
    }

    public final void a(float f, int i, int i2, Canvas canvas) {
        ore[] oreVarArr = this.f;
        int length = oreVarArr.length;
        int i3 = 0;
        float f2 = f;
        while (i3 < length) {
            ore oreVar = oreVarArr[i3];
            int i4 = i2;
            oreVar.c(f2, i / 2.0f, 1.0f, i4, canvas);
            f2 += oreVar.j() + pm.M(24.0f);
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
        int M = pm.M(4.0f) + dd8.x(24.0f, this.f.length, pm.M(4.0f));
        int i = 0;
        while (true) {
            ore[] oreVarArr = this.f;
            if (i >= oreVarArr.length) {
                break;
            }
            M = (int) (oreVarArr[i].j() + M);
            i++;
        }
        float M2 = (height - pm.M(36.0f)) / 2.0f;
        float M3 = (pm.M(36.0f) + height) / 2.0f;
        float f3 = (width - M) / 2.0f;
        float M4 = pm.M(16.0f) + f3;
        RectF rectF = pm.P;
        rectF.set(f3, M2, M + f3, M3);
        canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), this.a);
        float M5 = f3 + pm.M(16.0f);
        int i2 = 0;
        while (i2 < this.f.length) {
            this.h[i2].set(M5 - pm.M(16.0f), M2, this.f[i2].j() + M5 + pm.M(16.0f), M3);
            M5 += this.f[i2].j() + pm.M(24.0f);
            i2++;
            f2 = f2;
        }
        pm.M(f2);
        int j = Utilities.j((int) Math.floor(this.n), this.f.length - 1, 0);
        int j2 = Utilities.j((int) Math.ceil(this.n), this.f.length - 1, 0);
        float M6 = this.h[j].left + pm.M(f);
        float M7 = this.h[j2].left + pm.M(f);
        float f4 = this.n;
        float V1 = pm.V1(M6, M7, (float) (f4 - Math.floor(f4)));
        float M8 = this.h[j].right - pm.M(f);
        float M9 = this.h[j2].right - pm.M(f);
        float f5 = this.n;
        float V12 = pm.V1(M8, M9, (float) (f5 - Math.floor(f5)));
        RectF rectF2 = pm.P;
        rectF2.set(V1, (height - pm.M(28.0f)) / 2.0f, V12, (pm.M(28.0f) + height) / 2.0f);
        this.c.rewind();
        this.c.addRoundRect(rectF2, pm.M(15.0f), pm.M(15.0f), Path.Direction.CW);
        canvas.drawRoundRect(rectF2, pm.M(15.0f), pm.M(15.0f), this.b);
        a(M4, height, this.d, canvas);
        canvas.save();
        canvas.clipPath(this.c);
        a(M4, height, this.e, canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tr1 tr1Var;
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
            v88 v88Var = this.r;
            if (v88Var != null && (tr1Var = v88Var.b.M) != null) {
                tr1Var.C(i);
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
        this.f = new ore[charSequenceArr.length];
        this.h = new RectF[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            this.f[i] = new ore(charSequenceArr[i], 14.0f, pm.o());
            this.h[i] = new RectF();
        }
        invalidate();
    }

    public void setTextColor(int i) {
        this.d = i;
        invalidate();
    }
}
