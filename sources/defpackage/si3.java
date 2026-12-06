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
public final class si3 extends FrameLayout {
    public tta E;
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
    public final jeb P;
    public float Q;
    public float R;
    public i99 S;
    public li3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final zm b0;
    public boolean c;
    public final mk3 c0;
    public boolean d;
    public sw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final uc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final uc0 w;
    public boolean x;
    public final FrameLayout y;

    public si3(mk3 mk3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = mk3Var;
        this.n = new uc0((nvb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new uc0((nvb) null);
        this.x = true;
        jeb jebVar = new jeb(null, true);
        this.P = jebVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new zm(this, 0L, 350L, n63.h);
        if (mk3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        jebVar.o = z;
        jebVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, n0f.c(-2.0f, -1));
        imageReceiver.q0(ul.M(48.0f) / 2);
        imageReceiver2.q0(ul.M(48.0f) / 2);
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
        tta ttaVar = new tta(getContext());
        this.E = ttaVar;
        ttaVar.setTypeface(ul.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        tta ttaVar2 = this.E;
        textColor = this.c0.getTextColor();
        ttaVar2.setTextColor(textColor);
        yt7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, n0f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(ul.M(48.0f) / 2);
        this.s.q0(ul.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        mk3 mk3Var = this.c0;
        Paint paint = mk3Var.I;
        int i2 = mk3Var.b;
        Paint paint2 = mk3Var.H;
        vdb vdbVar = mk3Var.s;
        Drawable drawable = mk3Var.c;
        if (this.G && !vdbVar.J(this.F) && Utilities.x(vdbVar.E(this.F))) {
            float M = f + ul.M(16.0f);
            float M2 = f2 + ul.M(16.0f);
            paint2.setColor(svb.r1(f3, mk3Var.f(svb.Wl)));
            if (i2 == 0) {
                paint.setColor(svb.r1(f3, mk3Var.f(svb.s8)));
            } else {
                paint.setColor(svb.r1(f3, mk3Var.f(svb.M8)));
            }
            canvas.drawCircle(M, M2, ul.M(11.0f), paint);
            canvas.drawCircle(M, M2, ul.M(9.0f), paint2);
            if (i2 == 0) {
                i = svb.s8;
            } else {
                i = svb.M8;
            }
            int f4 = mk3Var.f(i);
            if (f4 != mk3Var.e) {
                mk3Var.e = f4;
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
        mk3 mk3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            mk3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(mk3Var.O / mk3Var.C0, 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = ul.M(26.33f);
        return ul.T1(ul.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.c0.d0) + (ul.T1(ul.M(48.0f), M, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            mk3 mk3Var = this.c0;
            ni3 ni3Var = mk3Var.r;
            if (parent == ni3Var) {
                ni3Var.invalidate();
            } else {
                mk3Var.invalidate();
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
        sw0 sw0Var = this.e;
        if (sw0Var != null) {
            sw0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = ul.M(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(81.0f), 1073741824));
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
                    TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
                    this.f = X1;
                    this.h = null;
                    user = X1;
                } else {
                    TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    uc0 uc0Var = this.w;
                    uc0Var.o(user);
                    imageReceiver.U(user, uc0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        jeb jebVar = this.P;
        if (z && jebVar.H == null) {
            jebVar.H = new z51(this, 1.5f, 5.0f);
        }
        z51 z51Var = jebVar.H;
        if (z51Var != null) {
            z51Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            mk3 mk3Var = this.c0;
            ni3 ni3Var = mk3Var.r;
            if (parent == ni3Var) {
                ni3Var.invalidate();
            }
            mk3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
