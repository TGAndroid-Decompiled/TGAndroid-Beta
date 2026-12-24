package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class td8 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final k0c b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final fm h;
    public final fm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public td8(Context context, k0c k0cVar) {
        super(context);
        this.c = 0.0f;
        a73 a73Var = a73.h;
        this.h = new fm(this, 350L, a73Var);
        this.n = new fm(this, 350L, a73Var);
        this.E = new Paint(1);
        this.b = k0cVar;
        this.a = p0c.u0(p0c.m8, k0cVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        gk7 gk7Var;
        fk7 fk7Var = null;
        if (i2 >= 0 && i >= 0 && (gk7Var = pk7.u1(i).I3) != null) {
            fk7Var = gk7Var.d(i2);
        }
        c(fk7Var, z);
    }

    public final void c(fk7 fk7Var, boolean z) {
        boolean o;
        this.d = false;
        k0c k0cVar = this.b;
        if (fk7Var == null) {
            this.d = true;
            int u0 = p0c.u0(p0c.m8, k0cVar);
            this.f = u0;
            this.e = u0;
        } else {
            if (k0cVar != null) {
                o = k0cVar.a();
            } else {
                o = p0c.I.o();
            }
            this.e = fk7Var.c(o);
            this.f = fk7Var.d(o);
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
        fm fmVar = this.n;
        fm fmVar2 = this.h;
        if (z && (this.e != (u0 = p0c.u0(p0c.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            fmVar2.a(u0, true);
            fmVar.a(u0, true);
        }
        int a = fmVar2.a(this.e, false);
        int a2 = fmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = bm.a;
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
        int i2 = p0c.p8;
        k0c k0cVar = this.b;
        int u0 = p0c.u0(i2, k0cVar);
        if (this.d) {
            i = p0c.u0(i2, k0cVar);
        } else {
            i = -1;
        }
        return fp2.f(this.c, u0, i);
    }

    public int getColor() {
        return fp2.f(this.c, p0c.u0(p0c.m8, this.b), fp2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = p0c.m8;
        k0c k0cVar = this.b;
        if (bm.B(p0c.u0(i, k0cVar)) > 0.721f) {
            a = p0c.u0(p0c.p8, k0cVar);
        } else {
            a = p0c.a(0.08f, -0.08f, p0c.u0(i, k0cVar));
        }
        fm fmVar = this.h;
        int i2 = fmVar.c;
        fm fmVar2 = this.n;
        if (bm.B(fp2.f(0.75f, i2, fmVar2.c)) > 0.721f) {
            a2 = p0c.u0(p0c.p6, k0cVar);
        } else {
            a2 = p0c.a(0.08f, -0.08f, fp2.f(0.75f, fmVar.c, fmVar2.c));
        }
        return fp2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = View.MeasureSpec.makeMeasureSpec(bm.M(230.0f) + bm.m, 1073741824);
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
