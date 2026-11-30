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
public final class i25 extends om7 {
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final Paint q0;
    public Boolean r0;
    public final j25 s0;

    public i25(j25 j25Var, Activity activity) {
        super(activity);
        this.s0 = j25Var;
        new Paint(1);
        this.q0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (gl.B(i) >= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.r0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        View view = this.s0.fragmentView;
        this.r0 = Boolean.valueOf(z);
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
        kqb kqbVar;
        vl5 vl5Var;
        a aVar2;
        int i2;
        j25 j25Var = this.s0;
        Paint paint = j25Var.L;
        dr0 dr0Var = j25Var.E;
        if (!j25Var.f) {
            boolean z2 = j25Var.h;
            float f3 = j25Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                j25Var.n = f4;
                if (f4 > 3.0f) {
                    j25Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                j25Var.n = f5;
                if (f5 < 1.0f) {
                    j25Var.h = true;
                }
            }
        }
        if (j25Var.c.getLayoutManager() != null) {
            view = j25Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(j25Var.o0() + view.getBottom());
        }
        j25Var.r = round;
        FrameLayout n0 = j25Var.n0();
        int M = gl.M(16.0f) + n0.getBottom();
        float f6 = 1.0f - ((j25Var.r - M) / (j25Var.K - M));
        j25Var.w = f6;
        float f7 = 0.0f;
        j25Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = gl.M(16.0f) + n0.getBottom();
        int i3 = j25Var.r;
        if (i3 < M2) {
            j25Var.r = M2;
            i3 = M2;
        }
        float f8 = j25Var.y;
        j25Var.y = 0.0f;
        if (i3 < gl.M(30.0f) + M2) {
            j25Var.y = ((gl.M(30.0f) + M2) - j25Var.r) / gl.M(30.0f);
        }
        if (j25Var.I) {
            j25Var.y = 1.0f;
            j25Var.w = 1.0f;
        }
        if (f8 != j25Var.y) {
            j25Var.c.invalidate();
        }
        j25Var.r0(j25Var.w);
        int measuredHeight = n0.getMeasuredHeight();
        int i4 = j25Var.r;
        int measuredHeight2 = dr0Var.getMeasuredHeight();
        s76 s76Var = (s76) dr0Var.c;
        FrameLayout frameLayout = (FrameLayout) dr0Var.e;
        TextView textView = (TextView) dr0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) dr0Var.d;
        int M3 = gl.M(16.0f);
        float max = Math.max((((((measuredHeight - j25Var.J) - textView.getMeasuredHeight()) / 2.0f) + j25Var.J) - dr0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - j25Var.J)));
        dr0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + gl.M(16.0f) + gl.M(16.0f));
        float f9 = j25Var.w;
        float A = me4.A(1.0f, f9, 0.4f, 0.6f);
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
        s76Var.setAlpha(f10);
        if (j25Var.y0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            s76Var.setVisibility(i2);
        }
        j25Var.e.setAlpha(1.0f - j25Var.w);
        j25Var.e.setTranslationY((frameLayout2.getY() + dr0Var.getY()) - gl.M(30.0f));
        float M4 = gl.M(72.0f) - textView.getLeft();
        float f11 = j25Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!j25Var.y0()) {
            f7 = (1.0f - t43.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!j25Var.f) {
            invalidate();
        }
        j25Var.a.d(0, (-getMeasuredWidth()) * 0.1f * j25Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (j25Var.N) {
            int themedColor = j25Var.getThemedColor(pqb.a7);
            Paint paint2 = this.q0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j25Var.a.f);
        }
        int themedColor2 = j25Var.getThemedColor(pqb.j5);
        if (j25Var.N) {
            i = pqb.G6;
        } else {
            i = pqb.Kk;
        }
        int f12 = en2.f(f10, themedColor2, j25Var.getThemedColor(i));
        aVar = ((e) j25Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) j25Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        j25Var.q0(z);
        int i5 = pqb.Jk;
        kqbVar = ((e) j25Var).resourceProvider;
        setLightStatusBar(pqb.v(pqb.v0(i5, kqbVar), paint.getColor()));
        if (!j25Var.y0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), n0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && j25Var.l0()) {
            vl5Var = ((e) j25Var).parentLayout;
            ((ActionBarLayout) vl5Var).n(canvas, 255, n0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        j25 j25Var = this.s0;
        if (!j25Var.y0()) {
            aVar = ((e) j25Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) j25Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = gl.P;
                        if (plc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.p0 = true;
                        }
                    }
                    if (this.p0) {
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                            return dispatchTouchEvent;
                        }
                        this.p0 = false;
                        return dispatchTouchEvent;
                    }
                }
            }
            dr0 dr0Var = j25Var.E;
            float x = dr0Var.getX();
            FrameLayout frameLayout = (FrameLayout) dr0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) dr0Var.d;
            s76 s76Var = (s76) dr0Var.c;
            float x2 = s76Var.getX() + x;
            float y = s76Var.getY() + dr0Var.getY();
            RectF rectF2 = gl.P;
            rectF2.set(x2, y, s76Var.getMeasuredWidth() + x2, s76Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.n0) && !j25Var.c.J1 && (layout = s76Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && j25Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.n0 = false;
                            }
                        } else {
                            this.n0 = true;
                        }
                        s76Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + dr0Var.getX();
            float y2 = frameLayout2.getY() + dr0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.m0) && !j25Var.c.J1 && isClickable && j25Var.y < f) {
                motionEvent.offsetLocation(-x3, -y2);
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.m0 = false;
                    }
                } else {
                    this.m0 = true;
                }
                frameLayout2.dispatchTouchEvent(motionEvent);
                return true;
            }
            float x4 = frameLayout.getX() + dr0Var.getX();
            float y3 = frameLayout.getY() + dr0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.o0) && !j25Var.c.J1 && j25Var.y < f) {
                motionEvent.offsetLocation(-x4, -y3);
                if (motionEvent.getAction() == 0) {
                    this.o0 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.o0 = false;
                }
                frameLayout.dispatchTouchEvent(motionEvent);
                if (this.o0) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j25 j25Var = this.s0;
        if (view == j25Var.p0() && !j25Var.y0()) {
            canvas.save();
            canvas.clipRect(0, j25Var.n0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i25.onMeasure(int, int):void");
    }
}
