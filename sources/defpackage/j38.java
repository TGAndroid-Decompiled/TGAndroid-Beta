package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
public final class j38 extends View {
    public final un H;
    public cf9 I;
    public float J;
    public float K;
    public kjb L;
    public Runnable M;
    public boolean N;
    public i38 O;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final lh3 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final un x;
    public final un y;

    public j38(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new un(this);
        this.y = new un(this);
        this.H = new un(this);
        this.L = new kjb(1.0f, 0.016773745f, -1);
        this.N = true;
        this.d = new lh3(context, new h38(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(pm.M(4.0f), 0.0f, pm.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = pm.P;
            rectF.set((f - f3) - pm.M(6.0f), (f2 - f3) - pm.M(6.0f), f + f3 + pm.M(6.0f), f2 + f3 + pm.M(6.0f));
            canvas.saveLayerAlpha(rectF, (int) (this.r * 255.0f), 31);
        }
        canvas.drawCircle(f, f2, f3, this.b);
        if (z) {
            canvas.restore();
        }
    }

    public final void b(float f, float f2) {
        this.J = f;
        this.K = f2;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.s);
        this.s = System.currentTimeMillis();
        i38 i38Var = this.O;
        if (i38Var != null) {
            f = i38Var.get();
        } else {
            f = this.L.c;
        }
        float f2 = this.x.f(false, f);
        float f3 = this.y.f(false, this.J);
        float f4 = this.H.f(false, this.K);
        boolean z = this.h;
        float f5 = this.n;
        if (z) {
            if (f5 != 1.0f) {
                this.n = dd8.d((float) min, 200.0f, f5, 1.0f);
                invalidate();
            }
        } else if (f5 != 0.0f) {
            this.n = vp1.v((float) min, 200.0f, f5, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f6 = this.r;
        if (z2) {
            if (f6 != 1.0f) {
                this.r = dd8.d((float) min, 200.0f, f6, 1.0f);
                invalidate();
            }
        } else if (f6 != 0.0f) {
            this.r = vp1.v((float) min, 200.0f, f6, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = pm.M(16.0f);
        int M2 = pm.M(3.0f);
        int M3 = pm.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = pm.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(pm.Y1(this.r, i, i2), 0.0f, pm.Y1(this.r, M3, M), pm.Y1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(pm.Y1(this.r, M3, M2), height);
        rectF2.set(pm.Y1(this.r, i, -M2), height - (M2 << 1), pm.Y1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f7 = M;
        this.c.lineTo(pm.Y1(this.r, i, i2), f7);
        rectF2.set(pm.Y1(this.r, i, i2), 0.0f, pm.Y1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        t43 t43Var = t43.f;
        canvas.translate(t43Var.getInterpolation(this.r) * pm.M(32.0f), rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f8 = (f2 - f3) / (f4 - f3);
        float f9 = M2 * 1.5f;
        a(t43Var.getInterpolation(this.r) * pm.M(32.0f), o3i.a(of4.A(1.0f, f8, rectF.height(), rectF.top), rectF.top + f7, rectF.bottom - Math.min(f9, f7)), pm.V1(pm.M(12.0f), pm.V1(Math.min(f9, f7), f7, f8), this.r), canvas, false);
        if (this.N && this.r != 0.0f && this.w && this.I != null) {
            cf9 cf9Var = this.I;
            float f10 = cf9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, cf9Var.getCurrentBrush().g() * c50.y(f10, 0.043945312f, f2, 0.00390625f * f10) * this.I.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, pm.M(32.0f), (getHeight() + height) / 2.0f);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = ((GestureDetector) this.d.b).onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        this.f = false;
        invalidate();
        return onTouchEvent;
    }

    public void setBrushWeight(float f) {
        this.L.c = f;
        invalidate();
    }

    public void setColorSwatch(kjb kjbVar) {
        this.L = kjbVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.M = runnable;
    }

    public void setRenderView(cf9 cf9Var) {
        this.I = cf9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(i38 i38Var) {
        this.O = i38Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
