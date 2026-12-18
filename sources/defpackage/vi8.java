package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class vi8 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final f6c b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final gm h;
    public final gm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public vi8(Context context, f6c f6cVar) {
        super(context);
        this.c = 0.0f;
        i83 i83Var = i83.h;
        this.h = new gm(this, 350L, i83Var);
        this.n = new gm(this, 350L, i83Var);
        this.H = new Paint(1);
        this.b = f6cVar;
        this.a = j6c.u0(j6c.m8, f6cVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        vo7 vo7Var;
        uo7 uo7Var = null;
        if (i2 >= 0 && i >= 0 && (vo7Var = ep7.s1(i).L3) != null) {
            uo7Var = vo7Var.d(i2);
        }
        c(uo7Var, z);
    }

    public final void c(uo7 uo7Var, boolean z) {
        boolean o;
        this.d = false;
        f6c f6cVar = this.b;
        if (uo7Var == null) {
            this.d = true;
            int u0 = j6c.u0(j6c.m8, f6cVar);
            this.f = u0;
            this.e = u0;
        } else {
            if (f6cVar != null) {
                o = f6cVar.a();
            } else {
                o = j6c.I.o();
            }
            this.e = uo7Var.c(o);
            this.f = uo7Var.d(o);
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
        gm gmVar = this.n;
        gm gmVar2 = this.h;
        if (z && (this.e != (u0 = j6c.u0(j6c.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            gmVar2.a(u0, true);
            gmVar.a(u0, true);
        }
        int a = gmVar2.a(this.e, false);
        int a2 = gmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = cm.a;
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
        int i2 = j6c.p8;
        f6c f6cVar = this.b;
        int u0 = j6c.u0(i2, f6cVar);
        if (this.d) {
            i = j6c.u0(i2, f6cVar);
        } else {
            i = -1;
        }
        return lq2.f(this.c, u0, i);
    }

    public int getColor() {
        return lq2.f(this.c, j6c.u0(j6c.m8, this.b), lq2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = j6c.m8;
        f6c f6cVar = this.b;
        if (cm.B(j6c.u0(i, f6cVar)) > 0.721f) {
            a = j6c.u0(j6c.p8, f6cVar);
        } else {
            a = j6c.a(0.08f, -0.08f, j6c.u0(i, f6cVar));
        }
        gm gmVar = this.h;
        int i2 = gmVar.c;
        gm gmVar2 = this.n;
        if (cm.B(lq2.f(0.75f, i2, gmVar2.c)) > 0.721f) {
            a2 = j6c.u0(j6c.p6, f6cVar);
        } else {
            a2 = j6c.a(0.08f, -0.08f, lq2.f(0.75f, gmVar.c, gmVar2.c));
        }
        return lq2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(cm.M(230.0f) + cm.m, 1073741824);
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
