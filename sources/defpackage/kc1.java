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
public final class kc1 extends pw3 {
    public vm0 d0;
    public hm0 e0;
    public final hvb f0;
    public final rm0 g0;
    public final qc1 h0;

    public kc1(qc1 qc1Var, Context context, bua buaVar, int i, w73 w73Var, hvb hvbVar, rm0 rm0Var) {
        super(context, buaVar, null, i, true, w73Var);
        this.h0 = qc1Var;
        this.f0 = hvbVar;
        this.g0 = rm0Var;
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
        qc1 qc1Var = this.h0;
        if ((qc1Var instanceof zc1) && ((zc1) qc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        if (emojiView != null) {
            qc1 qc1Var = this.h0;
            if (qc1Var.getEditTextStyle() == 2 || qc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (qc1Var instanceof uc1) {
                    emojiView.setPadding(0, 0, 0, pl.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new gj((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, jw3 jw3Var) {
        float W1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        jw3 jw3Var2 = jw3Var;
        qc1 qc1Var = this.h0;
        clb clbVar = qc1Var.d;
        RectF rectF = qc1Var.z0;
        rectF.set(0.0f, 0.0f, jw3Var2.getWidth(), pl.M(29.0f) + jw3Var2.getHeight());
        int i3 = 0;
        if (qc1Var.h0 != null) {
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
                hm0 c = qc1Var.h0.c(jw3Var2, null, false);
                c.q(x1e.i(this.f0));
                this.e0 = c;
                c.u(pl.M(29.0f), pl.M(29.0f), i, i2, true);
                hm0 hm0Var = this.e0;
                hm0Var.U = true;
                hm0Var.v(pl.M(32.0f));
                hm0 hm0Var2 = this.e0;
                hm0Var2.S.g = 0.4f;
                hm0Var2.o();
            }
            Rect rect = pl.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
        } else if (qc1Var.g()) {
            vm0 vm0Var = this.d0;
            if (vm0Var == null) {
                vm0Var = new vm0(this.g0, jw3Var2, 7, false);
                this.d0 = vm0Var;
            }
            qc1Var.h(vm0Var, canvas, qc1Var.z0, pl.M(29.0f), false, 0.0f, -jw3Var2.getY(), false);
            clbVar.m = pl.M(29.0f);
            clbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, pl.M(29.0f) + ((int) rectF.bottom));
            clbVar.draw(canvas);
        } else {
            Paint paint = qc1Var.e;
            FrameLayout frameLayout = qc1Var.K;
            if (qc1Var.o0 > 0.0f && qc1Var.u0 != null && qc1Var.s0 != null && (bitmap = qc1Var.r0) != null && !bitmap.isRecycled()) {
                qc1Var.t0.reset();
                qc1Var.t0.postScale(frameLayout.getWidth() / qc1Var.r0.getWidth(), frameLayout.getHeight() / qc1Var.r0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                jw3 jw3Var3 = jw3Var2;
                while (i3 < 8 && jw3Var3 != null) {
                    f += jw3Var3.getX();
                    f2 += jw3Var3.getY();
                    ViewParent parent = jw3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    jw3Var3 = r1;
                }
                qc1Var.t0.postTranslate(-f, -f2);
                qc1Var.s0.setLocalMatrix(qc1Var.t0);
                qc1Var.u0.setAlpha((int) (qc1Var.o0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, qc1Var.u0);
            }
            if (qc1Var.u0 == null) {
                W1 = 128.0f;
            } else {
                W1 = pl.W1(qc1Var.o0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) W1);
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
        qc1 qc1Var = this.h0;
        kc1 kc1Var = qc1Var.f;
        ObjectAnimator objectAnimator = qc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == qc1Var.c0) {
            return false;
        }
        qc1Var.invalidate();
        if (qc1Var.a0) {
            qc1Var.a0 = false;
            if (qc1Var.b0 != i) {
                ObjectAnimator objectAnimator2 = qc1Var.g0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != qc1Var.c0) {
                    ObjectAnimator objectAnimator3 = qc1Var.g0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    kc1Var.getEditText().setScrollY(qc1Var.b0);
                    bw3 editText = kc1Var.getEditText();
                    int i2 = qc1Var.b0;
                    qc1Var.c0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    qc1Var.g0 = ofInt;
                    ofInt.setDuration(240L);
                    qc1Var.g0.setInterpolator(j63.h);
                    qc1Var.g0.addListener(new a91(this, (byte) 2));
                    qc1Var.g0.start();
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
