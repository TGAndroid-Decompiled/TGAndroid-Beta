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
public final class lc1 extends jw3 {
    public rn0 g0;
    public cn0 h0;
    public final wue i0;
    public final nn0 j0;
    public final qc1 k0;

    public lc1(qc1 qc1Var, Context context, cqa cqaVar, int i, j63 j63Var, wue wueVar, nn0 nn0Var) {
        super(context, cqaVar, null, i, true, j63Var);
        this.k0 = qc1Var;
        this.i0 = wueVar;
        this.j0 = nn0Var;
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
        qc1 qc1Var = this.k0;
        if ((qc1Var instanceof ad1) && ((ad1) qc1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        if (emojiView != null) {
            qc1 qc1Var = this.k0;
            if (qc1Var.getEditTextStyle() == 2 || qc1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (qc1Var instanceof uc1) {
                    emojiView.setPadding(0, 0, 0, pm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new jk((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, ew3 ew3Var) {
        float Y1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        ew3 ew3Var2 = ew3Var;
        qc1 qc1Var = this.k0;
        ogb ogbVar = qc1Var.d;
        RectF rectF = qc1Var.C0;
        rectF.set(0.0f, 0.0f, ew3Var2.getWidth(), pm.M(29.0f) + ew3Var2.getHeight());
        int i3 = 0;
        if (qc1Var.k0 != null) {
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
                cn0 c = qc1Var.k0.c(ew3Var2, null, false);
                c.q(u3h.i(this.i0));
                this.h0 = c;
                c.u(pm.M(29.0f), pm.M(29.0f), i, i2, true);
                cn0 cn0Var = this.h0;
                cn0Var.X = true;
                cn0Var.v(pm.M(32.0f));
                cn0 cn0Var2 = this.h0;
                cn0Var2.V.g = 0.4f;
                cn0Var2.o();
            }
            Rect rect = pm.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
        } else if (qc1Var.g()) {
            rn0 rn0Var = this.g0;
            if (rn0Var == null) {
                rn0Var = new rn0(this.j0, ew3Var2, 7, false);
                this.g0 = rn0Var;
            }
            qc1Var.h(rn0Var, canvas, qc1Var.C0, pm.M(29.0f), false, 0.0f, -ew3Var2.getY(), false);
            ogbVar.m = pm.M(29.0f);
            ogbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, pm.M(29.0f) + ((int) rectF.bottom));
            ogbVar.draw(canvas);
        } else {
            Paint paint = qc1Var.e;
            FrameLayout frameLayout = qc1Var.N;
            if (qc1Var.r0 > 0.0f && qc1Var.x0 != null && qc1Var.v0 != null && (bitmap = qc1Var.u0) != null && !bitmap.isRecycled()) {
                qc1Var.w0.reset();
                qc1Var.w0.postScale(frameLayout.getWidth() / qc1Var.u0.getWidth(), frameLayout.getHeight() / qc1Var.u0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                ew3 ew3Var3 = ew3Var2;
                while (i3 < 8 && ew3Var3 != null) {
                    f += ew3Var3.getX();
                    f2 += ew3Var3.getY();
                    ViewParent parent = ew3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    ew3Var3 = r1;
                }
                qc1Var.w0.postTranslate(-f, -f2);
                qc1Var.v0.setLocalMatrix(qc1Var.w0);
                qc1Var.x0.setAlpha((int) (qc1Var.r0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, qc1Var.x0);
            }
            if (qc1Var.x0 == null) {
                Y1 = 128.0f;
            } else {
                Y1 = pm.Y1(qc1Var.r0, 128, 153) * 0.95f;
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
        qc1 qc1Var = this.k0;
        lc1 lc1Var = qc1Var.f;
        ObjectAnimator objectAnimator = qc1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == qc1Var.f0) {
            return false;
        }
        qc1Var.invalidate();
        if (qc1Var.d0) {
            qc1Var.d0 = false;
            if (qc1Var.e0 != i) {
                ObjectAnimator objectAnimator2 = qc1Var.j0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != qc1Var.f0) {
                    ObjectAnimator objectAnimator3 = qc1Var.j0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    lc1Var.getEditText().setScrollY(qc1Var.e0);
                    xv3 editText = lc1Var.getEditText();
                    int i2 = qc1Var.e0;
                    qc1Var.f0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    qc1Var.j0 = ofInt;
                    ofInt.setDuration(240L);
                    qc1Var.j0.setInterpolator(t43.h);
                    qc1Var.j0.addListener(new hz0(this, (byte) 3));
                    qc1Var.j0.start();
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
