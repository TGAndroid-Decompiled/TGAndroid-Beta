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
public final class mb1 extends vu3 {
    public xl0 W;
    public jl0 a0;
    public final trb b0;
    public final tl0 c0;
    public final sb1 d0;

    public mb1(sb1 sb1Var, Context context, rqa rqaVar, int i, j63 j63Var, trb trbVar, tl0 tl0Var) {
        super(context, rqaVar, null, i, true, j63Var);
        this.d0 = sb1Var;
        this.b0 = trbVar;
        this.c0 = tl0Var;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sb1 sb1Var = this.d0;
        if ((sb1Var instanceof bc1) && ((bc1) sb1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void f() {
        super.f();
        a34 emojiView = getEmojiView();
        if (emojiView != null) {
            sb1 sb1Var = this.d0;
            if (sb1Var.getEditTextStyle() == 2 || sb1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (sb1Var instanceof wb1) {
                    emojiView.setPadding(0, 0, 0, hl.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new yi((byte) 1));
        }
    }

    @Override
    public final void g(Canvas canvas, ru3 ru3Var) {
        float V1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        ru3 ru3Var2 = ru3Var;
        sb1 sb1Var = this.d0;
        qhb qhbVar = sb1Var.d;
        RectF rectF = sb1Var.z0;
        rectF.set(0.0f, 0.0f, ru3Var2.getWidth(), hl.M(29.0f) + ru3Var2.getHeight());
        int i3 = 0;
        if (sb1Var.h0 != null) {
            if (this.a0 == null) {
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
                jl0 c = sb1Var.h0.c(ru3Var2, null, false);
                c.q(cyd.i(this.b0));
                this.a0 = c;
                c.u(hl.M(29.0f), hl.M(29.0f), i, i2, true);
                jl0 jl0Var = this.a0;
                jl0Var.U = true;
                jl0Var.v(hl.M(32.0f));
                jl0 jl0Var2 = this.a0;
                jl0Var2.S.g = 0.4f;
                jl0Var2.o();
            }
            Rect rect = hl.Q;
            rectF.round(rect);
            this.a0.setBounds(rect);
            this.a0.draw(canvas);
        } else if (sb1Var.g()) {
            xl0 xl0Var = this.W;
            if (xl0Var == null) {
                xl0Var = new xl0(this.c0, ru3Var2, 7, false);
                this.W = xl0Var;
            }
            sb1Var.h(xl0Var, canvas, sb1Var.z0, hl.M(29.0f), false, 0.0f, -ru3Var2.getY(), false);
            qhbVar.m = hl.M(29.0f);
            qhbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, hl.M(29.0f) + ((int) rectF.bottom));
            qhbVar.draw(canvas);
        } else {
            Paint paint = sb1Var.e;
            FrameLayout frameLayout = sb1Var.K;
            if (sb1Var.o0 > 0.0f && sb1Var.u0 != null && sb1Var.s0 != null && (bitmap = sb1Var.r0) != null && !bitmap.isRecycled()) {
                sb1Var.t0.reset();
                sb1Var.t0.postScale(frameLayout.getWidth() / sb1Var.r0.getWidth(), frameLayout.getHeight() / sb1Var.r0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                ru3 ru3Var3 = ru3Var2;
                while (i3 < 8 && ru3Var3 != null) {
                    f += ru3Var3.getX();
                    f2 += ru3Var3.getY();
                    ViewParent parent = ru3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    ru3Var3 = r1;
                }
                sb1Var.t0.postTranslate(-f, -f2);
                sb1Var.s0.setLocalMatrix(sb1Var.t0);
                sb1Var.u0.setAlpha((int) (sb1Var.o0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, sb1Var.u0);
            }
            if (sb1Var.u0 == null) {
                V1 = 128.0f;
            } else {
                V1 = hl.V1(sb1Var.o0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) V1);
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
        }
    }

    @Override
    public final void p() {
        this.d0.M.a();
    }

    @Override
    public final void q(int i, int i2) {
        this.d0.s(i, i2);
    }

    @Override
    public final boolean t(int i) {
        sb1 sb1Var = this.d0;
        mb1 mb1Var = sb1Var.f;
        ObjectAnimator objectAnimator = sb1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == sb1Var.c0) {
            return false;
        }
        sb1Var.invalidate();
        if (sb1Var.a0) {
            sb1Var.a0 = false;
            if (sb1Var.b0 != i) {
                ObjectAnimator objectAnimator2 = sb1Var.g0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != sb1Var.c0) {
                    ObjectAnimator objectAnimator3 = sb1Var.g0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    mb1Var.getEditText().setScrollY(sb1Var.b0);
                    lu3 editText = mb1Var.getEditText();
                    int i2 = sb1Var.b0;
                    sb1Var.c0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    sb1Var.g0 = ofInt;
                    ofInt.setDuration(240L);
                    sb1Var.g0.setInterpolator(v43.h);
                    sb1Var.g0.addListener(new lb1(this, (byte) 0));
                    sb1Var.g0.start();
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void u() {
        this.d0.M.e = true;
    }

    @Override
    public final void y() {
        this.d0.M.a();
    }
}
