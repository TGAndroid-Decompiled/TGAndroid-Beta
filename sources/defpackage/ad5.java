package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ad5 extends fz7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final bd5 m0;

    public ad5(bd5 bd5Var, Activity activity) {
        super(activity);
        this.m0 = bd5Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (an.B(i) >= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.l0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        View view = this.m0.fragmentView;
        this.l0 = Boolean.valueOf(z);
        an.r3(view, z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        int round;
        float f;
        float f2;
        int i;
        a aVar;
        boolean z;
        krd krdVar;
        yw5 yw5Var;
        a aVar2;
        int i2;
        bd5 bd5Var = this.m0;
        Paint paint = bd5Var.O;
        vt0 vt0Var = bd5Var.H;
        if (!bd5Var.f) {
            boolean z2 = bd5Var.h;
            float f3 = bd5Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                bd5Var.n = f4;
                if (f4 > 3.0f) {
                    bd5Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                bd5Var.n = f5;
                if (f5 < 1.0f) {
                    bd5Var.h = true;
                }
            }
        }
        if (bd5Var.c.getLayoutManager() != null) {
            view = bd5Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(bd5Var.y0() + view.getBottom());
        }
        bd5Var.r = round;
        FrameLayout x0 = bd5Var.x0();
        int M = an.M(16.0f) + x0.getBottom();
        float f6 = 1.0f - ((bd5Var.r - M) / (bd5Var.N - M));
        bd5Var.w = f6;
        float f7 = 0.0f;
        bd5Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = an.M(16.0f) + x0.getBottom();
        int i3 = bd5Var.r;
        if (i3 < M2) {
            bd5Var.r = M2;
            i3 = M2;
        }
        float f8 = bd5Var.y;
        bd5Var.y = 0.0f;
        if (i3 < an.M(30.0f) + M2) {
            bd5Var.y = ((an.M(30.0f) + M2) - bd5Var.r) / an.M(30.0f);
        }
        if (bd5Var.L) {
            bd5Var.y = 1.0f;
            bd5Var.w = 1.0f;
        }
        if (f8 != bd5Var.y) {
            bd5Var.c.invalidate();
        }
        bd5Var.B0(bd5Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i4 = bd5Var.r;
        int measuredHeight2 = vt0Var.getMeasuredHeight();
        pj6 pj6Var = (pj6) vt0Var.c;
        FrameLayout frameLayout = (FrameLayout) vt0Var.e;
        TextView textView = (TextView) vt0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) vt0Var.d;
        int M3 = an.M(16.0f);
        float max = Math.max((((((measuredHeight - bd5Var.M) - textView.getMeasuredHeight()) / 2.0f) + bd5Var.M) - vt0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - bd5Var.M)));
        vt0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + an.M(16.0f) + an.M(16.0f));
        float f9 = bd5Var.w;
        float z3 = kl4.z(1.0f, f9, 0.4f, 0.6f);
        if (f9 > 0.5f) {
            f = (f9 - 0.5f) / 0.5f;
        } else {
            f = 0.0f;
        }
        float f10 = 1.0f - f;
        frameLayout2.setScaleX(z3);
        frameLayout2.setScaleY(z3);
        frameLayout2.setAlpha(f10);
        frameLayout.setAlpha(f10);
        pj6Var.setAlpha(f10);
        if (bd5Var.H0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            pj6Var.setVisibility(i2);
        }
        bd5Var.e.setAlpha(1.0f - bd5Var.w);
        bd5Var.e.setTranslationY((frameLayout2.getY() + vt0Var.getY()) - an.M(30.0f));
        float M4 = an.M(72.0f) - textView.getLeft();
        float f11 = bd5Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!bd5Var.H0()) {
            f7 = (1.0f - d93.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!bd5Var.f) {
            invalidate();
        }
        bd5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * bd5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (bd5Var.Q) {
            int themedColor = bd5Var.getThemedColor(ord.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), bd5Var.a.f);
        }
        int themedColor2 = bd5Var.getThemedColor(ord.d5);
        if (bd5Var.Q) {
            i = ord.A6;
        } else {
            i = ord.Ck;
        }
        int f12 = gr2.f(f10, themedColor2, bd5Var.getThemedColor(i));
        aVar = ((e) bd5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) bd5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        bd5Var.A0(z);
        int i5 = ord.Bk;
        krdVar = ((e) bd5Var).resourceProvider;
        setLightStatusBar(ord.s(ord.u0(i5, krdVar), paint.getColor()));
        if (!bd5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && bd5Var.v0()) {
            yw5Var = ((e) bd5Var).parentLayout;
            ((ActionBarLayout) yw5Var).o(canvas, 255, x0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        bd5 bd5Var = this.m0;
        if (!bd5Var.H0()) {
            aVar = ((e) bd5Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) bd5Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = an.P;
                        if (ipe.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.j0 = true;
                        }
                    }
                    if (this.j0) {
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                            return dispatchTouchEvent;
                        }
                        this.j0 = false;
                        return dispatchTouchEvent;
                    }
                }
            }
            vt0 vt0Var = bd5Var.H;
            float x = vt0Var.getX();
            FrameLayout frameLayout = (FrameLayout) vt0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) vt0Var.d;
            pj6 pj6Var = (pj6) vt0Var.c;
            float x2 = pj6Var.getX() + x;
            float y = pj6Var.getY() + vt0Var.getY();
            RectF rectF2 = an.P;
            rectF2.set(x2, y, pj6Var.getMeasuredWidth() + x2, pj6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.h0) && !bd5Var.c.M1 && (layout = pj6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && bd5Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.h0 = false;
                            }
                        } else {
                            this.h0 = true;
                        }
                        pj6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + vt0Var.getX();
            float y2 = frameLayout2.getY() + vt0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !bd5Var.c.M1 && isClickable && bd5Var.y < f) {
                motionEvent.offsetLocation(-x3, -y2);
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.g0 = false;
                    }
                } else {
                    this.g0 = true;
                }
                frameLayout2.dispatchTouchEvent(motionEvent);
                return true;
            }
            float x4 = frameLayout.getX() + vt0Var.getX();
            float y3 = frameLayout.getY() + vt0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !bd5Var.c.M1 && bd5Var.y < f) {
                motionEvent.offsetLocation(-x4, -y3);
                if (motionEvent.getAction() == 0) {
                    this.i0 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.i0 = false;
                }
                frameLayout.dispatchTouchEvent(motionEvent);
                if (this.i0) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bd5 bd5Var = this.m0;
        if (view == bd5Var.z0() && !bd5Var.H0()) {
            canvas.save();
            canvas.clipRect(0, bd5Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad5.onMeasure(int, int):void");
    }
}
