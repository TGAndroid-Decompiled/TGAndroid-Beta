package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
public final class j02 extends View implements h0c {
    public LinearGradient E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public ym0 a;
    public ym0 b;
    public int c;
    public int d;
    public u55 e;
    public int f;
    public int h;
    public final Paint n;
    public LinearGradient r;
    public LinearGradient s;
    public k0c w;
    public final Paint x;
    public LinearGradient y;

    public j02(Context context) {
        super(context);
        this.n = new Paint();
        this.x = new Paint();
    }

    public final void a() {
        this.a.setBounds(0, 0, getMeasuredWidth(), this.c);
        this.b.setBounds(0, getMeasuredHeight() - this.d, getMeasuredWidth(), getMeasuredHeight());
        this.s = null;
        this.r = null;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.f));
    }

    public final LinearGradient b(boolean z) {
        int i = this.h;
        int p = fp2.p(i, (Color.alpha(i) << 1) / 3);
        int p2 = fp2.p(this.h, 0);
        if (z) {
            return new LinearGradient(0.0f, 0.0f, 0.0f, this.c, new int[]{i, p, p2}, new float[]{0.0f, 0.82f, 1.0f}, Shader.TileMode.CLAMP);
        }
        return new LinearGradient(0.0f, getMeasuredHeight() - this.d, 0.0f, getMeasuredHeight(), new int[]{p2, p, i}, new float[]{0.0f, 0.18f, 1.0f}, Shader.TileMode.CLAMP);
    }

    public final void c(sm0 sm0Var, vm0 vm0Var) {
        qm0 c = sm0Var.c(this, null, false);
        c.q(vm0Var);
        ym0 ym0Var = new ym0(c);
        this.a = ym0Var;
        ym0Var.b(-bm.M(30.0f), true);
        qm0 c2 = sm0Var.c(this, null, false);
        c2.q(vm0Var);
        ym0 ym0Var2 = new ym0(c2);
        this.b = ym0Var2;
        ym0Var2.b(bm.M(30.0f), true);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (p0c.g1(this.w)) {
            int v0 = p0c.v0(null, p0c.wa, false);
            int v02 = p0c.v0(null, p0c.xa, false);
            int measuredHeight = getMeasuredHeight();
            if (this.y == null || this.G != v0 || this.F != v02 || this.H != this.c || this.I != this.d || this.J != measuredHeight) {
                this.G = v0;
                this.F = v02;
                this.H = this.c;
                this.I = this.d;
                this.J = measuredHeight;
                k0c k0cVar = this.w;
                if (k0cVar != null) {
                    k0cVar.a();
                } else {
                    p0c.I.o();
                }
                int[] iArr = {fp2.p(fp2.f(0.04f, fp2.p(v0, 255), -16777216), Color.alpha(v0)), fp2.p(fp2.f(0.0224f, fp2.p(v02, 255), -16777216), Color.alpha(v02)), fp2.p(v02, 0)};
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.y = new LinearGradient(0.0f, 0.0f, 0.0f, Math.max(1, this.c), iArr, new float[]{0.0f, 0.557f, 1.0f}, tileMode);
                this.E = new LinearGradient(0.0f, measuredHeight, 0.0f, measuredHeight - Math.max(1, this.d), iArr, new float[]{0.0f, 0.557f, 1.0f}, tileMode);
            }
            int i = this.c;
            Paint paint2 = this.x;
            if (i > 0 && this.a.H > 0) {
                paint2.setShader(this.y);
                paint2.setAlpha(this.a.H);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), this.c, paint2);
            }
            if (this.d > 0) {
                paint2.setShader(this.E);
                paint2.setAlpha(255);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, measuredHeight - this.d, getMeasuredWidth(), measuredHeight, paint2);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            this.a.draw(canvas2);
            this.b.draw(canvas2);
        }
        if (Color.alpha(this.h) != 0) {
            int i2 = this.c;
            Paint paint3 = this.n;
            if (i2 > 0 && this.a.H > 0) {
                LinearGradient linearGradient = this.r;
                if (linearGradient == null) {
                    linearGradient = b(true);
                    this.r = linearGradient;
                }
                paint3.setShader(linearGradient);
                paint3.setAlpha(this.a.H);
                paint = paint3;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), this.c, paint);
            } else {
                paint = paint3;
            }
            if (this.d > 0) {
                LinearGradient linearGradient2 = this.s;
                if (linearGradient2 == null) {
                    linearGradient2 = b(false);
                    this.s = linearGradient2;
                }
                paint.setShader(linearGradient2);
                paint.setAlpha(255);
                canvas.drawRect(0.0f, getMeasuredHeight() - this.d, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    public void setFadeHeightBottom(int i) {
        this.b.b(i, true);
    }

    public void setFadeHeightTop(int i) {
        this.a.b(-i, true);
    }

    public void setFadeTopAlpha(int i) {
        ym0 ym0Var = this.a;
        if (ym0Var.H != i) {
            ym0Var.H = i;
            invalidate();
        }
    }

    public void setFadeZoneBottom(int i) {
        if (this.d != i) {
            this.d = i;
            a();
            invalidate();
        }
    }

    public void setFadeZoneTop(int i) {
        if (this.c != i) {
            this.c = i;
            a();
            invalidate();
        }
    }

    public void setIgnoreFastWay(boolean z) {
        this.a.G = z;
        this.b.G = z;
    }

    public void setOverlayColor(int i) {
        if (this.h != i) {
            this.h = i;
            this.s = null;
            this.r = null;
            invalidate();
        }
    }

    public void setResourcesProvider(k0c k0cVar) {
        this.w = k0cVar;
    }

    public void setup(sm0 sm0Var) {
        c(sm0Var, null);
    }

    public void setupColorKey(int i) {
        this.f = i;
        if (this.e == null) {
            u55 u55Var = new u55();
            this.e = u55Var;
            u55Var.a(p0c.v0(null, i, false));
            u55 u55Var2 = this.e;
            setup(new sm0(u55Var2, u55Var2, u55Var2));
        }
    }

    @Override
    public final void updateColors() {
        int i;
        u55 u55Var = this.e;
        if (u55Var != null && (i = this.f) != -1) {
            u55Var.a(p0c.v0(null, i, false));
            invalidate();
        }
    }
}
