package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class rd8 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final ule b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final rm h;
    public final rm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public rd8(Context context, ule uleVar) {
        super(context);
        this.c = 0.0f;
        i63 i63Var = i63.h;
        this.h = new rm(this, 350L, i63Var);
        this.n = new rm(this, 350L, i63Var);
        this.H = new Paint(1);
        this.b = uleVar;
        this.a = yle.u0(yle.m8, uleVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        l01 l01Var;
        ck7 ck7Var = null;
        if (i2 >= 0 && i >= 0 && (l01Var = mk7.w1(i).L3) != null) {
            ck7Var = l01Var.g(i2);
        }
        c(ck7Var, z);
    }

    public final void c(ck7 ck7Var, boolean z) {
        boolean o;
        this.d = false;
        ule uleVar = this.b;
        if (ck7Var == null) {
            this.d = true;
            int u0 = yle.u0(yle.m8, uleVar);
            this.f = u0;
            this.e = u0;
        } else {
            if (uleVar != null) {
                o = uleVar.a();
            } else {
                o = yle.I.o();
            }
            this.e = ck7Var.c(o);
            this.f = ck7Var.d(o);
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
        rm rmVar = this.n;
        rm rmVar2 = this.h;
        if (z && (this.e != (u0 = yle.u0(yle.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            rmVar2.a(u0, true);
            rmVar.a(u0, true);
        }
        int a = rmVar2.a(this.e, false);
        int a2 = rmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = nm.a;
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
        int i2 = yle.p8;
        ule uleVar = this.b;
        int u0 = yle.u0(i2, uleVar);
        if (this.d) {
            i = yle.u0(i2, uleVar);
        } else {
            i = -1;
        }
        return so2.f(this.c, u0, i);
    }

    public int getColor() {
        return so2.f(this.c, yle.u0(yle.m8, this.b), so2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = yle.m8;
        ule uleVar = this.b;
        if (nm.B(yle.u0(i, uleVar)) > 0.721f) {
            a = yle.u0(yle.p8, uleVar);
        } else {
            a = yle.a(0.08f, -0.08f, yle.u0(i, uleVar));
        }
        rm rmVar = this.h;
        int i2 = rmVar.c;
        rm rmVar2 = this.n;
        if (nm.B(so2.f(0.75f, i2, rmVar2.c)) > 0.721f) {
            a2 = yle.u0(yle.p6, uleVar);
        } else {
            a2 = yle.a(0.08f, -0.08f, so2.f(0.75f, rmVar.c, rmVar2.c));
        }
        return so2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(nm.M(230.0f) + nm.m, 1073741824);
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
