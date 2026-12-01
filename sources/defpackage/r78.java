package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class r78 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final vsb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final kl h;
    public final kl n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public r78(Context context, vsb vsbVar) {
        super(context);
        this.c = 0.0f;
        q53 q53Var = q53.h;
        this.h = new kl(this, 350L, q53Var);
        this.n = new kl(this, 350L, q53Var);
        this.E = new Paint(1);
        this.b = vsbVar;
        this.a = zsb.v0(zsb.s8, vsbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        wf7 wf7Var;
        vf7 vf7Var = null;
        if (i2 >= 0 && i >= 0 && (wf7Var = fg7.s1(i).G3) != null) {
            vf7Var = wf7Var.d(i2);
        }
        c(vf7Var, z);
    }

    public final void c(vf7 vf7Var, boolean z) {
        boolean o;
        this.d = false;
        vsb vsbVar = this.b;
        if (vf7Var == null) {
            this.d = true;
            int v0 = zsb.v0(zsb.s8, vsbVar);
            this.f = v0;
            this.e = v0;
        } else {
            if (vsbVar != null) {
                o = vsbVar.b();
            } else {
                o = zsb.I.o();
            }
            this.e = vf7Var.c(o);
            this.f = vf7Var.d(o);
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
        kl klVar = this.n;
        kl klVar2 = this.h;
        if (z && (this.e != (v0 = zsb.v0(zsb.s8, this.b)) || this.f != v0)) {
            this.f = v0;
            this.e = v0;
            klVar2.a(v0, true);
            klVar.a(v0, true);
        }
        int a = klVar2.a(this.e, false);
        int a2 = klVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = gl.a;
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
        int i2 = zsb.v8;
        vsb vsbVar = this.b;
        int v0 = zsb.v0(i2, vsbVar);
        if (this.d) {
            i = zsb.v0(i2, vsbVar);
        } else {
            i = -1;
        }
        return yn2.f(this.c, v0, i);
    }

    public int getColor() {
        return yn2.f(this.c, zsb.v0(zsb.s8, this.b), yn2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = zsb.s8;
        vsb vsbVar = this.b;
        if (gl.B(zsb.v0(i, vsbVar)) > 0.721f) {
            a = zsb.v0(zsb.v8, vsbVar);
        } else {
            a = zsb.a(0.08f, -0.08f, zsb.v0(i, vsbVar));
        }
        kl klVar = this.h;
        int i2 = klVar.c;
        kl klVar2 = this.n;
        if (gl.B(yn2.f(0.75f, i2, klVar2.c)) > 0.721f) {
            a2 = zsb.v0(zsb.v6, vsbVar);
        } else {
            a2 = zsb.a(0.08f, -0.08f, yn2.f(0.75f, klVar.c, klVar2.c));
        }
        return yn2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = vo8.E(230.0f, gl.m, 1073741824);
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
