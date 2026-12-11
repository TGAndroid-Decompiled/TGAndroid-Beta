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
public final class o65 extends sq7 {
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final Paint g0;
    public Boolean h0;
    public final p65 i0;

    public o65(p65 p65Var, Activity activity) {
        super(activity);
        this.i0 = p65Var;
        new Paint(1);
        this.g0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (am.B(i) >= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.h0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        View view = this.i0.fragmentView;
        this.h0 = Boolean.valueOf(z);
        am.p3(view, z);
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
        ewb ewbVar;
        iq5 iq5Var;
        a aVar2;
        int i2;
        p65 p65Var = this.i0;
        Paint paint = p65Var.L;
        ms0 ms0Var = p65Var.E;
        if (!p65Var.f) {
            boolean z2 = p65Var.h;
            float f3 = p65Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                p65Var.n = f4;
                if (f4 > 3.0f) {
                    p65Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                p65Var.n = f5;
                if (f5 < 1.0f) {
                    p65Var.h = true;
                }
            }
        }
        if (p65Var.c.getLayoutManager() != null) {
            view = p65Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(p65Var.r0() + view.getBottom());
        }
        p65Var.r = round;
        FrameLayout q0 = p65Var.q0();
        int M = am.M(16.0f) + q0.getBottom();
        float f6 = 1.0f - ((p65Var.r - M) / (p65Var.K - M));
        p65Var.w = f6;
        float f7 = 0.0f;
        p65Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = am.M(16.0f) + q0.getBottom();
        int i3 = p65Var.r;
        if (i3 < M2) {
            p65Var.r = M2;
            i3 = M2;
        }
        float f8 = p65Var.y;
        p65Var.y = 0.0f;
        if (i3 < am.M(30.0f) + M2) {
            p65Var.y = ((am.M(30.0f) + M2) - p65Var.r) / am.M(30.0f);
        }
        if (p65Var.I) {
            p65Var.y = 1.0f;
            p65Var.w = 1.0f;
        }
        if (f8 != p65Var.y) {
            p65Var.c.invalidate();
        }
        p65Var.u0(p65Var.w);
        int measuredHeight = q0.getMeasuredHeight();
        int i4 = p65Var.r;
        int measuredHeight2 = ms0Var.getMeasuredHeight();
        hc6 hc6Var = (hc6) ms0Var.c;
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        TextView textView = (TextView) ms0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        int M3 = am.M(16.0f);
        float max = Math.max((((((measuredHeight - p65Var.J) - textView.getMeasuredHeight()) / 2.0f) + p65Var.J) - ms0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - p65Var.J)));
        ms0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + am.M(16.0f) + am.M(16.0f));
        float f9 = p65Var.w;
        float A = ah4.A(1.0f, f9, 0.4f, 0.6f);
        if (f9 > 0.5f) {
            f = (f9 - 0.5f) / 0.5f;
        } else {
            f = 0.0f;
        }
        float f10 = 1.0f - f;
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f10);
        frameLayout.setAlpha(f10);
        hc6Var.setAlpha(f10);
        if (p65Var.A0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            hc6Var.setVisibility(i2);
        }
        p65Var.e.setAlpha(1.0f - p65Var.w);
        p65Var.e.setTranslationY((frameLayout2.getY() + ms0Var.getY()) - am.M(30.0f));
        float M4 = am.M(72.0f) - textView.getLeft();
        float f11 = p65Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!p65Var.A0()) {
            f7 = (1.0f - r63.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!p65Var.f) {
            invalidate();
        }
        p65Var.a.d(0, (-getMeasuredWidth()) * 0.1f * p65Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (p65Var.N) {
            int themedColor = p65Var.getThemedColor(jwb.a7);
            Paint paint2 = this.g0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), p65Var.a.f);
        }
        int themedColor2 = p65Var.getThemedColor(jwb.j5);
        if (p65Var.N) {
            i = jwb.G6;
        } else {
            i = jwb.Ik;
        }
        int f12 = vo2.f(f10, themedColor2, p65Var.getThemedColor(i));
        aVar = ((e) p65Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) p65Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        p65Var.t0(z);
        int i5 = jwb.Hk;
        ewbVar = ((e) p65Var).resourceProvider;
        setLightStatusBar(jwb.v(jwb.w0(i5, ewbVar), paint.getColor()));
        if (!p65Var.A0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), q0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && p65Var.o0()) {
            iq5Var = ((e) p65Var).parentLayout;
            ((ActionBarLayout) iq5Var).n(canvas, 255, q0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        p65 p65Var = this.i0;
        if (!p65Var.A0()) {
            aVar = ((e) p65Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) p65Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = am.P;
                        if (frc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.f0 = true;
                        }
                    }
                    if (this.f0) {
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                            return dispatchTouchEvent;
                        }
                        this.f0 = false;
                        return dispatchTouchEvent;
                    }
                }
            }
            ms0 ms0Var = p65Var.E;
            float x = ms0Var.getX();
            FrameLayout frameLayout = (FrameLayout) ms0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
            hc6 hc6Var = (hc6) ms0Var.c;
            float x2 = hc6Var.getX() + x;
            float y = hc6Var.getY() + ms0Var.getY();
            RectF rectF2 = am.P;
            rectF2.set(x2, y, hc6Var.getMeasuredWidth() + x2, hc6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.d0) && !p65Var.c.J1 && (layout = hc6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && p65Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.d0 = false;
                            }
                        } else {
                            this.d0 = true;
                        }
                        hc6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + ms0Var.getX();
            float y2 = frameLayout2.getY() + ms0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.c0) && !p65Var.c.J1 && isClickable && p65Var.y < f) {
                motionEvent.offsetLocation(-x3, -y2);
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.c0 = false;
                    }
                } else {
                    this.c0 = true;
                }
                frameLayout2.dispatchTouchEvent(motionEvent);
                return true;
            }
            float x4 = frameLayout.getX() + ms0Var.getX();
            float y3 = frameLayout.getY() + ms0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.e0) && !p65Var.c.J1 && p65Var.y < f) {
                motionEvent.offsetLocation(-x4, -y3);
                if (motionEvent.getAction() == 0) {
                    this.e0 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.e0 = false;
                }
                frameLayout.dispatchTouchEvent(motionEvent);
                if (this.e0) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p65 p65Var = this.i0;
        if (view == p65Var.s0() && !p65Var.A0()) {
            canvas.save();
            canvas.clipRect(0, p65Var.q0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o65.onMeasure(int, int):void");
    }
}
