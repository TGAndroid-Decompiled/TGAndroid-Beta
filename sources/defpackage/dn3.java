package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class dn3 extends FrameLayout {
    public p5b H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public boolean R;
    public final hqb S;
    public float T;
    public float U;
    public ak9 V;
    public vm3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public jy0 e;
    public final io e0;
    public TLRPC.User f;
    public final vo3 f0;
    public TLRPC.Chat h;
    public final le0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final le0 w;
    public boolean x;
    public final FrameLayout y;

    public dn3(vo3 vo3Var, Context context) {
        super(context);
        boolean z;
        this.f0 = vo3Var;
        this.n = new le0((h8c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new le0((h8c) null);
        this.x = true;
        hqb hqbVar = new hqb(null, true);
        this.S = hqbVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new io(this, 0L, 350L, m93.h);
        if (vo3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        hqbVar.o = z;
        hqbVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, mgf.c(-2.0f, -1));
        imageReceiver.p0(cn.M(48.0f) / 2);
        imageReceiver2.p0(cn.M(48.0f) / 2);
    }

    public void setClipInParent(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).setClipChildren(z);
        }
        if (getParent() != null && getParent().getParent() != null && getParent().getParent().getParent() != null) {
            ((ViewGroup) getParent().getParent().getParent()).setClipChildren(z);
        }
    }

    public final void b() {
        int textColor;
        p5b p5bVar = new p5b(getContext());
        this.H = p5bVar;
        p5bVar.setTypeface(cn.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        p5b p5bVar2 = this.H;
        textColor = this.f0.getTextColor();
        p5bVar2.setTextColor(textColor);
        j38.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, mgf.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.p0(cn.M(48.0f) / 2);
        this.s.p0(cn.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        vo3 vo3Var = this.f0;
        Paint paint = vo3Var.L;
        int i2 = vo3Var.b;
        Paint paint2 = vo3Var.K;
        upb upbVar = vo3Var.s;
        Drawable drawable = vo3Var.c;
        if (this.J && !upbVar.J(this.I) && Utilities.x(upbVar.E(this.I))) {
            float M = f + cn.M(16.0f);
            float M2 = f2 + cn.M(16.0f);
            paint2.setColor(l8c.q1(f3, vo3Var.f(l8c.Ql)));
            if (i2 == 0) {
                paint.setColor(l8c.q1(f3, vo3Var.f(l8c.m8)));
            } else {
                paint.setColor(l8c.q1(f3, vo3Var.f(l8c.G8)));
            }
            canvas.drawCircle(M, M2, cn.M(11.0f), paint);
            canvas.drawCircle(M, M2, cn.M(9.0f), paint2);
            if (i2 == 0) {
                i = l8c.m8;
            } else {
                i = l8c.G8;
            }
            int f4 = vo3Var.f(i);
            if (f4 != vo3Var.e) {
                vo3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float i;
        int i2;
        int i3 = (this.N > f ? 1 : (this.N == f ? 0 : -1));
        vo3 vo3Var = this.f0;
        if (i3 != 0 || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            vo3Var.h.invalidate();
        }
        if (this.R) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(vo3Var.R / vo3Var.F0, 1.0f, 0.0f);
        }
        this.U = i;
        float f4 = i * this.T;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f4);
        if (f4 > 0.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        frameLayout.setVisibility(i2);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = cn.M(26.33f);
        return cn.V1(cn.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.f0.g0) + (cn.V1(cn.M(48.0f), M, this.N) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            vo3 vo3Var = this.f0;
            xm3 xm3Var = vo3Var.r;
            if (parent == xm3Var) {
                xm3Var.invalidate();
            } else {
                vo3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.H();
        this.s.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.J();
        this.s.J();
        this.S.g();
        jy0 jy0Var = this.e;
        if (jy0Var != null) {
            jy0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.R) {
            i3 = cn.M(70.0f);
        } else {
            i3 = this.f0.Q;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        TLRPC.User user;
        if (this.M != j) {
            this.M = j;
            if (j != -1) {
                z = true;
            } else {
                z = false;
            }
            this.L = z;
            ImageReceiver imageReceiver = this.s;
            if (z) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i2 = this.f0.f;
                if (i > 0) {
                    TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
                    this.f = a2;
                    this.h = null;
                    user = a2;
                } else {
                    TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j));
                    this.h = N0;
                    this.f = null;
                    user = N0;
                }
                if (user != null) {
                    le0 le0Var = this.w;
                    le0Var.o(user);
                    imageReceiver.T(user, le0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        hqb hqbVar = this.S;
        if (z && hqbVar.H == null) {
            hqbVar.H = new v71(this, 1.5f, 5.0f);
        }
        v71 v71Var = hqbVar.H;
        if (v71Var != null) {
            v71Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            vo3 vo3Var = this.f0;
            xm3 xm3Var = vo3Var.r;
            if (parent == xm3Var) {
                xm3Var.invalidate();
            }
            vo3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
