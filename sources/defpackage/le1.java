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
public final class le1 extends e14 {
    public wo0 g0;
    public ho0 h0;
    public final z6c i0;
    public final so0 j0;
    public final re1 k0;

    public le1(re1 re1Var, Context context, j5b j5bVar, int i, ab3 ab3Var, z6c z6cVar, so0 so0Var) {
        super(context, j5bVar, null, i, true, ab3Var);
        this.k0 = re1Var;
        this.i0 = z6cVar;
        this.j0 = so0Var;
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
        re1 re1Var = this.k0;
        if ((re1Var instanceof bf1) && ((bf1) re1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        n94 emojiView = getEmojiView();
        if (emojiView != null) {
            re1 re1Var = this.k0;
            if (re1Var.getEditTextStyle() == 2 || re1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (re1Var instanceof ve1) {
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
    public final void h(Canvas canvas, z04 z04Var) {
        float Y1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        z04 z04Var2 = z04Var;
        re1 re1Var = this.k0;
        uwb uwbVar = re1Var.d;
        RectF rectF = re1Var.C0;
        rectF.set(0.0f, 0.0f, z04Var2.getWidth(), cn.M(29.0f) + z04Var2.getHeight());
        int i3 = 0;
        if (re1Var.k0 != null) {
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
                ho0 c = re1Var.k0.c(z04Var2, null, false);
                c.q(che.i(this.i0));
                this.h0 = c;
                c.u(cn.M(29.0f), cn.M(29.0f), i, i2, true);
                ho0 ho0Var = this.h0;
                ho0Var.X = true;
                ho0Var.v(cn.M(32.0f));
                ho0 ho0Var2 = this.h0;
                ho0Var2.V.g = 0.4f;
                ho0Var2.o();
            }
            Rect rect = cn.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
        } else if (re1Var.g()) {
            wo0 wo0Var = this.g0;
            if (wo0Var == null) {
                wo0Var = new wo0(this.j0, z04Var2, 7, false);
                this.g0 = wo0Var;
            }
            re1Var.h(wo0Var, canvas, re1Var.C0, cn.M(29.0f), false, 0.0f, -z04Var2.getY(), false);
            uwbVar.m = cn.M(29.0f);
            uwbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, cn.M(29.0f) + ((int) rectF.bottom));
            uwbVar.draw(canvas);
        } else {
            Paint paint = re1Var.e;
            FrameLayout frameLayout = re1Var.N;
            if (re1Var.r0 > 0.0f && re1Var.x0 != null && re1Var.v0 != null && (bitmap = re1Var.u0) != null && !bitmap.isRecycled()) {
                re1Var.w0.reset();
                re1Var.w0.postScale(frameLayout.getWidth() / re1Var.u0.getWidth(), frameLayout.getHeight() / re1Var.u0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                z04 z04Var3 = z04Var2;
                while (i3 < 8 && z04Var3 != null) {
                    f += z04Var3.getX();
                    f2 += z04Var3.getY();
                    ViewParent parent = z04Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    z04Var3 = r1;
                }
                re1Var.w0.postTranslate(-f, -f2);
                re1Var.v0.setLocalMatrix(re1Var.w0);
                re1Var.x0.setAlpha((int) (re1Var.r0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, re1Var.x0);
            }
            if (re1Var.x0 == null) {
                Y1 = 128.0f;
            } else {
                Y1 = cn.Y1(re1Var.r0, 128, 153) * 0.95f;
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
        re1 re1Var = this.k0;
        le1 le1Var = re1Var.f;
        ObjectAnimator objectAnimator = re1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == re1Var.f0) {
            return false;
        }
        re1Var.invalidate();
        if (re1Var.d0) {
            re1Var.d0 = false;
            if (re1Var.e0 != i) {
                ObjectAnimator objectAnimator2 = re1Var.j0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != re1Var.f0) {
                    ObjectAnimator objectAnimator3 = re1Var.j0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    le1Var.getEditText().setScrollY(re1Var.e0);
                    r04 editText = le1Var.getEditText();
                    int i2 = re1Var.e0;
                    re1Var.f0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    re1Var.j0 = ofInt;
                    ofInt.setDuration(240L);
                    re1Var.j0.setInterpolator(k93.h);
                    re1Var.j0.addListener(new p01(this, (byte) 4));
                    re1Var.j0.start();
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
