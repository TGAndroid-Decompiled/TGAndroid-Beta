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
public final class ah3 extends FrameLayout {
    public xpa E;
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
    public final mab P;
    public float Q;
    public float R;
    public u59 S;
    public tg3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final mm b0;
    public boolean c;
    public final ui3 c0;
    public boolean d;
    public pv0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final rb0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final rb0 w;
    public boolean x;
    public final FrameLayout y;

    public ah3(ui3 ui3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = ui3Var;
        this.n = new rb0((trb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new rb0((trb) null);
        this.x = true;
        mab mabVar = new mab(null, true);
        this.P = mabVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new mm(this, 0L, 350L, v43.h);
        if (ui3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        mabVar.o = z;
        mabVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, rwe.c(-2.0f, -1));
        imageReceiver.q0(hl.M(48.0f) / 2);
        imageReceiver2.q0(hl.M(48.0f) / 2);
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
        xpa xpaVar = new xpa(getContext());
        this.E = xpaVar;
        xpaVar.setTypeface(hl.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        xpa xpaVar2 = this.E;
        textColor = this.c0.getTextColor();
        xpaVar2.setTextColor(textColor);
        lq7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, rwe.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(hl.M(48.0f) / 2);
        this.s.q0(hl.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        ui3 ui3Var = this.c0;
        Paint paint = ui3Var.I;
        int i2 = ui3Var.b;
        Paint paint2 = ui3Var.H;
        z9b z9bVar = ui3Var.s;
        Drawable drawable = ui3Var.c;
        if (this.G && !z9bVar.J(this.F) && Utilities.x(z9bVar.E(this.F))) {
            float M = f + hl.M(16.0f);
            float M2 = f2 + hl.M(16.0f);
            paint2.setColor(xrb.p1(f3, ui3Var.f(xrb.Yl)));
            if (i2 == 0) {
                paint.setColor(xrb.p1(f3, ui3Var.f(xrb.s8)));
            } else {
                paint.setColor(xrb.p1(f3, ui3Var.f(xrb.M8)));
            }
            canvas.drawCircle(M, M2, hl.M(11.0f), paint);
            canvas.drawCircle(M, M2, hl.M(9.0f), paint2);
            if (i2 == 0) {
                i = xrb.s8;
            } else {
                i = xrb.M8;
            }
            int f4 = ui3Var.f(i);
            if (f4 != ui3Var.e) {
                ui3Var.e = f4;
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
        ui3 ui3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            ui3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(ui3Var.O / ui3Var.C0, 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = hl.M(26.33f);
        return hl.S1(hl.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.c0.d0) + (hl.S1(hl.M(48.0f), M, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            ui3 ui3Var = this.c0;
            vg3 vg3Var = ui3Var.r;
            if (parent == vg3Var) {
                vg3Var.invalidate();
            } else {
                ui3Var.invalidate();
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
        pv0 pv0Var = this.e;
        if (pv0Var != null) {
            pv0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = hl.M(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(81.0f), 1073741824));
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
                    TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
                    this.f = X1;
                    this.h = null;
                    user = X1;
                } else {
                    TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    rb0 rb0Var = this.w;
                    rb0Var.o(user);
                    imageReceiver.U(user, rb0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        mab mabVar = this.P;
        if (z && mabVar.H == null) {
            mabVar.H = new w41(this, 1.5f, 5.0f);
        }
        w41 w41Var = mabVar.H;
        if (w41Var != null) {
            w41Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            ui3 ui3Var = this.c0;
            vg3 vg3Var = ui3Var.r;
            if (parent == vg3Var) {
                vg3Var.invalidate();
            }
            ui3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
