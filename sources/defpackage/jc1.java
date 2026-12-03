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
public final class jc1 extends nw3 {
    public um0 d0;
    public gm0 e0;
    public final rtb f0;
    public final qm0 g0;
    public final pc1 h0;

    public jc1(pc1 pc1Var, Context context, osa osaVar, int i, w73 w73Var, rtb rtbVar, qm0 qm0Var) {
        super(context, osaVar, null, i, true, w73Var);
        this.h0 = pc1Var;
        this.f0 = rtbVar;
        this.g0 = qm0Var;
    }

    @Override
    public final void C() {
        this.h0.M.a();
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pc1 pc1Var = this.h0;
        if ((pc1Var instanceof yc1) && ((yc1) pc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
        if (emojiView != null) {
            pc1 pc1Var = this.h0;
            if (pc1Var.getEditTextStyle() == 2 || pc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (pc1Var instanceof tc1) {
                    emojiView.setPadding(0, 0, 0, ol.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new fj((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, hw3 hw3Var) {
        float V1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        hw3 hw3Var2 = hw3Var;
        pc1 pc1Var = this.h0;
        ojb ojbVar = pc1Var.d;
        RectF rectF = pc1Var.z0;
        rectF.set(0.0f, 0.0f, hw3Var2.getWidth(), ol.M(29.0f) + hw3Var2.getHeight());
        int i3 = 0;
        if (pc1Var.h0 != null) {
            if (this.e0 == null) {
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
                gm0 c = pc1Var.h0.c(hw3Var2, null, false);
                c.q(h0e.i(this.f0));
                this.e0 = c;
                c.u(ol.M(29.0f), ol.M(29.0f), i, i2, true);
                gm0 gm0Var = this.e0;
                gm0Var.U = true;
                gm0Var.v(ol.M(32.0f));
                gm0 gm0Var2 = this.e0;
                gm0Var2.S.g = 0.4f;
                gm0Var2.o();
            }
            Rect rect = ol.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
        } else if (pc1Var.g()) {
            um0 um0Var = this.d0;
            if (um0Var == null) {
                um0Var = new um0(this.g0, hw3Var2, 7, false);
                this.d0 = um0Var;
            }
            pc1Var.h(um0Var, canvas, pc1Var.z0, ol.M(29.0f), false, 0.0f, -hw3Var2.getY(), false);
            ojbVar.m = ol.M(29.0f);
            ojbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, ol.M(29.0f) + ((int) rectF.bottom));
            ojbVar.draw(canvas);
        } else {
            Paint paint = pc1Var.e;
            FrameLayout frameLayout = pc1Var.K;
            if (pc1Var.o0 > 0.0f && pc1Var.u0 != null && pc1Var.s0 != null && (bitmap = pc1Var.r0) != null && !bitmap.isRecycled()) {
                pc1Var.t0.reset();
                pc1Var.t0.postScale(frameLayout.getWidth() / pc1Var.r0.getWidth(), frameLayout.getHeight() / pc1Var.r0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                hw3 hw3Var3 = hw3Var2;
                while (i3 < 8 && hw3Var3 != null) {
                    f += hw3Var3.getX();
                    f2 += hw3Var3.getY();
                    ViewParent parent = hw3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    hw3Var3 = r1;
                }
                pc1Var.t0.postTranslate(-f, -f2);
                pc1Var.s0.setLocalMatrix(pc1Var.t0);
                pc1Var.u0.setAlpha((int) (pc1Var.o0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, pc1Var.u0);
            }
            if (pc1Var.u0 == null) {
                V1 = 128.0f;
            } else {
                V1 = ol.V1(pc1Var.o0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) V1);
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
        }
    }

    @Override
    public final void r() {
        this.h0.M.a();
    }

    @Override
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override
    public final boolean w(int i) {
        pc1 pc1Var = this.h0;
        jc1 jc1Var = pc1Var.f;
        ObjectAnimator objectAnimator = pc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == pc1Var.c0) {
            return false;
        }
        pc1Var.invalidate();
        if (pc1Var.a0) {
            pc1Var.a0 = false;
            if (pc1Var.b0 != i) {
                ObjectAnimator objectAnimator2 = pc1Var.g0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != pc1Var.c0) {
                    ObjectAnimator objectAnimator3 = pc1Var.g0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    jc1Var.getEditText().setScrollY(pc1Var.b0);
                    zv3 editText = jc1Var.getEditText();
                    int i2 = pc1Var.b0;
                    pc1Var.c0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    pc1Var.g0 = ofInt;
                    ofInt.setDuration(240L);
                    pc1Var.g0.setInterpolator(j63.h);
                    pc1Var.g0.addListener(new z81(this, (byte) 2));
                    pc1Var.g0.start();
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
        this.h0.M.e = true;
    }
}
