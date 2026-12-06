package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class aa8 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final nvb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final yl h;
    public final yl n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public aa8(Context context, nvb nvbVar) {
        super(context);
        this.c = 0.0f;
        n63 n63Var = n63.h;
        this.h = new yl(this, 350L, n63Var);
        this.n = new yl(this, 350L, n63Var);
        this.E = new Paint(1);
        this.b = nvbVar;
        this.a = svb.w0(svb.s8, nvbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        hh7 hh7Var;
        gh7 gh7Var = null;
        if (i2 >= 0 && i >= 0 && (hh7Var = qh7.s1(i).I3) != null) {
            gh7Var = hh7Var.d(i2);
        }
        c(gh7Var, z);
    }

    public final void c(gh7 gh7Var, boolean z) {
        boolean o;
        this.d = false;
        nvb nvbVar = this.b;
        if (gh7Var == null) {
            this.d = true;
            int w0 = svb.w0(svb.s8, nvbVar);
            this.f = w0;
            this.e = w0;
        } else {
            if (nvbVar != null) {
                o = nvbVar.b();
            } else {
                o = svb.I.o();
            }
            this.e = gh7Var.c(o);
            this.f = gh7Var.d(o);
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int w0;
        boolean z = this.d;
        yl ylVar = this.n;
        yl ylVar2 = this.h;
        if (z && (this.e != (w0 = svb.w0(svb.s8, this.b)) || this.f != w0)) {
            this.f = w0;
            this.e = w0;
            ylVar2.a(w0, true);
            ylVar.a(w0, true);
        }
        int a = ylVar2.a(this.e, false);
        int a2 = ylVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = ul.a;
            float f5 = f - 0.0f;
            float f6 = f3 - 0.0f;
            this.s = a2;
            this.r = a;
            RadialGradient radialGradient2 = new RadialGradient(f2, f4, ((float) Math.sqrt((f6 * f6) + (f5 * f5))) * 0.75f, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            this.y = radialGradient2;
            paint.setShader(radialGradient2);
            a();
        }
        if (this.c < 1.0f && !this.F) {
            canvas2 = canvas;
            canvas2.drawColor(this.a);
        } else {
            canvas2 = canvas;
        }
        if (this.F) {
            i = 255;
        } else {
            i = (int) (this.c * 255.0f);
        }
        paint.setAlpha(i);
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i;
        int i2 = svb.v8;
        nvb nvbVar = this.b;
        int w0 = svb.w0(i2, nvbVar);
        if (this.d) {
            i = svb.w0(i2, nvbVar);
        } else {
            i = -1;
        }
        return qo2.f(this.c, w0, i);
    }

    public int getColor() {
        return qo2.f(this.c, svb.w0(svb.s8, this.b), qo2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = svb.s8;
        nvb nvbVar = this.b;
        if (ul.B(svb.w0(i, nvbVar)) > 0.721f) {
            a = svb.w0(svb.v8, nvbVar);
        } else {
            a = svb.a(0.08f, -0.08f, svb.w0(i, nvbVar));
        }
        yl ylVar = this.h;
        int i2 = ylVar.c;
        yl ylVar2 = this.n;
        if (ul.B(qo2.f(0.75f, i2, ylVar2.c)) > 0.721f) {
            a2 = svb.w0(svb.v6, nvbVar);
        } else {
            a2 = svb.a(0.08f, -0.08f, qo2.f(0.75f, ylVar.c, ylVar2.c));
        }
        return qo2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = er8.B(230.0f, ul.m, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public void setProgressToGradient(float f) {
        if (Math.abs(this.c - f) > 0.001f) {
            this.c = f;
            a();
            invalidate();
        }
    }

    public void a() {
    }
}
