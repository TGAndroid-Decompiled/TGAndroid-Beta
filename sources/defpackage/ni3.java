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
public final class ni3 extends FrameLayout {
    public ura E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;
    public long J;
    public float K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public final lcb P;
    public float Q;
    public float R;
    public q79 S;
    public gi3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final um b0;
    public boolean c;
    public final hk3 c0;
    public boolean d;
    public nw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final pc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final pc0 w;
    public boolean x;
    public final FrameLayout y;

    public ni3(hk3 hk3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = hk3Var;
        this.n = new pc0((stb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new pc0((stb) null);
        this.x = true;
        lcb lcbVar = new lcb(null, true);
        this.P = lcbVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new um(this, 0L, 350L, k63.h);
        if (hk3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        lcbVar.o = z;
        lcbVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, sye.c(-2.0f, -1));
        imageReceiver.q0(pl.M(48.0f) / 2);
        imageReceiver2.q0(pl.M(48.0f) / 2);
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
        ura uraVar = new ura(getContext());
        this.E = uraVar;
        uraVar.setTypeface(pl.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        ura uraVar2 = this.E;
        textColor = this.c0.getTextColor();
        uraVar2.setTextColor(textColor);
        es7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, sye.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(pl.M(48.0f) / 2);
        this.s.q0(pl.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        hk3 hk3Var = this.c0;
        Paint paint = hk3Var.I;
        int i2 = hk3Var.b;
        Paint paint2 = hk3Var.H;
        xbb xbbVar = hk3Var.s;
        Drawable drawable = hk3Var.c;
        if (this.G && !xbbVar.J(this.F) && Utilities.x(xbbVar.E(this.F))) {
            float M = f + pl.M(16.0f);
            float M2 = f2 + pl.M(16.0f);
            paint2.setColor(wtb.p1(f3, hk3Var.f(wtb.Yl)));
            if (i2 == 0) {
                paint.setColor(wtb.p1(f3, hk3Var.f(wtb.s8)));
            } else {
                paint.setColor(wtb.p1(f3, hk3Var.f(wtb.M8)));
            }
            canvas.drawCircle(M, M2, pl.M(11.0f), paint);
            canvas.drawCircle(M, M2, pl.M(9.0f), paint2);
            if (i2 == 0) {
                i = wtb.s8;
            } else {
                i = wtb.M8;
            }
            int f4 = hk3Var.f(i);
            if (f4 != hk3Var.e) {
                hk3Var.e = f4;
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
        int i3 = (this.K > f ? 1 : (this.K == f ? 0 : -1));
        hk3 hk3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            hk3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(hk3Var.O / hk3Var.C0, 1.0f, 0.0f);
        }
        this.R = i;
        float f4 = i * this.Q;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = pl.M(26.33f);
        return pl.T1(pl.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.c0.d0) + (pl.T1(pl.M(48.0f), M, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            hk3 hk3Var = this.c0;
            ii3 ii3Var = hk3Var.r;
            if (parent == ii3Var) {
                ii3Var.invalidate();
            } else {
                hk3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        this.s.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        this.s.K();
        this.P.g();
        nw0 nw0Var = this.e;
        if (nw0Var != null) {
            nw0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = pl.M(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        TLRPC.User user;
        if (this.J != j) {
            this.J = j;
            if (j != -1) {
                z = true;
            } else {
                z = false;
            }
            this.I = z;
            ImageReceiver imageReceiver = this.s;
            if (z) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i2 = this.c0.f;
                if (i > 0) {
                    TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(j));
                    this.f = X1;
                    this.h = null;
                    user = X1;
                } else {
                    TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    pc0 pc0Var = this.w;
                    pc0Var.o(user);
                    imageReceiver.U(user, pc0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        lcb lcbVar = this.P;
        if (z && lcbVar.H == null) {
            lcbVar.H = new u51(this, 1.5f, 5.0f);
        }
        u51 u51Var = lcbVar.H;
        if (u51Var != null) {
            u51Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            hk3 hk3Var = this.c0;
            ii3 ii3Var = hk3Var.r;
            if (parent == ii3Var) {
                ii3Var.invalidate();
            }
            hk3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
