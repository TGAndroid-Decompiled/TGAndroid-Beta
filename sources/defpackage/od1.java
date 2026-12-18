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
public final class od1 extends yz3 {
    public xn0 g0;
    public hn0 h0;
    public final f6c i0;
    public final tn0 j0;
    public final ud1 k0;

    public od1(ud1 ud1Var, Context context, l4b l4bVar, int i, y93 y93Var, f6c f6cVar, tn0 tn0Var) {
        super(context, l4bVar, null, i, true, y93Var);
        this.k0 = ud1Var;
        this.i0 = f6cVar;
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
        ud1 ud1Var = this.k0;
        if ((ud1Var instanceof de1) && ((de1) ud1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        i84 emojiView = getEmojiView();
        if (emojiView != null) {
            ud1 ud1Var = this.k0;
            if (ud1Var.getEditTextStyle() == 2 || ud1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (ud1Var instanceof yd1) {
                    emojiView.setPadding(0, 0, 0, cm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new tj((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, tz3 tz3Var) {
        float X1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        tz3 tz3Var2 = tz3Var;
        ud1 ud1Var = this.k0;
        rvb rvbVar = ud1Var.d;
        RectF rectF = ud1Var.C0;
        rectF.set(0.0f, 0.0f, tz3Var2.getWidth(), cm.M(29.0f) + tz3Var2.getHeight());
        int i3 = 0;
        if (ud1Var.k0 != null) {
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
                hn0 c = ud1Var.k0.c(tz3Var2, null, false);
                c.q(pfe.i(this.i0));
                this.h0 = c;
                c.u(cm.M(29.0f), cm.M(29.0f), i, i2, true);
                hn0 hn0Var = this.h0;
                hn0Var.Y = true;
                hn0Var.v(cm.M(32.0f));
                hn0 hn0Var2 = this.h0;
                hn0Var2.W.g = 0.4f;
                hn0Var2.o();
            }
            Rect rect = cm.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
        } else if (ud1Var.g()) {
            xn0 xn0Var = this.g0;
            if (xn0Var == null) {
                xn0Var = new xn0(this.j0, tz3Var2, 7, false);
                this.g0 = xn0Var;
            }
            ud1Var.h(xn0Var, canvas, ud1Var.C0, cm.M(29.0f), false, 0.0f, -tz3Var2.getY(), false);
            rvbVar.m = cm.M(29.0f);
            rvbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, cm.M(29.0f) + ((int) rectF.bottom));
            rvbVar.draw(canvas);
        } else {
            Paint paint = ud1Var.e;
            FrameLayout frameLayout = ud1Var.N;
            if (ud1Var.r0 > 0.0f && ud1Var.x0 != null && ud1Var.v0 != null && (bitmap = ud1Var.u0) != null && !bitmap.isRecycled()) {
                ud1Var.w0.reset();
                ud1Var.w0.postScale(frameLayout.getWidth() / ud1Var.u0.getWidth(), frameLayout.getHeight() / ud1Var.u0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                tz3 tz3Var3 = tz3Var2;
                while (i3 < 8 && tz3Var3 != null) {
                    f += tz3Var3.getX();
                    f2 += tz3Var3.getY();
                    ViewParent parent = tz3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    tz3Var3 = r1;
                }
                ud1Var.w0.postTranslate(-f, -f2);
                ud1Var.v0.setLocalMatrix(ud1Var.w0);
                ud1Var.x0.setAlpha((int) (ud1Var.r0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, ud1Var.x0);
            }
            if (ud1Var.x0 == null) {
                X1 = 128.0f;
            } else {
                X1 = cm.X1(ud1Var.r0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) X1);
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
        ud1 ud1Var = this.k0;
        od1 od1Var = ud1Var.f;
        ObjectAnimator objectAnimator = ud1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == ud1Var.f0) {
            return false;
        }
        ud1Var.invalidate();
        if (ud1Var.d0) {
            ud1Var.d0 = false;
            if (ud1Var.e0 != i) {
                ObjectAnimator objectAnimator2 = ud1Var.j0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != ud1Var.f0) {
                    ObjectAnimator objectAnimator3 = ud1Var.j0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    od1Var.getEditText().setScrollY(ud1Var.e0);
                    lz3 editText = od1Var.getEditText();
                    int i2 = ud1Var.e0;
                    ud1Var.f0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    ud1Var.j0 = ofInt;
                    ofInt.setDuration(240L);
                    ud1Var.j0.setInterpolator(i83.h);
                    ud1Var.j0.addListener(new fa1(this, (byte) 2));
                    ud1Var.j0.start();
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
