package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class t58 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final wqb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final lm h;
    public final lm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public t58(Context context, wqb wqbVar) {
        super(context);
        this.c = 0.0f;
        r53 r53Var = r53.h;
        this.h = new lm(this, 350L, r53Var);
        this.n = new lm(this, 350L, r53Var);
        this.E = new Paint(1);
        this.b = wqbVar;
        this.a = brb.v0(brb.s8, wqbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        pe7 pe7Var;
        oe7 oe7Var = null;
        if (i2 >= 0 && i >= 0 && (pe7Var = ye7.t1(i).G3) != null) {
            oe7Var = pe7Var.d(i2);
        }
        c(oe7Var, z);
    }

    public final void c(oe7 oe7Var, boolean z) {
        boolean o;
        this.d = false;
        wqb wqbVar = this.b;
        if (oe7Var == null) {
            this.d = true;
            int v0 = brb.v0(brb.s8, wqbVar);
            this.f = v0;
            this.e = v0;
        } else {
            if (wqbVar != null) {
                o = wqbVar.a();
            } else {
                o = brb.I.o();
            }
            this.e = oe7Var.c(o);
            this.f = oe7Var.d(o);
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
        lm lmVar = this.n;
        lm lmVar2 = this.h;
        if (z && (this.e != (v0 = brb.v0(brb.s8, this.b)) || this.f != v0)) {
            this.f = v0;
            this.e = v0;
            lmVar2.a(v0, true);
            lmVar.a(v0, true);
        }
        int a = lmVar2.a(this.e, false);
        int a2 = lmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = hm.a;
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
        int i2 = brb.v8;
        wqb wqbVar = this.b;
        int v0 = brb.v0(i2, wqbVar);
        if (this.d) {
            i = brb.v0(i2, wqbVar);
        } else {
            i = -1;
        }
        return co2.f(this.c, v0, i);
    }

    public int getColor() {
        return co2.f(this.c, brb.v0(brb.s8, this.b), co2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = brb.s8;
        wqb wqbVar = this.b;
        if (hm.B(brb.v0(i, wqbVar)) > 0.721f) {
            a = brb.v0(brb.v8, wqbVar);
        } else {
            a = brb.a(0.08f, -0.08f, brb.v0(i, wqbVar));
        }
        lm lmVar = this.h;
        int i2 = lmVar.c;
        lm lmVar2 = this.n;
        if (hm.B(co2.f(0.75f, i2, lmVar2.c)) > 0.721f) {
            a2 = brb.v0(brb.v6, wqbVar);
        } else {
            a2 = brb.a(0.08f, -0.08f, co2.f(0.75f, lmVar.c, lmVar2.c));
        }
        return co2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = um8.E(230.0f, hm.m, 1073741824);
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
