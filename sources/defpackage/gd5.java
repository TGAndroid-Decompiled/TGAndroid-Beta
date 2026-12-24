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
public final class gd5 extends iz7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final hd5 m0;

    public gd5(hd5 hd5Var, Activity activity) {
        super(activity);
        this.m0 = hd5Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (cn.B(i) >= 0.721f) {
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
        cn.q3(view, z);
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
        h8c h8cVar;
        hx5 hx5Var;
        a aVar2;
        int i2;
        hd5 hd5Var = this.m0;
        Paint paint = hd5Var.O;
        au0 au0Var = hd5Var.H;
        if (!hd5Var.f) {
            boolean z2 = hd5Var.h;
            float f3 = hd5Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                hd5Var.n = f4;
                if (f4 > 3.0f) {
                    hd5Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                hd5Var.n = f5;
                if (f5 < 1.0f) {
                    hd5Var.h = true;
                }
            }
        }
        if (hd5Var.c.getLayoutManager() != null) {
            view = hd5Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(hd5Var.y0() + view.getBottom());
        }
        hd5Var.r = round;
        FrameLayout x0 = hd5Var.x0();
        int M = cn.M(16.0f) + x0.getBottom();
        float f6 = 1.0f - ((hd5Var.r - M) / (hd5Var.N - M));
        hd5Var.w = f6;
        float f7 = 0.0f;
        hd5Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = cn.M(16.0f) + x0.getBottom();
        int i3 = hd5Var.r;
        if (i3 < M2) {
            hd5Var.r = M2;
            i3 = M2;
        }
        float f8 = hd5Var.y;
        hd5Var.y = 0.0f;
        if (i3 < cn.M(30.0f) + M2) {
            hd5Var.y = ((cn.M(30.0f) + M2) - hd5Var.r) / cn.M(30.0f);
        }
        if (hd5Var.L) {
            hd5Var.y = 1.0f;
            hd5Var.w = 1.0f;
        }
        if (f8 != hd5Var.y) {
            hd5Var.c.invalidate();
        }
        hd5Var.B0(hd5Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i4 = hd5Var.r;
        int measuredHeight2 = au0Var.getMeasuredHeight();
        vj6 vj6Var = (vj6) au0Var.c;
        FrameLayout frameLayout = (FrameLayout) au0Var.e;
        TextView textView = (TextView) au0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) au0Var.d;
        int M3 = cn.M(16.0f);
        float max = Math.max((((((measuredHeight - hd5Var.M) - textView.getMeasuredHeight()) / 2.0f) + hd5Var.M) - au0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - hd5Var.M)));
        au0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + cn.M(16.0f) + cn.M(16.0f));
        float f9 = hd5Var.w;
        float z3 = rl4.z(1.0f, f9, 0.4f, 0.6f);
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
        vj6Var.setAlpha(f10);
        if (hd5Var.H0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            vj6Var.setVisibility(i2);
        }
        hd5Var.e.setAlpha(1.0f - hd5Var.w);
        hd5Var.e.setTranslationY((frameLayout2.getY() + au0Var.getY()) - cn.M(30.0f));
        float M4 = cn.M(72.0f) - textView.getLeft();
        float f11 = hd5Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!hd5Var.H0()) {
            f7 = (1.0f - m93.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!hd5Var.f) {
            invalidate();
        }
        hd5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * hd5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (hd5Var.Q) {
            int themedColor = hd5Var.getThemedColor(l8c.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), hd5Var.a.f);
        }
        int themedColor2 = hd5Var.getThemedColor(l8c.d5);
        if (hd5Var.Q) {
            i = l8c.A6;
        } else {
            i = l8c.Ck;
        }
        int f12 = or2.f(f10, themedColor2, hd5Var.getThemedColor(i));
        aVar = ((e) hd5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) hd5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        hd5Var.A0(z);
        int i5 = l8c.Bk;
        h8cVar = ((e) hd5Var).resourceProvider;
        setLightStatusBar(l8c.s(l8c.u0(i5, h8cVar), paint.getColor()));
        if (!hd5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && hd5Var.u0()) {
            hx5Var = ((e) hd5Var).parentLayout;
            ((ActionBarLayout) hx5Var).o(canvas, 255, x0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        hd5 hd5Var = this.m0;
        if (!hd5Var.H0()) {
            aVar = ((e) hd5Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) hd5Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = cn.P;
                        if (c6d.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
            au0 au0Var = hd5Var.H;
            float x = au0Var.getX();
            FrameLayout frameLayout = (FrameLayout) au0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) au0Var.d;
            vj6 vj6Var = (vj6) au0Var.c;
            float x2 = vj6Var.getX() + x;
            float y = vj6Var.getY() + au0Var.getY();
            RectF rectF2 = cn.P;
            rectF2.set(x2, y, vj6Var.getMeasuredWidth() + x2, vj6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.h0) && !hd5Var.c.M1 && (layout = vj6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && hd5Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.h0 = false;
                            }
                        } else {
                            this.h0 = true;
                        }
                        vj6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + au0Var.getX();
            float y2 = frameLayout2.getY() + au0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !hd5Var.c.M1 && isClickable && hd5Var.y < f) {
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
            float x4 = frameLayout.getX() + au0Var.getX();
            float y3 = frameLayout.getY() + au0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !hd5Var.c.M1 && hd5Var.y < f) {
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
        hd5 hd5Var = this.m0;
        if (view == hd5Var.z0() && !hd5Var.H0()) {
            canvas.save();
            canvas.clipRect(0, hd5Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd5.onMeasure(int, int):void");
    }
}
