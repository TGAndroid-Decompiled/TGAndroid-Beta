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
public final class d35 extends jn7 {
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final Paint w0;
    public Boolean x0;
    public final e35 y0;

    public d35(e35 e35Var, Activity activity) {
        super(activity);
        this.y0 = e35Var;
        new Paint(1);
        this.w0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (hm.B(i) >= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.x0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        View view = this.y0.fragmentView;
        this.x0 = Boolean.valueOf(z);
        hm.m3(view, z);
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
        wqb wqbVar;
        qm5 qm5Var;
        a aVar2;
        int i2;
        e35 e35Var = this.y0;
        Paint paint = e35Var.L;
        ds0 ds0Var = e35Var.E;
        if (!e35Var.f) {
            boolean z2 = e35Var.h;
            float f3 = e35Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                e35Var.n = f4;
                if (f4 > 3.0f) {
                    e35Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                e35Var.n = f5;
                if (f5 < 1.0f) {
                    e35Var.h = true;
                }
            }
        }
        if (e35Var.c.getLayoutManager() != null) {
            view = e35Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(e35Var.q0() + view.getBottom());
        }
        e35Var.r = round;
        FrameLayout p0 = e35Var.p0();
        int L = hm.L(16.0f) + p0.getBottom();
        float f6 = 1.0f - ((e35Var.r - L) / (e35Var.K - L));
        e35Var.w = f6;
        float f7 = 0.0f;
        e35Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int L2 = hm.L(16.0f) + p0.getBottom();
        int i3 = e35Var.r;
        if (i3 < L2) {
            e35Var.r = L2;
            i3 = L2;
        }
        float f8 = e35Var.y;
        e35Var.y = 0.0f;
        if (i3 < hm.L(30.0f) + L2) {
            e35Var.y = ((hm.L(30.0f) + L2) - e35Var.r) / hm.L(30.0f);
        }
        if (e35Var.I) {
            e35Var.y = 1.0f;
            e35Var.w = 1.0f;
        }
        if (f8 != e35Var.y) {
            e35Var.c.invalidate();
        }
        e35Var.t0(e35Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i4 = e35Var.r;
        int measuredHeight2 = ds0Var.getMeasuredHeight();
        n86 n86Var = (n86) ds0Var.c;
        FrameLayout frameLayout = (FrameLayout) ds0Var.e;
        TextView textView = (TextView) ds0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ds0Var.d;
        int L3 = hm.L(16.0f);
        float max = Math.max((((((measuredHeight - e35Var.J) - textView.getMeasuredHeight()) / 2.0f) + e35Var.J) - ds0Var.getTop()) - textView.getTop(), L3 + (i4 - ((measuredHeight2 + measuredHeight) - e35Var.J)));
        ds0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + hm.L(16.0f) + hm.L(16.0f));
        float f9 = e35Var.w;
        float A = te4.A(1.0f, f9, 0.4f, 0.6f);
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
        n86Var.setAlpha(f10);
        if (e35Var.z0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            n86Var.setVisibility(i2);
        }
        e35Var.e.setAlpha(1.0f - e35Var.w);
        e35Var.e.setTranslationY((frameLayout2.getY() + ds0Var.getY()) - hm.L(30.0f));
        float L4 = hm.L(72.0f) - textView.getLeft();
        float f11 = e35Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!e35Var.z0()) {
            f7 = (1.0f - r53.h.getInterpolation(1.0f - f2)) * L4;
        }
        textView.setTranslationX(f7);
        if (!e35Var.f) {
            invalidate();
        }
        e35Var.a.d(0, (-getMeasuredWidth()) * 0.1f * e35Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (e35Var.N) {
            int themedColor = e35Var.getThemedColor(brb.a7);
            Paint paint2 = this.w0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e35Var.a.f);
        }
        int themedColor2 = e35Var.getThemedColor(brb.j5);
        if (e35Var.N) {
            i = brb.G6;
        } else {
            i = brb.Kk;
        }
        int f12 = co2.f(f10, themedColor2, e35Var.getThemedColor(i));
        aVar = ((e) e35Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e35Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        e35Var.s0(z);
        int i5 = brb.Jk;
        wqbVar = ((e) e35Var).resourceProvider;
        setLightStatusBar(brb.v(brb.v0(i5, wqbVar), paint.getColor()));
        if (!e35Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && e35Var.n0()) {
            qm5Var = ((e) e35Var).parentLayout;
            ((ActionBarLayout) qm5Var).n(canvas, 255, p0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        e35 e35Var = this.y0;
        if (!e35Var.z0()) {
            aVar = ((e) e35Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) e35Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = hm.P;
                        if (amc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.v0 = true;
                        }
                    }
                    if (this.v0) {
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                            return dispatchTouchEvent;
                        }
                        this.v0 = false;
                        return dispatchTouchEvent;
                    }
                }
            }
            ds0 ds0Var = e35Var.E;
            float x = ds0Var.getX();
            FrameLayout frameLayout = (FrameLayout) ds0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) ds0Var.d;
            n86 n86Var = (n86) ds0Var.c;
            float x2 = n86Var.getX() + x;
            float y = n86Var.getY() + ds0Var.getY();
            RectF rectF2 = hm.P;
            rectF2.set(x2, y, n86Var.getMeasuredWidth() + x2, n86Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.t0) && !e35Var.c.J1 && (layout = n86Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && e35Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.t0 = false;
                            }
                        } else {
                            this.t0 = true;
                        }
                        n86Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + ds0Var.getX();
            float y2 = frameLayout2.getY() + ds0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) && !e35Var.c.J1 && isClickable && e35Var.y < f) {
                motionEvent.offsetLocation(-x3, -y2);
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.s0 = false;
                    }
                } else {
                    this.s0 = true;
                }
                frameLayout2.dispatchTouchEvent(motionEvent);
                return true;
            }
            float x4 = frameLayout.getX() + ds0Var.getX();
            float y3 = frameLayout.getY() + ds0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.u0) && !e35Var.c.J1 && e35Var.y < f) {
                motionEvent.offsetLocation(-x4, -y3);
                if (motionEvent.getAction() == 0) {
                    this.u0 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.u0 = false;
                }
                frameLayout.dispatchTouchEvent(motionEvent);
                if (this.u0) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e35 e35Var = this.y0;
        if (view == e35Var.r0() && !e35Var.z0()) {
            canvas.save();
            canvas.clipRect(0, e35Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d35.onMeasure(int, int):void");
    }
}
