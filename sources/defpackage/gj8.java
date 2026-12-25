package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class gj8 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final z6c b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final gn h;
    public final gn n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public gj8(Context context, z6c z6cVar) {
        super(context);
        this.c = 0.0f;
        k93 k93Var = k93.h;
        this.h = new gn(this, 350L, k93Var);
        this.n = new gn(this, 350L, k93Var);
        this.H = new Paint(1);
        this.b = z6cVar;
        this.a = d7c.u0(d7c.m8, z6cVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        tp7 tp7Var;
        sp7 sp7Var = null;
        if (i2 >= 0 && i >= 0 && (tp7Var = cq7.w1(i).L3) != null) {
            sp7Var = tp7Var.d(i2);
        }
        c(sp7Var, z);
    }

    public final void c(sp7 sp7Var, boolean z) {
        boolean o;
        this.d = false;
        z6c z6cVar = this.b;
        if (sp7Var == null) {
            this.d = true;
            int u0 = d7c.u0(d7c.m8, z6cVar);
            this.f = u0;
            this.e = u0;
        } else {
            if (z6cVar != null) {
                o = z6cVar.a();
            } else {
                o = d7c.I.o();
            }
            this.e = sp7Var.c(o);
            this.f = sp7Var.d(o);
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
        gn gnVar = this.n;
        gn gnVar2 = this.h;
        if (z && (this.e != (u0 = d7c.u0(d7c.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            gnVar2.a(u0, true);
            gnVar.a(u0, true);
        }
        int a = gnVar2.a(this.e, false);
        int a2 = gnVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = cn.a;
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
        int i2 = d7c.p8;
        z6c z6cVar = this.b;
        int u0 = d7c.u0(i2, z6cVar);
        if (this.d) {
            i = d7c.u0(i2, z6cVar);
        } else {
            i = -1;
        }
        return mr2.f(this.c, u0, i);
    }

    public int getColor() {
        return mr2.f(this.c, d7c.u0(d7c.m8, this.b), mr2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = d7c.m8;
        z6c z6cVar = this.b;
        if (cn.B(d7c.u0(i, z6cVar)) > 0.721f) {
            a = d7c.u0(d7c.p8, z6cVar);
        } else {
            a = d7c.a(0.08f, -0.08f, d7c.u0(i, z6cVar));
        }
        gn gnVar = this.h;
        int i2 = gnVar.c;
        gn gnVar2 = this.n;
        if (cn.B(mr2.f(0.75f, i2, gnVar2.c)) > 0.721f) {
            a2 = d7c.u0(d7c.p6, z6cVar);
        } else {
            a2 = d7c.a(0.08f, -0.08f, mr2.f(0.75f, gnVar.c, gnVar2.c));
        }
        return mr2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(cn.M(230.0f) + cn.m, 1073741824);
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
