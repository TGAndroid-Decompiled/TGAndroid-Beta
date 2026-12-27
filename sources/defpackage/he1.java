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
public final class he1 extends b14 {
    public to0 g0;
    public eo0 h0;
    public final krd i0;
    public final po0 j0;
    public final ne1 k0;

    public he1(ne1 ne1Var, Context context, b6b b6bVar, int i, ua3 ua3Var, krd krdVar, po0 po0Var) {
        super(context, b6bVar, null, i, true, ua3Var);
        this.k0 = ne1Var;
        this.i0 = krdVar;
        this.j0 = po0Var;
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
        ne1 ne1Var = this.k0;
        if ((ne1Var instanceof xe1) && ((xe1) ne1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
        if (emojiView != null) {
            ne1 ne1Var = this.k0;
            if (ne1Var.getEditTextStyle() == 2 || ne1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (ne1Var instanceof re1) {
                    emojiView.setPadding(0, 0, 0, an.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new sk((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, w04 w04Var) {
        float Y1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        w04 w04Var2 = w04Var;
        ne1 ne1Var = this.k0;
        lxb lxbVar = ne1Var.d;
        RectF rectF = ne1Var.C0;
        rectF.set(0.0f, 0.0f, w04Var2.getWidth(), an.M(29.0f) + w04Var2.getHeight());
        int i3 = 0;
        if (ne1Var.k0 != null) {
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
                eo0 c = ne1Var.k0.c(w04Var2, null, false);
                c.q(r1g.i(this.i0));
                this.h0 = c;
                c.u(an.M(29.0f), an.M(29.0f), i, i2, true);
                eo0 eo0Var = this.h0;
                eo0Var.X = true;
                eo0Var.v(an.M(32.0f));
                eo0 eo0Var2 = this.h0;
                eo0Var2.V.g = 0.4f;
                eo0Var2.o();
            }
            Rect rect = an.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
        } else if (ne1Var.g()) {
            to0 to0Var = this.g0;
            if (to0Var == null) {
                to0Var = new to0(this.j0, w04Var2, 7, false);
                this.g0 = to0Var;
            }
            ne1Var.h(to0Var, canvas, ne1Var.C0, an.M(29.0f), false, 0.0f, -w04Var2.getY(), false);
            lxbVar.m = an.M(29.0f);
            lxbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, an.M(29.0f) + ((int) rectF.bottom));
            lxbVar.draw(canvas);
        } else {
            Paint paint = ne1Var.e;
            FrameLayout frameLayout = ne1Var.N;
            if (ne1Var.r0 > 0.0f && ne1Var.x0 != null && ne1Var.v0 != null && (bitmap = ne1Var.u0) != null && !bitmap.isRecycled()) {
                ne1Var.w0.reset();
                ne1Var.w0.postScale(frameLayout.getWidth() / ne1Var.u0.getWidth(), frameLayout.getHeight() / ne1Var.u0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                w04 w04Var3 = w04Var2;
                while (i3 < 8 && w04Var3 != null) {
                    f += w04Var3.getX();
                    f2 += w04Var3.getY();
                    ViewParent parent = w04Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    w04Var3 = r1;
                }
                ne1Var.w0.postTranslate(-f, -f2);
                ne1Var.v0.setLocalMatrix(ne1Var.w0);
                ne1Var.x0.setAlpha((int) (ne1Var.r0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, ne1Var.x0);
            }
            if (ne1Var.x0 == null) {
                Y1 = 128.0f;
            } else {
                Y1 = an.Y1(ne1Var.r0, 128, 153) * 0.95f;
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
        ne1 ne1Var = this.k0;
        he1 he1Var = ne1Var.f;
        ObjectAnimator objectAnimator = ne1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == ne1Var.f0) {
            return false;
        }
        ne1Var.invalidate();
        if (ne1Var.d0) {
            ne1Var.d0 = false;
            if (ne1Var.e0 != i) {
                ObjectAnimator objectAnimator2 = ne1Var.j0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != ne1Var.f0) {
                    ObjectAnimator objectAnimator3 = ne1Var.j0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    he1Var.getEditText().setScrollY(ne1Var.e0);
                    o04 editText = he1Var.getEditText();
                    int i2 = ne1Var.e0;
                    ne1Var.f0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    ne1Var.j0 = ofInt;
                    ofInt.setDuration(240L);
                    ne1Var.j0.setInterpolator(d93.h);
                    ne1Var.j0.addListener(new k01(this, (byte) 4));
                    ne1Var.j0.start();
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
