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
public final class b45 extends qo7 {
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final Paint w0;
    public Boolean x0;
    public final c45 y0;

    public b45(c45 c45Var, Activity activity) {
        super(activity);
        this.y0 = c45Var;
        new Paint(1);
        this.w0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (gl.B(i) >= 0.721f) {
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
        gl.n3(view, z);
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
        ysb ysbVar;
        xn5 xn5Var;
        a aVar2;
        int i2;
        c45 c45Var = this.y0;
        Paint paint = c45Var.L;
        or0 or0Var = c45Var.E;
        if (!c45Var.f) {
            boolean z2 = c45Var.h;
            float f3 = c45Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                c45Var.n = f4;
                if (f4 > 3.0f) {
                    c45Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                c45Var.n = f5;
                if (f5 < 1.0f) {
                    c45Var.h = true;
                }
            }
        }
        if (c45Var.c.getLayoutManager() != null) {
            view = c45Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(c45Var.p0() + view.getBottom());
        }
        c45Var.r = round;
        FrameLayout o0 = c45Var.o0();
        int M = gl.M(16.0f) + o0.getBottom();
        float f6 = 1.0f - ((c45Var.r - M) / (c45Var.K - M));
        c45Var.w = f6;
        float f7 = 0.0f;
        c45Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = gl.M(16.0f) + o0.getBottom();
        int i3 = c45Var.r;
        if (i3 < M2) {
            c45Var.r = M2;
            i3 = M2;
        }
        float f8 = c45Var.y;
        c45Var.y = 0.0f;
        if (i3 < gl.M(30.0f) + M2) {
            c45Var.y = ((gl.M(30.0f) + M2) - c45Var.r) / gl.M(30.0f);
        }
        if (c45Var.I) {
            c45Var.y = 1.0f;
            c45Var.w = 1.0f;
        }
        if (f8 != c45Var.y) {
            c45Var.c.invalidate();
        }
        c45Var.s0(c45Var.w);
        int measuredHeight = o0.getMeasuredHeight();
        int i4 = c45Var.r;
        int measuredHeight2 = or0Var.getMeasuredHeight();
        t96 t96Var = (t96) or0Var.c;
        FrameLayout frameLayout = (FrameLayout) or0Var.e;
        TextView textView = (TextView) or0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) or0Var.d;
        int M3 = gl.M(16.0f);
        float max = Math.max((((((measuredHeight - c45Var.J) - textView.getMeasuredHeight()) / 2.0f) + c45Var.J) - or0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - c45Var.J)));
        or0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + gl.M(16.0f) + gl.M(16.0f));
        float f9 = c45Var.w;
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
        t96Var.setAlpha(f10);
        if (c45Var.y0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            t96Var.setVisibility(i2);
        }
        c45Var.e.setAlpha(1.0f - c45Var.w);
        c45Var.e.setTranslationY((frameLayout2.getY() + or0Var.getY()) - gl.M(30.0f));
        float M4 = gl.M(72.0f) - textView.getLeft();
        float f11 = c45Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!c45Var.y0()) {
            f7 = (1.0f - q53.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!c45Var.f) {
            invalidate();
        }
        c45Var.a.d(0, (-getMeasuredWidth()) * 0.1f * c45Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (c45Var.N) {
            int themedColor = c45Var.getThemedColor(ctb.a7);
            Paint paint2 = this.w0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), c45Var.a.f);
        }
        int themedColor2 = c45Var.getThemedColor(ctb.j5);
        if (c45Var.N) {
            i = ctb.G6;
        } else {
            i = ctb.Kk;
        }
        int f12 = yn2.f(f10, themedColor2, c45Var.getThemedColor(i));
        aVar = ((e) c45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) c45Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        c45Var.r0(z);
        int i5 = ctb.Jk;
        ysbVar = ((e) c45Var).resourceProvider;
        setLightStatusBar(ctb.v(ctb.v0(i5, ysbVar), paint.getColor()));
        if (!c45Var.y0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), o0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && c45Var.m0()) {
            xn5Var = ((e) c45Var).parentLayout;
            ((ActionBarLayout) xn5Var).n(canvas, 255, o0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        c45 c45Var = this.y0;
        if (!c45Var.y0()) {
            aVar = ((e) c45Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) c45Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = gl.P;
                        if (aoc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
            or0 or0Var = c45Var.E;
            float x = or0Var.getX();
            FrameLayout frameLayout = (FrameLayout) or0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) or0Var.d;
            t96 t96Var = (t96) or0Var.c;
            float x2 = t96Var.getX() + x;
            float y = t96Var.getY() + or0Var.getY();
            RectF rectF2 = gl.P;
            rectF2.set(x2, y, t96Var.getMeasuredWidth() + x2, t96Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.t0) && !c45Var.c.J1 && (layout = t96Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && c45Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.t0 = false;
                            }
                        } else {
                            this.t0 = true;
                        }
                        t96Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + or0Var.getX();
            float y2 = frameLayout2.getY() + or0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) && !c45Var.c.J1 && isClickable && c45Var.y < f) {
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
            float x4 = frameLayout.getX() + or0Var.getX();
            float y3 = frameLayout.getY() + or0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.u0) && !c45Var.c.J1 && c45Var.y < f) {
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
        c45 c45Var = this.y0;
        if (view == c45Var.q0() && !c45Var.y0()) {
            canvas.save();
            canvas.clipRect(0, c45Var.o0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b45.onMeasure(int, int):void");
    }
}
