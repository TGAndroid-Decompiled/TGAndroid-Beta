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
public final class d65 extends yo7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final e65 m0;

    public d65(e65 e65Var, Activity activity) {
        super(activity);
        this.m0 = e65Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (pm.B(i) >= 0.721f) {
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
        pm.r3(view, z);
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
        wue wueVar;
        fo5 fo5Var;
        a aVar2;
        int i2;
        e65 e65Var = this.m0;
        Paint paint = e65Var.O;
        os0 os0Var = e65Var.H;
        if (!e65Var.f) {
            boolean z2 = e65Var.h;
            float f3 = e65Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                e65Var.n = f4;
                if (f4 > 3.0f) {
                    e65Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                e65Var.n = f5;
                if (f5 < 1.0f) {
                    e65Var.h = true;
                }
            }
        }
        if (e65Var.c.getLayoutManager() != null) {
            view = e65Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(e65Var.x0() + view.getBottom());
        }
        e65Var.r = round;
        FrameLayout w0 = e65Var.w0();
        int M = pm.M(16.0f) + w0.getBottom();
        float f6 = 1.0f - ((e65Var.r - M) / (e65Var.N - M));
        e65Var.w = f6;
        float f7 = 0.0f;
        e65Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = pm.M(16.0f) + w0.getBottom();
        int i3 = e65Var.r;
        if (i3 < M2) {
            e65Var.r = M2;
            i3 = M2;
        }
        float f8 = e65Var.y;
        e65Var.y = 0.0f;
        if (i3 < pm.M(30.0f) + M2) {
            e65Var.y = ((pm.M(30.0f) + M2) - e65Var.r) / pm.M(30.0f);
        }
        if (e65Var.L) {
            e65Var.y = 1.0f;
            e65Var.w = 1.0f;
        }
        if (f8 != e65Var.y) {
            e65Var.c.invalidate();
        }
        e65Var.A0(e65Var.w);
        int measuredHeight = w0.getMeasuredHeight();
        int i4 = e65Var.r;
        int measuredHeight2 = os0Var.getMeasuredHeight();
        aa6 aa6Var = (aa6) os0Var.c;
        FrameLayout frameLayout = (FrameLayout) os0Var.e;
        TextView textView = (TextView) os0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) os0Var.d;
        int M3 = pm.M(16.0f);
        float max = Math.max((((((measuredHeight - e65Var.M) - textView.getMeasuredHeight()) / 2.0f) + e65Var.M) - os0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - e65Var.M)));
        os0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + pm.M(16.0f) + pm.M(16.0f));
        float f9 = e65Var.w;
        float A = of4.A(1.0f, f9, 0.4f, 0.6f);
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
        aa6Var.setAlpha(f10);
        if (e65Var.H0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            aa6Var.setVisibility(i2);
        }
        e65Var.e.setAlpha(1.0f - e65Var.w);
        e65Var.e.setTranslationY((frameLayout2.getY() + os0Var.getY()) - pm.M(30.0f));
        float M4 = pm.M(72.0f) - textView.getLeft();
        float f11 = e65Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!e65Var.H0()) {
            f7 = (1.0f - t43.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!e65Var.f) {
            invalidate();
        }
        e65Var.a.d(0, (-getMeasuredWidth()) * 0.1f * e65Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (e65Var.Q) {
            int themedColor = e65Var.getThemedColor(ave.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e65Var.a.f);
        }
        int themedColor2 = e65Var.getThemedColor(ave.d5);
        if (e65Var.Q) {
            i = ave.A6;
        } else {
            i = ave.Ck;
        }
        int f12 = en2.f(f10, themedColor2, e65Var.getThemedColor(i));
        aVar = ((e) e65Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e65Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        e65Var.z0(z);
        int i5 = ave.Bk;
        wueVar = ((e) e65Var).resourceProvider;
        setLightStatusBar(ave.s(ave.u0(i5, wueVar), paint.getColor()));
        if (!e65Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), w0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && e65Var.u0()) {
            fo5Var = ((e) e65Var).parentLayout;
            ((ActionBarLayout) fo5Var).o(canvas, 255, w0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        e65 e65Var = this.m0;
        if (!e65Var.H0()) {
            aVar = ((e) e65Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) e65Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = pm.P;
                        if (xrf.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
            os0 os0Var = e65Var.H;
            float x = os0Var.getX();
            FrameLayout frameLayout = (FrameLayout) os0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) os0Var.d;
            aa6 aa6Var = (aa6) os0Var.c;
            float x2 = aa6Var.getX() + x;
            float y = aa6Var.getY() + os0Var.getY();
            RectF rectF2 = pm.P;
            rectF2.set(x2, y, aa6Var.getMeasuredWidth() + x2, aa6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.h0) && !e65Var.c.M1 && (layout = aa6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && e65Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.h0 = false;
                            }
                        } else {
                            this.h0 = true;
                        }
                        aa6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + os0Var.getX();
            float y2 = frameLayout2.getY() + os0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !e65Var.c.M1 && isClickable && e65Var.y < f) {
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
            float x4 = frameLayout.getX() + os0Var.getX();
            float y3 = frameLayout.getY() + os0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !e65Var.c.M1 && e65Var.y < f) {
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
        e65 e65Var = this.m0;
        if (view == e65Var.y0() && !e65Var.H0()) {
            canvas.save();
            canvas.clipRect(0, e65Var.w0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d65.onMeasure(int, int):void");
    }
}
