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
public final class ad1 extends ay3 {
    public xn0 g0;
    public in0 h0;
    public final ule i0;
    public final tn0 j0;
    public final fd1 k0;

    public ad1(fd1 fd1Var, Context context, uwa uwaVar, int i, y73 y73Var, ule uleVar, tn0 tn0Var) {
        super(context, uwaVar, null, i, true, y73Var);
        this.k0 = fd1Var;
        this.i0 = uleVar;
        this.j0 = tn0Var;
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
        fd1 fd1Var = this.k0;
        if ((fd1Var instanceof pd1) && ((pd1) fd1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        u54 emojiView = getEmojiView();
        if (emojiView != null) {
            fd1 fd1Var = this.k0;
            if (fd1Var.getEditTextStyle() == 2 || fd1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (fd1Var instanceof jd1) {
                    emojiView.setPadding(0, 0, 0, nm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new hk((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, vx3 vx3Var) {
        float Y1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        vx3 vx3Var2 = vx3Var;
        fd1 fd1Var = this.k0;
        xnb xnbVar = fd1Var.d;
        RectF rectF = fd1Var.C0;
        rectF.set(0.0f, 0.0f, vx3Var2.getWidth(), nm.M(29.0f) + vx3Var2.getHeight());
        int i3 = 0;
        if (fd1Var.k0 != null) {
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
                in0 c = fd1Var.k0.c(vx3Var2, null, false);
                c.q(awg.i(this.i0));
                this.h0 = c;
                c.u(nm.M(29.0f), nm.M(29.0f), i, i2, true);
                in0 in0Var = this.h0;
                in0Var.X = true;
                in0Var.v(nm.M(32.0f));
                in0 in0Var2 = this.h0;
                in0Var2.V.g = 0.4f;
                in0Var2.o();
            }
            Rect rect = nm.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
        } else if (fd1Var.g()) {
            xn0 xn0Var = this.g0;
            if (xn0Var == null) {
                xn0Var = new xn0(this.j0, vx3Var2, 7, false);
                this.g0 = xn0Var;
            }
            fd1Var.h(xn0Var, canvas, fd1Var.C0, nm.M(29.0f), false, 0.0f, -vx3Var2.getY(), false);
            xnbVar.m = nm.M(29.0f);
            xnbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, nm.M(29.0f) + ((int) rectF.bottom));
            xnbVar.draw(canvas);
        } else {
            Paint paint = fd1Var.e;
            FrameLayout frameLayout = fd1Var.N;
            if (fd1Var.r0 > 0.0f && fd1Var.x0 != null && fd1Var.v0 != null && (bitmap = fd1Var.u0) != null && !bitmap.isRecycled()) {
                fd1Var.w0.reset();
                fd1Var.w0.postScale(frameLayout.getWidth() / fd1Var.u0.getWidth(), frameLayout.getHeight() / fd1Var.u0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                vx3 vx3Var3 = vx3Var2;
                while (i3 < 8 && vx3Var3 != null) {
                    f += vx3Var3.getX();
                    f2 += vx3Var3.getY();
                    ViewParent parent = vx3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    vx3Var3 = r1;
                }
                fd1Var.w0.postTranslate(-f, -f2);
                fd1Var.v0.setLocalMatrix(fd1Var.w0);
                fd1Var.x0.setAlpha((int) (fd1Var.r0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, fd1Var.x0);
            }
            if (fd1Var.x0 == null) {
                Y1 = 128.0f;
            } else {
                Y1 = nm.Y1(fd1Var.r0, 128, 153) * 0.95f;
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
        fd1 fd1Var = this.k0;
        ad1 ad1Var = fd1Var.f;
        ObjectAnimator objectAnimator = fd1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == fd1Var.f0) {
            return false;
        }
        fd1Var.invalidate();
        if (fd1Var.d0) {
            fd1Var.d0 = false;
            if (fd1Var.e0 != i) {
                ObjectAnimator objectAnimator2 = fd1Var.j0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != fd1Var.f0) {
                    ObjectAnimator objectAnimator3 = fd1Var.j0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    ad1Var.getEditText().setScrollY(fd1Var.e0);
                    ox3 editText = ad1Var.getEditText();
                    int i2 = fd1Var.e0;
                    fd1Var.f0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    fd1Var.j0 = ofInt;
                    ofInt.setDuration(240L);
                    fd1Var.j0.setInterpolator(i63.h);
                    fd1Var.j0.addListener(new sz0(this, (byte) 3));
                    fd1Var.j0.start();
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
