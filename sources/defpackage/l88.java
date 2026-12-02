package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class l88 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final stb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final sl h;
    public final sl n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public l88(Context context, stb stbVar) {
        super(context);
        this.c = 0.0f;
        j63 j63Var = j63.h;
        this.h = new sl(this, 350L, j63Var);
        this.n = new sl(this, 350L, j63Var);
        this.E = new Paint(1);
        this.b = stbVar;
        this.a = xtb.v0(xtb.s8, stbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        qg7 qg7Var;
        pg7 pg7Var = null;
        if (i2 >= 0 && i >= 0 && (qg7Var = zg7.s1(i).G3) != null) {
            pg7Var = qg7Var.d(i2);
        }
        c(pg7Var, z);
    }

    public final void c(pg7 pg7Var, boolean z) {
        boolean o;
        this.d = false;
        stb stbVar = this.b;
        if (pg7Var == null) {
            this.d = true;
            int v0 = xtb.v0(xtb.s8, stbVar);
            this.f = v0;
            this.e = v0;
        } else {
            if (stbVar != null) {
                o = stbVar.b();
            } else {
                o = xtb.I.o();
            }
            this.e = pg7Var.c(o);
            this.f = pg7Var.d(o);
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
        int v0;
        boolean z = this.d;
        sl slVar = this.n;
        sl slVar2 = this.h;
        if (z && (this.e != (v0 = xtb.v0(xtb.s8, this.b)) || this.f != v0)) {
            this.f = v0;
            this.e = v0;
            slVar2.a(v0, true);
            slVar.a(v0, true);
        }
        int a = slVar2.a(this.e, false);
        int a2 = slVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = ol.a;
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
        int i2 = xtb.v8;
        stb stbVar = this.b;
        int v0 = xtb.v0(i2, stbVar);
        if (this.d) {
            i = xtb.v0(i2, stbVar);
        } else {
            i = -1;
        }
        return lo2.f(this.c, v0, i);
    }

    public int getColor() {
        return lo2.f(this.c, xtb.v0(xtb.s8, this.b), lo2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = xtb.s8;
        stb stbVar = this.b;
        if (ol.B(xtb.v0(i, stbVar)) > 0.721f) {
            a = xtb.v0(xtb.v8, stbVar);
        } else {
            a = xtb.a(0.08f, -0.08f, xtb.v0(i, stbVar));
        }
        sl slVar = this.h;
        int i2 = slVar.c;
        sl slVar2 = this.n;
        if (ol.B(lo2.f(0.75f, i2, slVar2.c)) > 0.721f) {
            a2 = xtb.v0(xtb.v6, stbVar);
        } else {
            a2 = xtb.a(0.08f, -0.08f, lo2.f(0.75f, slVar.c, slVar2.c));
        }
        return lo2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = op8.E(230.0f, ol.m, 1073741824);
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
