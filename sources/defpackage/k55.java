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
public final class k55 extends xp7 {
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final Paint g0;
    public Boolean h0;
    public final l55 i0;

    public k55(l55 l55Var, Activity activity) {
        super(activity);
        this.i0 = l55Var;
        new Paint(1);
        this.g0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (ul.B(i) >= 0.721f) {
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
        ul.o3(view, z);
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
        nvb nvbVar;
        fp5 fp5Var;
        a aVar2;
        int i2;
        l55 l55Var = this.i0;
        Paint paint = l55Var.L;
        gs0 gs0Var = l55Var.E;
        if (!l55Var.f) {
            boolean z2 = l55Var.h;
            float f3 = l55Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                l55Var.n = f4;
                if (f4 > 3.0f) {
                    l55Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                l55Var.n = f5;
                if (f5 < 1.0f) {
                    l55Var.h = true;
                }
            }
        }
        if (l55Var.c.getLayoutManager() != null) {
            view = l55Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(l55Var.q0() + view.getBottom());
        }
        l55Var.r = round;
        FrameLayout p0 = l55Var.p0();
        int M = ul.M(16.0f) + p0.getBottom();
        float f6 = 1.0f - ((l55Var.r - M) / (l55Var.K - M));
        l55Var.w = f6;
        float f7 = 0.0f;
        l55Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = ul.M(16.0f) + p0.getBottom();
        int i3 = l55Var.r;
        if (i3 < M2) {
            l55Var.r = M2;
            i3 = M2;
        }
        float f8 = l55Var.y;
        l55Var.y = 0.0f;
        if (i3 < ul.M(30.0f) + M2) {
            l55Var.y = ((ul.M(30.0f) + M2) - l55Var.r) / ul.M(30.0f);
        }
        if (l55Var.I) {
            l55Var.y = 1.0f;
            l55Var.w = 1.0f;
        }
        if (f8 != l55Var.y) {
            l55Var.c.invalidate();
        }
        l55Var.t0(l55Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i4 = l55Var.r;
        int measuredHeight2 = gs0Var.getMeasuredHeight();
        db6 db6Var = (db6) gs0Var.c;
        FrameLayout frameLayout = (FrameLayout) gs0Var.e;
        TextView textView = (TextView) gs0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) gs0Var.d;
        int M3 = ul.M(16.0f);
        float max = Math.max((((((measuredHeight - l55Var.J) - textView.getMeasuredHeight()) / 2.0f) + l55Var.J) - gs0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - l55Var.J)));
        gs0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + ul.M(16.0f) + ul.M(16.0f));
        float f9 = l55Var.w;
        float A = xg4.A(1.0f, f9, 0.4f, 0.6f);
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
        db6Var.setAlpha(f10);
        if (l55Var.z0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            db6Var.setVisibility(i2);
        }
        l55Var.e.setAlpha(1.0f - l55Var.w);
        l55Var.e.setTranslationY((frameLayout2.getY() + gs0Var.getY()) - ul.M(30.0f));
        float M4 = ul.M(72.0f) - textView.getLeft();
        float f11 = l55Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!l55Var.z0()) {
            f7 = (1.0f - n63.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!l55Var.f) {
            invalidate();
        }
        l55Var.a.d(0, (-getMeasuredWidth()) * 0.1f * l55Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (l55Var.N) {
            int themedColor = l55Var.getThemedColor(svb.a7);
            Paint paint2 = this.g0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), l55Var.a.f);
        }
        int themedColor2 = l55Var.getThemedColor(svb.j5);
        if (l55Var.N) {
            i = svb.G6;
        } else {
            i = svb.Ik;
        }
        int f12 = qo2.f(f10, themedColor2, l55Var.getThemedColor(i));
        aVar = ((e) l55Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) l55Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        l55Var.s0(z);
        int i5 = svb.Hk;
        nvbVar = ((e) l55Var).resourceProvider;
        setLightStatusBar(svb.v(svb.w0(i5, nvbVar), paint.getColor()));
        if (!l55Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && l55Var.n0()) {
            fp5Var = ((e) l55Var).parentLayout;
            ((ActionBarLayout) fp5Var).n(canvas, 255, p0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        l55 l55Var = this.i0;
        if (!l55Var.z0()) {
            aVar = ((e) l55Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) l55Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = ul.P;
                        if (wqc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
            gs0 gs0Var = l55Var.E;
            float x = gs0Var.getX();
            FrameLayout frameLayout = (FrameLayout) gs0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) gs0Var.d;
            db6 db6Var = (db6) gs0Var.c;
            float x2 = db6Var.getX() + x;
            float y = db6Var.getY() + gs0Var.getY();
            RectF rectF2 = ul.P;
            rectF2.set(x2, y, db6Var.getMeasuredWidth() + x2, db6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.d0) && !l55Var.c.J1 && (layout = db6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && l55Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.d0 = false;
                            }
                        } else {
                            this.d0 = true;
                        }
                        db6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + gs0Var.getX();
            float y2 = frameLayout2.getY() + gs0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.c0) && !l55Var.c.J1 && isClickable && l55Var.y < f) {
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
            float x4 = frameLayout.getX() + gs0Var.getX();
            float y3 = frameLayout.getY() + gs0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.e0) && !l55Var.c.J1 && l55Var.y < f) {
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
        l55 l55Var = this.i0;
        if (view == l55Var.r0() && !l55Var.z0()) {
            canvas.save();
            canvas.clipRect(0, l55Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k55.onMeasure(int, int):void");
    }
}
