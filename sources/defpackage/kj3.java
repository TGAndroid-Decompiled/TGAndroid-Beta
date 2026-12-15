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
public final class kj3 extends FrameLayout {
    public vva E;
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
    public final ogb P;
    public float Q;
    public float R;
    public ib9 S;
    public dj3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final gn b0;
    public boolean c;
    public final dl3 c0;
    public boolean d;
    public ww0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final ad0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final ad0 w;
    public boolean x;
    public final FrameLayout y;

    public kj3(dl3 dl3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = dl3Var;
        this.n = new ad0((yxb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new ad0((yxb) null);
        this.x = true;
        ogb ogbVar = new ogb(null, true);
        this.P = ogbVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new gn(this, 0L, 350L, f73.h);
        if (dl3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        ogbVar.o = z;
        ogbVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, h3f.c(-2.0f, -1));
        imageReceiver.q0(bm.M(48.0f) / 2);
        imageReceiver2.q0(bm.M(48.0f) / 2);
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
        vva vvaVar = new vva(getContext());
        this.E = vvaVar;
        vvaVar.setTypeface(bm.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        vva vvaVar2 = this.E;
        textColor = this.c0.getTextColor();
        vvaVar2.setTextColor(textColor);
        rv7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, h3f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(bm.M(48.0f) / 2);
        this.s.q0(bm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        dl3 dl3Var = this.c0;
        Paint paint = dl3Var.I;
        int i2 = dl3Var.b;
        Paint paint2 = dl3Var.H;
        bgb bgbVar = dl3Var.s;
        Drawable drawable = dl3Var.c;
        if (this.G && !bgbVar.J(this.F) && Utilities.x(bgbVar.E(this.F))) {
            float M = f + bm.M(16.0f);
            float M2 = f2 + bm.M(16.0f);
            paint2.setColor(cyb.p1(f3, dl3Var.f(cyb.Ql)));
            if (i2 == 0) {
                paint.setColor(cyb.p1(f3, dl3Var.f(cyb.m8)));
            } else {
                paint.setColor(cyb.p1(f3, dl3Var.f(cyb.G8)));
            }
            canvas.drawCircle(M, M2, bm.M(11.0f), paint);
            canvas.drawCircle(M, M2, bm.M(9.0f), paint2);
            if (i2 == 0) {
                i = cyb.m8;
            } else {
                i = cyb.G8;
            }
            int f4 = dl3Var.f(i);
            if (f4 != dl3Var.e) {
                dl3Var.e = f4;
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
        dl3 dl3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            dl3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(dl3Var.O / dl3Var.C0, 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = bm.M(26.33f);
        return bm.U1(bm.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.c0.d0) + (bm.U1(bm.M(48.0f), M, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            dl3 dl3Var = this.c0;
            fj3 fj3Var = dl3Var.r;
            if (parent == fj3Var) {
                fj3Var.invalidate();
            } else {
                dl3Var.invalidate();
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
        ww0 ww0Var = this.e;
        if (ww0Var != null) {
            ww0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = bm.M(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(81.0f), 1073741824));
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
                    TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(j));
                    this.f = X1;
                    this.h = null;
                    user = X1;
                } else {
                    TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    ad0 ad0Var = this.w;
                    ad0Var.o(user);
                    imageReceiver.U(user, ad0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        ogb ogbVar = this.P;
        if (z && ogbVar.H == null) {
            ogbVar.H = new e61(this, 1.5f, 5.0f);
        }
        e61 e61Var = ogbVar.H;
        if (e61Var != null) {
            e61Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            dl3 dl3Var = this.c0;
            fj3 fj3Var = dl3Var.r;
            if (parent == fj3Var) {
                fj3Var.invalidate();
            }
            dl3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
