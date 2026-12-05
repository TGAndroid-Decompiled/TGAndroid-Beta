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
public final class e55 extends rp7 {
    public final Paint A0;
    public Boolean B0;
    public final f55 C0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public e55(f55 f55Var, Activity activity) {
        super(activity);
        this.C0 = f55Var;
        new Paint(1);
        this.A0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z;
        if (pl.B(i) >= 0.721f) {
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
        pl.o3(view, z);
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
        hvb hvbVar;
        zo5 zo5Var;
        a aVar2;
        int i2;
        f55 f55Var = this.C0;
        Paint paint = f55Var.L;
        bs0 bs0Var = f55Var.E;
        if (!f55Var.f) {
            boolean z2 = f55Var.h;
            float f3 = f55Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                f55Var.n = f4;
                if (f4 > 3.0f) {
                    f55Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                f55Var.n = f5;
                if (f5 < 1.0f) {
                    f55Var.h = true;
                }
            }
        }
        if (f55Var.c.getLayoutManager() != null) {
            view = f55Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(f55Var.q0() + view.getBottom());
        }
        f55Var.r = round;
        FrameLayout p0 = f55Var.p0();
        int M = pl.M(16.0f) + p0.getBottom();
        float f6 = 1.0f - ((f55Var.r - M) / (f55Var.K - M));
        f55Var.w = f6;
        float f7 = 0.0f;
        f55Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = pl.M(16.0f) + p0.getBottom();
        int i3 = f55Var.r;
        if (i3 < M2) {
            f55Var.r = M2;
            i3 = M2;
        }
        float f8 = f55Var.y;
        f55Var.y = 0.0f;
        if (i3 < pl.M(30.0f) + M2) {
            f55Var.y = ((pl.M(30.0f) + M2) - f55Var.r) / pl.M(30.0f);
        }
        if (f55Var.I) {
            f55Var.y = 1.0f;
            f55Var.w = 1.0f;
        }
        if (f8 != f55Var.y) {
            f55Var.c.invalidate();
        }
        f55Var.t0(f55Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i4 = f55Var.r;
        int measuredHeight2 = bs0Var.getMeasuredHeight();
        ya6 ya6Var = (ya6) bs0Var.c;
        FrameLayout frameLayout = (FrameLayout) bs0Var.e;
        TextView textView = (TextView) bs0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) bs0Var.d;
        int M3 = pl.M(16.0f);
        float max = Math.max((((((measuredHeight - f55Var.J) - textView.getMeasuredHeight()) / 2.0f) + f55Var.J) - bs0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - f55Var.J)));
        bs0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + pl.M(16.0f) + pl.M(16.0f));
        float f9 = f55Var.w;
        float A = tg4.A(1.0f, f9, 0.4f, 0.6f);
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
        ya6Var.setAlpha(f10);
        if (f55Var.z0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            ya6Var.setVisibility(i2);
        }
        f55Var.e.setAlpha(1.0f - f55Var.w);
        f55Var.e.setTranslationY((frameLayout2.getY() + bs0Var.getY()) - pl.M(30.0f));
        float M4 = pl.M(72.0f) - textView.getLeft();
        float f11 = f55Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!f55Var.z0()) {
            f7 = (1.0f - j63.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!f55Var.f) {
            invalidate();
        }
        f55Var.a.d(0, (-getMeasuredWidth()) * 0.1f * f55Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (f55Var.N) {
            int themedColor = f55Var.getThemedColor(lvb.a7);
            Paint paint2 = this.A0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), f55Var.a.f);
        }
        int themedColor2 = f55Var.getThemedColor(lvb.j5);
        if (f55Var.N) {
            i = lvb.G6;
        } else {
            i = lvb.Kk;
        }
        int f12 = mo2.f(f10, themedColor2, f55Var.getThemedColor(i));
        aVar = ((e) f55Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) f55Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        f55Var.s0(z);
        int i5 = lvb.Jk;
        hvbVar = ((e) f55Var).resourceProvider;
        setLightStatusBar(lvb.v(lvb.v0(i5, hvbVar), paint.getColor()));
        if (!f55Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && f55Var.n0()) {
            zo5Var = ((e) f55Var).parentLayout;
            ((ActionBarLayout) zo5Var).n(canvas, 255, p0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        f55 f55Var = this.C0;
        if (!f55Var.z0()) {
            aVar = ((e) f55Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) f55Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = pl.P;
                        if (pqc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
            bs0 bs0Var = f55Var.E;
            float x = bs0Var.getX();
            FrameLayout frameLayout = (FrameLayout) bs0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) bs0Var.d;
            ya6 ya6Var = (ya6) bs0Var.c;
            float x2 = ya6Var.getX() + x;
            float y = ya6Var.getY() + bs0Var.getY();
            RectF rectF2 = pl.P;
            rectF2.set(x2, y, ya6Var.getMeasuredWidth() + x2, ya6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.x0) && !f55Var.c.J1 && (layout = ya6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && f55Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.x0 = false;
                            }
                        } else {
                            this.x0 = true;
                        }
                        ya6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + bs0Var.getX();
            float y2 = frameLayout2.getY() + bs0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.w0) && !f55Var.c.J1 && isClickable && f55Var.y < f) {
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
            float x4 = frameLayout.getX() + bs0Var.getX();
            float y3 = frameLayout.getY() + bs0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.y0) && !f55Var.c.J1 && f55Var.y < f) {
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
        f55 f55Var = this.C0;
        if (view == f55Var.r0() && !f55Var.z0()) {
            canvas.save();
            canvas.clipRect(0, f55Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e55.onMeasure(int, int):void");
    }
}
