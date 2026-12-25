package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
public final class n22 extends View implements w6c {
    public LinearGradient H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public qo0 a;
    public qo0 b;
    public int c;
    public int d;
    public fb5 e;
    public int f;
    public int h;
    public final Paint n;
    public LinearGradient r;
    public LinearGradient s;
    public z6c w;
    public final Paint x;
    public LinearGradient y;

    public n22(Context context) {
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
        int p = mr2.p(i, (Color.alpha(i) << 1) / 3);
        int p2 = mr2.p(this.h, 0);
        if (z) {
            return new LinearGradient(0.0f, 0.0f, 0.0f, this.c, new int[]{i, p, p2}, new float[]{0.0f, 0.82f, 1.0f}, Shader.TileMode.CLAMP);
        }
        return new LinearGradient(0.0f, getMeasuredHeight() - this.d, 0.0f, getMeasuredHeight(), new int[]{p2, p, i}, new float[]{0.0f, 0.18f, 1.0f}, Shader.TileMode.CLAMP);
    }

    public final void c(jo0 jo0Var, mo0 mo0Var) {
        ho0 c = jo0Var.c(this, null, false);
        c.q(mo0Var);
        qo0 qo0Var = new qo0(c);
        this.a = qo0Var;
        qo0Var.b(-cn.M(30.0f), true);
        ho0 c2 = jo0Var.c(this, null, false);
        c2.q(mo0Var);
        qo0 qo0Var2 = new qo0(c2);
        this.b = qo0Var2;
        qo0Var2.b(cn.M(30.0f), true);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (d7c.h1(this.w)) {
            int u0 = d7c.u0(d7c.wa, this.w);
            int u02 = d7c.u0(d7c.xa, this.w);
            int measuredHeight = getMeasuredHeight();
            if (this.y == null || this.J != u0 || this.I != u02 || this.K != this.c || this.L != this.d || this.M != measuredHeight) {
                this.J = u0;
                this.I = u02;
                this.K = this.c;
                this.L = this.d;
                this.M = measuredHeight;
                z6c z6cVar = this.w;
                if (z6cVar != null) {
                    z6cVar.a();
                } else {
                    d7c.I.o();
                }
                int[] iArr = {mr2.p(mr2.f(0.04f, mr2.p(u0, 255), -16777216), Color.alpha(u0)), mr2.p(mr2.f(0.0224f, mr2.p(u02, 255), -16777216), Color.alpha(u02)), mr2.p(u02, 0)};
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.y = new LinearGradient(0.0f, 0.0f, 0.0f, Math.max(1, this.c), iArr, new float[]{0.0f, 0.557f, 1.0f}, tileMode);
                this.H = new LinearGradient(0.0f, measuredHeight, 0.0f, measuredHeight - Math.max(1, this.d), iArr, new float[]{0.0f, 0.557f, 1.0f}, tileMode);
            }
            int i = this.c;
            Paint paint2 = this.x;
            if (i > 0 && this.a.K > 0) {
                paint2.setShader(this.y);
                paint2.setAlpha(this.a.K);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), this.c, paint2);
            }
            if (this.d > 0) {
                paint2.setShader(this.H);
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
            if (i2 > 0 && this.a.K > 0) {
                LinearGradient linearGradient = this.r;
                if (linearGradient == null) {
                    linearGradient = b(true);
                    this.r = linearGradient;
                }
                paint3.setShader(linearGradient);
                paint3.setAlpha(this.a.K);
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
        qo0 qo0Var = this.a;
        if (qo0Var.K != i) {
            qo0Var.K = i;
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
        this.a.J = z;
        this.b.J = z;
    }

    public void setOverlayColor(int i) {
        if (this.h != i) {
            this.h = i;
            this.s = null;
            this.r = null;
            invalidate();
        }
    }

    public void setResourcesProvider(z6c z6cVar) {
        this.w = z6cVar;
    }

    public void setup(jo0 jo0Var) {
        c(jo0Var, null);
    }

    public void setupColorKey(int i) {
        this.f = i;
        if (this.e == null) {
            fb5 fb5Var = new fb5();
            this.e = fb5Var;
            fb5Var.a(d7c.v0(null, i, false));
            fb5 fb5Var2 = this.e;
            setup(new jo0(fb5Var2, fb5Var2, fb5Var2));
        }
    }

    @Override
    public final void updateColors() {
        int i;
        fb5 fb5Var = this.e;
        if (fb5Var != null && (i = this.f) != -1) {
            fb5Var.a(d7c.v0(null, i, false));
            invalidate();
        }
    }
}
