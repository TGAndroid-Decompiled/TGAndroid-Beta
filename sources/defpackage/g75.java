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
public final class g75 extends rr7 {
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public final Paint h0;
    public Boolean i0;
    public final h75 j0;

    public g75(h75 h75Var, Activity activity) {
        super(activity);
        this.j0 = h75Var;
        new Paint(1);
        this.h0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (bm.B(i) >= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.i0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        View view = this.j0.fragmentView;
        this.i0 = Boolean.valueOf(z);
        bm.p3(view, z);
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
        yxb yxbVar;
        fr5 fr5Var;
        a aVar2;
        int i2;
        h75 h75Var = this.j0;
        Paint paint = h75Var.L;
        ms0 ms0Var = h75Var.E;
        if (!h75Var.f) {
            boolean z2 = h75Var.h;
            float f3 = h75Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                h75Var.n = f4;
                if (f4 > 3.0f) {
                    h75Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                h75Var.n = f5;
                if (f5 < 1.0f) {
                    h75Var.h = true;
                }
            }
        }
        if (h75Var.c.getLayoutManager() != null) {
            view = h75Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(h75Var.r0() + view.getBottom());
        }
        h75Var.r = round;
        FrameLayout q0 = h75Var.q0();
        int M = bm.M(16.0f) + q0.getBottom();
        float f6 = 1.0f - ((h75Var.r - M) / (h75Var.K - M));
        h75Var.w = f6;
        float f7 = 0.0f;
        h75Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = bm.M(16.0f) + q0.getBottom();
        int i3 = h75Var.r;
        if (i3 < M2) {
            h75Var.r = M2;
            i3 = M2;
        }
        float f8 = h75Var.y;
        h75Var.y = 0.0f;
        if (i3 < bm.M(30.0f) + M2) {
            h75Var.y = ((bm.M(30.0f) + M2) - h75Var.r) / bm.M(30.0f);
        }
        if (h75Var.I) {
            h75Var.y = 1.0f;
            h75Var.w = 1.0f;
        }
        if (f8 != h75Var.y) {
            h75Var.c.invalidate();
        }
        h75Var.u0(h75Var.w);
        int measuredHeight = q0.getMeasuredHeight();
        int i4 = h75Var.r;
        int measuredHeight2 = ms0Var.getMeasuredHeight();
        fd6 fd6Var = (fd6) ms0Var.c;
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        TextView textView = (TextView) ms0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        int M3 = bm.M(16.0f);
        float max = Math.max((((((measuredHeight - h75Var.J) - textView.getMeasuredHeight()) / 2.0f) + h75Var.J) - ms0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - h75Var.J)));
        ms0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + bm.M(16.0f) + bm.M(16.0f));
        float f9 = h75Var.w;
        float z3 = io4.z(1.0f, f9, 0.4f, 0.6f);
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
        fd6Var.setAlpha(f10);
        if (h75Var.A0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            fd6Var.setVisibility(i2);
        }
        h75Var.e.setAlpha(1.0f - h75Var.w);
        h75Var.e.setTranslationY((frameLayout2.getY() + ms0Var.getY()) - bm.M(30.0f));
        float M4 = bm.M(72.0f) - textView.getLeft();
        float f11 = h75Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!h75Var.A0()) {
            f7 = (1.0f - f73.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!h75Var.f) {
            invalidate();
        }
        h75Var.a.d(0, (-getMeasuredWidth()) * 0.1f * h75Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (h75Var.N) {
            int themedColor = h75Var.getThemedColor(cyb.U6);
            Paint paint2 = this.h0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), h75Var.a.f);
        }
        int themedColor2 = h75Var.getThemedColor(cyb.d5);
        if (h75Var.N) {
            i = cyb.A6;
        } else {
            i = cyb.Ck;
        }
        int f12 = hp2.f(f10, themedColor2, h75Var.getThemedColor(i));
        aVar = ((e) h75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) h75Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        h75Var.t0(z);
        int i5 = cyb.Bk;
        yxbVar = ((e) h75Var).resourceProvider;
        setLightStatusBar(cyb.s(cyb.u0(i5, yxbVar), paint.getColor()));
        if (!h75Var.A0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), q0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && h75Var.o0()) {
            fr5Var = ((e) h75Var).parentLayout;
            ((ActionBarLayout) fr5Var).n(canvas, 255, q0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        h75 h75Var = this.j0;
        if (!h75Var.A0()) {
            aVar = ((e) h75Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) h75Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = bm.P;
                        if (gtc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.g0 = true;
                        }
                    }
                    if (this.g0) {
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                            return dispatchTouchEvent;
                        }
                        this.g0 = false;
                        return dispatchTouchEvent;
                    }
                }
            }
            ms0 ms0Var = h75Var.E;
            float x = ms0Var.getX();
            FrameLayout frameLayout = (FrameLayout) ms0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
            fd6 fd6Var = (fd6) ms0Var.c;
            float x2 = fd6Var.getX() + x;
            float y = fd6Var.getY() + ms0Var.getY();
            RectF rectF2 = bm.P;
            rectF2.set(x2, y, fd6Var.getMeasuredWidth() + x2, fd6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.e0) && !h75Var.c.J1 && (layout = fd6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && h75Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.e0 = false;
                            }
                        } else {
                            this.e0 = true;
                        }
                        fd6Var.dispatchTouchEvent(motionEvent);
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
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.d0) && !h75Var.c.J1 && isClickable && h75Var.y < f) {
                motionEvent.offsetLocation(-x3, -y2);
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.d0 = false;
                    }
                } else {
                    this.d0 = true;
                }
                frameLayout2.dispatchTouchEvent(motionEvent);
                return true;
            }
            float x4 = frameLayout.getX() + ms0Var.getX();
            float y3 = frameLayout.getY() + ms0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.f0) && !h75Var.c.J1 && h75Var.y < f) {
                motionEvent.offsetLocation(-x4, -y3);
                if (motionEvent.getAction() == 0) {
                    this.f0 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.f0 = false;
                }
                frameLayout.dispatchTouchEvent(motionEvent);
                if (this.f0) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h75 h75Var = this.j0;
        if (view == h75Var.s0() && !h75Var.A0()) {
            canvas.save();
            canvas.clipRect(0, h75Var.q0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g75.onMeasure(int, int):void");
    }
}
