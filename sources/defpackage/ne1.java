package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
public final class ne1 extends g14 {
    public xo0 g0;
    public io0 h0;
    public final h8c i0;
    public final to0 j0;
    public final te1 k0;

    public ne1(te1 te1Var, Context context, i6b i6bVar, int i, cb3 cb3Var, h8c h8cVar, to0 to0Var) {
        super(context, i6bVar, null, i, true, cb3Var);
        this.k0 = te1Var;
        this.i0 = h8cVar;
        this.j0 = to0Var;
    }

    @Override
    public final void C() {
        this.k0.P.a();
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        te1 te1Var = this.k0;
        if ((te1Var instanceof df1) && ((df1) te1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        p94 emojiView = getEmojiView();
        if (emojiView != null) {
            te1 te1Var = this.k0;
            if (te1Var.getEditTextStyle() == 2 || te1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (te1Var instanceof xe1) {
                    emojiView.setPadding(0, 0, 0, cn.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new tk((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, b14 b14Var) {
        float Y1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        b14 b14Var2 = b14Var;
        te1 te1Var = this.k0;
        sxb sxbVar = te1Var.d;
        RectF rectF = te1Var.C0;
        rectF.set(0.0f, 0.0f, b14Var2.getWidth(), cn.M(29.0f) + b14Var2.getHeight());
        int i3 = 0;
        if (te1Var.k0 != null) {
            if (this.h0 == null) {
                if (Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = getRootWindowInsets()) != null) {
                    RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                    RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                    if (roundedCorner == null) {
                        i2 = 0;
                    } else {
                        i2 = roundedCorner.getRadius();
                    }
                    if (roundedCorner2 == null) {
                        i = 0;
                    } else {
                        i = roundedCorner2.getRadius();
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                io0 c = te1Var.k0.c(b14Var2, null, false);
                c.q(fie.i(this.i0));
                this.h0 = c;
                c.u(cn.M(29.0f), cn.M(29.0f), i, i2, true);
                io0 io0Var = this.h0;
                io0Var.X = true;
                io0Var.v(cn.M(32.0f));
                io0 io0Var2 = this.h0;
                io0Var2.V.g = 0.4f;
                io0Var2.o();
            }
            Rect rect = cn.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
        } else if (te1Var.g()) {
            xo0 xo0Var = this.g0;
            if (xo0Var == null) {
                xo0Var = new xo0(this.j0, b14Var2, 7, false);
                this.g0 = xo0Var;
            }
            te1Var.h(xo0Var, canvas, te1Var.C0, cn.M(29.0f), false, 0.0f, -b14Var2.getY(), false);
            sxbVar.m = cn.M(29.0f);
            sxbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, cn.M(29.0f) + ((int) rectF.bottom));
            sxbVar.draw(canvas);
        } else {
            Paint paint = te1Var.e;
            FrameLayout frameLayout = te1Var.N;
            if (te1Var.r0 > 0.0f && te1Var.x0 != null && te1Var.v0 != null && (bitmap = te1Var.u0) != null && !bitmap.isRecycled()) {
                te1Var.w0.reset();
                te1Var.w0.postScale(frameLayout.getWidth() / te1Var.u0.getWidth(), frameLayout.getHeight() / te1Var.u0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                b14 b14Var3 = b14Var2;
                while (i3 < 8 && b14Var3 != null) {
                    f += b14Var3.getX();
                    f2 += b14Var3.getY();
                    ViewParent parent = b14Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    b14Var3 = r1;
                }
                te1Var.w0.postTranslate(-f, -f2);
                te1Var.v0.setLocalMatrix(te1Var.w0);
                te1Var.x0.setAlpha((int) (te1Var.r0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, te1Var.x0);
            }
            if (te1Var.x0 == null) {
                Y1 = 128.0f;
            } else {
                Y1 = cn.Y1(te1Var.r0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) Y1);
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
        }
    }

    @Override
    public final void r() {
        this.k0.P.a();
    }

    @Override
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override
    public final boolean w(int i) {
        te1 te1Var = this.k0;
        ne1 ne1Var = te1Var.f;
        ObjectAnimator objectAnimator = te1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == te1Var.f0) {
            return false;
        }
        te1Var.invalidate();
        if (te1Var.d0) {
            te1Var.d0 = false;
            if (te1Var.e0 != i) {
                ObjectAnimator objectAnimator2 = te1Var.j0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != te1Var.f0) {
                    ObjectAnimator objectAnimator3 = te1Var.j0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    ne1Var.getEditText().setScrollY(te1Var.e0);
                    t04 editText = ne1Var.getEditText();
                    int i2 = te1Var.e0;
                    te1Var.f0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    te1Var.j0 = ofInt;
                    ofInt.setDuration(240L);
                    te1Var.j0.setInterpolator(m93.h);
                    te1Var.j0.addListener(new q01(this, (byte) 4));
                    te1Var.j0.start();
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void x() {
        this.k0.P.e = true;
    }
}
