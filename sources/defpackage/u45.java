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
public final class u45 extends fp7 {
    public final Paint A0;
    public Boolean B0;
    public final v45 C0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public u45(v45 v45Var, Activity activity) {
        super(activity);
        this.C0 = v45Var;
        new Paint(1);
        this.A0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (ol.B(i) >= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.B0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        View view = this.C0.fragmentView;
        this.B0 = Boolean.valueOf(z);
        ol.n3(view, z);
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
        rtb rtbVar;
        qo5 qo5Var;
        a aVar2;
        int i2;
        v45 v45Var = this.C0;
        Paint paint = v45Var.L;
        as0 as0Var = v45Var.E;
        if (!v45Var.f) {
            boolean z2 = v45Var.h;
            float f3 = v45Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                v45Var.n = f4;
                if (f4 > 3.0f) {
                    v45Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                v45Var.n = f5;
                if (f5 < 1.0f) {
                    v45Var.h = true;
                }
            }
        }
        if (v45Var.c.getLayoutManager() != null) {
            view = v45Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(v45Var.q0() + view.getBottom());
        }
        v45Var.r = round;
        FrameLayout p0 = v45Var.p0();
        int M = ol.M(16.0f) + p0.getBottom();
        float f6 = 1.0f - ((v45Var.r - M) / (v45Var.K - M));
        v45Var.w = f6;
        float f7 = 0.0f;
        v45Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = ol.M(16.0f) + p0.getBottom();
        int i3 = v45Var.r;
        if (i3 < M2) {
            v45Var.r = M2;
            i3 = M2;
        }
        float f8 = v45Var.y;
        v45Var.y = 0.0f;
        if (i3 < ol.M(30.0f) + M2) {
            v45Var.y = ((ol.M(30.0f) + M2) - v45Var.r) / ol.M(30.0f);
        }
        if (v45Var.I) {
            v45Var.y = 1.0f;
            v45Var.w = 1.0f;
        }
        if (f8 != v45Var.y) {
            v45Var.c.invalidate();
        }
        v45Var.t0(v45Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i4 = v45Var.r;
        int measuredHeight2 = as0Var.getMeasuredHeight();
        ma6 ma6Var = (ma6) as0Var.c;
        FrameLayout frameLayout = (FrameLayout) as0Var.e;
        TextView textView = (TextView) as0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) as0Var.d;
        int M3 = ol.M(16.0f);
        float max = Math.max((((((measuredHeight - v45Var.J) - textView.getMeasuredHeight()) / 2.0f) + v45Var.J) - as0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - v45Var.J)));
        as0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + ol.M(16.0f) + ol.M(16.0f));
        float f9 = v45Var.w;
        float A = ig4.A(1.0f, f9, 0.4f, 0.6f);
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
        ma6Var.setAlpha(f10);
        if (v45Var.z0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            ma6Var.setVisibility(i2);
        }
        v45Var.e.setAlpha(1.0f - v45Var.w);
        v45Var.e.setTranslationY((frameLayout2.getY() + as0Var.getY()) - ol.M(30.0f));
        float M4 = ol.M(72.0f) - textView.getLeft();
        float f11 = v45Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!v45Var.z0()) {
            f7 = (1.0f - j63.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!v45Var.f) {
            invalidate();
        }
        v45Var.a.d(0, (-getMeasuredWidth()) * 0.1f * v45Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (v45Var.N) {
            int themedColor = v45Var.getThemedColor(wtb.a7);
            Paint paint2 = this.A0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v45Var.a.f);
        }
        int themedColor2 = v45Var.getThemedColor(wtb.j5);
        if (v45Var.N) {
            i = wtb.G6;
        } else {
            i = wtb.Kk;
        }
        int f12 = lo2.f(f10, themedColor2, v45Var.getThemedColor(i));
        aVar = ((e) v45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) v45Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        v45Var.s0(z);
        int i5 = wtb.Jk;
        rtbVar = ((e) v45Var).resourceProvider;
        setLightStatusBar(wtb.v(wtb.v0(i5, rtbVar), paint.getColor()));
        if (!v45Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && v45Var.n0()) {
            qo5Var = ((e) v45Var).parentLayout;
            ((ActionBarLayout) qo5Var).n(canvas, 255, p0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        v45 v45Var = this.C0;
        if (!v45Var.z0()) {
            aVar = ((e) v45Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) v45Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = ol.P;
                        if (yoc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.z0 = true;
                        }
                    }
                    if (this.z0) {
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                            return dispatchTouchEvent;
                        }
                        this.z0 = false;
                        return dispatchTouchEvent;
                    }
                }
            }
            as0 as0Var = v45Var.E;
            float x = as0Var.getX();
            FrameLayout frameLayout = (FrameLayout) as0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) as0Var.d;
            ma6 ma6Var = (ma6) as0Var.c;
            float x2 = ma6Var.getX() + x;
            float y = ma6Var.getY() + as0Var.getY();
            RectF rectF2 = ol.P;
            rectF2.set(x2, y, ma6Var.getMeasuredWidth() + x2, ma6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.x0) && !v45Var.c.J1 && (layout = ma6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && v45Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.x0 = false;
                            }
                        } else {
                            this.x0 = true;
                        }
                        ma6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + as0Var.getX();
            float y2 = frameLayout2.getY() + as0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.w0) && !v45Var.c.J1 && isClickable && v45Var.y < f) {
                motionEvent.offsetLocation(-x3, -y2);
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.w0 = false;
                    }
                } else {
                    this.w0 = true;
                }
                frameLayout2.dispatchTouchEvent(motionEvent);
                return true;
            }
            float x4 = frameLayout.getX() + as0Var.getX();
            float y3 = frameLayout.getY() + as0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.y0) && !v45Var.c.J1 && v45Var.y < f) {
                motionEvent.offsetLocation(-x4, -y3);
                if (motionEvent.getAction() == 0) {
                    this.y0 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.y0 = false;
                }
                frameLayout.dispatchTouchEvent(motionEvent);
                if (this.y0) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v45 v45Var = this.C0;
        if (view == v45Var.r0() && !v45Var.z0()) {
            canvas.save();
            canvas.clipRect(0, v45Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u45.onMeasure(int, int):void");
    }
}
