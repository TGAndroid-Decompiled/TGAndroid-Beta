package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class c98 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final wue b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final tm h;
    public final tm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public c98(Context context, wue wueVar) {
        super(context);
        this.c = 0.0f;
        t43 t43Var = t43.h;
        this.h = new tm(this, 350L, t43Var);
        this.n = new tm(this, 350L, t43Var);
        this.H = new Paint(1);
        this.b = wueVar;
        this.a = ave.u0(ave.m8, wueVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        a01 a01Var;
        wf7 wf7Var = null;
        if (i2 >= 0 && i >= 0 && (a01Var = gg7.w1(i).L3) != null) {
            wf7Var = a01Var.g(i2);
        }
        c(wf7Var, z);
    }

    public final void c(wf7 wf7Var, boolean z) {
        boolean o;
        this.d = false;
        wue wueVar = this.b;
        if (wf7Var == null) {
            this.d = true;
            int u0 = ave.u0(ave.m8, wueVar);
            this.f = u0;
            this.e = u0;
        } else {
            if (wueVar != null) {
                o = wueVar.a();
            } else {
                o = ave.I.o();
            }
            this.e = wf7Var.c(o);
            this.f = wf7Var.d(o);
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
        int u0;
        boolean z = this.d;
        tm tmVar = this.n;
        tm tmVar2 = this.h;
        if (z && (this.e != (u0 = ave.u0(ave.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            tmVar2.a(u0, true);
            tmVar.a(u0, true);
        }
        int a = tmVar2.a(this.e, false);
        int a2 = tmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = pm.a;
            float f5 = f - 0.0f;
            float f6 = f3 - 0.0f;
            this.s = a2;
            this.r = a;
            RadialGradient radialGradient2 = new RadialGradient(f2, f4, ((float) Math.sqrt((f6 * f6) + (f5 * f5))) * 0.75f, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            this.y = radialGradient2;
            paint.setShader(radialGradient2);
            a();
        }
        if (this.c < 1.0f && !this.I) {
            canvas2 = canvas;
            canvas2.drawColor(this.a);
        } else {
            canvas2 = canvas;
        }
        if (this.I) {
            i = 255;
        } else {
            i = (int) (this.c * 255.0f);
        }
        paint.setAlpha(i);
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i;
        int i2 = ave.p8;
        wue wueVar = this.b;
        int u0 = ave.u0(i2, wueVar);
        if (this.d) {
            i = ave.u0(i2, wueVar);
        } else {
            i = -1;
        }
        return en2.f(this.c, u0, i);
    }

    public int getColor() {
        return en2.f(this.c, ave.u0(ave.m8, this.b), en2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = ave.m8;
        wue wueVar = this.b;
        if (pm.B(ave.u0(i, wueVar)) > 0.721f) {
            a = ave.u0(ave.p8, wueVar);
        } else {
            a = ave.a(0.08f, -0.08f, ave.u0(i, wueVar));
        }
        tm tmVar = this.h;
        int i2 = tmVar.c;
        tm tmVar2 = this.n;
        if (pm.B(en2.f(0.75f, i2, tmVar2.c)) > 0.721f) {
            a2 = ave.u0(ave.p6, wueVar);
        } else {
            a2 = ave.a(0.08f, -0.08f, en2.f(0.75f, tmVar.c, tmVar2.c));
        }
        return en2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(pm.M(230.0f) + pm.m, 1073741824);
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
