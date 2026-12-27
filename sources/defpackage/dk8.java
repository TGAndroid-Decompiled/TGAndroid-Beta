package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class dk8 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final krd b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final en h;
    public final en n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public dk8(Context context, krd krdVar) {
        super(context);
        this.c = 0.0f;
        d93 d93Var = d93.h;
        this.h = new en(this, 350L, d93Var);
        this.n = new en(this, 350L, d93Var);
        this.H = new Paint(1);
        this.b = krdVar;
        this.a = ord.u0(ord.m8, krdVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        bq7 bq7Var;
        aq7 aq7Var = null;
        if (i2 >= 0 && i >= 0 && (bq7Var = kq7.w1(i).L3) != null) {
            aq7Var = bq7Var.d(i2);
        }
        c(aq7Var, z);
    }

    public final void c(aq7 aq7Var, boolean z) {
        boolean o;
        this.d = false;
        krd krdVar = this.b;
        if (aq7Var == null) {
            this.d = true;
            int u0 = ord.u0(ord.m8, krdVar);
            this.f = u0;
            this.e = u0;
        } else {
            if (krdVar != null) {
                o = krdVar.a();
            } else {
                o = ord.I.o();
            }
            this.e = aq7Var.c(o);
            this.f = aq7Var.d(o);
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
        en enVar = this.n;
        en enVar2 = this.h;
        if (z && (this.e != (u0 = ord.u0(ord.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            enVar2.a(u0, true);
            enVar.a(u0, true);
        }
        int a = enVar2.a(this.e, false);
        int a2 = enVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = an.a;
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
        int i2 = ord.p8;
        krd krdVar = this.b;
        int u0 = ord.u0(i2, krdVar);
        if (this.d) {
            i = ord.u0(i2, krdVar);
        } else {
            i = -1;
        }
        return gr2.f(this.c, u0, i);
    }

    public int getColor() {
        return gr2.f(this.c, ord.u0(ord.m8, this.b), gr2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = ord.m8;
        krd krdVar = this.b;
        if (an.B(ord.u0(i, krdVar)) > 0.721f) {
            a = ord.u0(ord.p8, krdVar);
        } else {
            a = ord.a(0.08f, -0.08f, ord.u0(i, krdVar));
        }
        en enVar = this.h;
        int i2 = enVar.c;
        en enVar2 = this.n;
        if (an.B(gr2.f(0.75f, i2, enVar2.c)) > 0.721f) {
            a2 = ord.u0(ord.p6, krdVar);
        } else {
            a2 = ord.a(0.08f, -0.08f, gr2.f(0.75f, enVar.c, enVar2.c));
        }
        return gr2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(an.M(230.0f) + an.m, 1073741824);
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
