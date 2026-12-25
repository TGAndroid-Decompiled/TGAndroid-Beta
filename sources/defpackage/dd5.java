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
public final class dd5 extends uy7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final ed5 m0;

    public dd5(ed5 ed5Var, Activity activity) {
        super(activity);
        this.m0 = ed5Var;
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
        z6c z6cVar;
        dx5 dx5Var;
        a aVar2;
        int i2;
        ed5 ed5Var = this.m0;
        Paint paint = ed5Var.O;
        zt0 zt0Var = ed5Var.H;
        if (!ed5Var.f) {
            boolean z2 = ed5Var.h;
            float f3 = ed5Var.n;
            if (z2) {
                float f4 = f3 + 0.016f;
                ed5Var.n = f4;
                if (f4 > 3.0f) {
                    ed5Var.h = false;
                }
            } else {
                float f5 = f3 - 0.016f;
                ed5Var.n = f5;
                if (f5 < 1.0f) {
                    ed5Var.h = true;
                }
            }
        }
        if (ed5Var.c.getLayoutManager() != null) {
            view = ed5Var.c.getLayoutManager().m(0);
        } else {
            view = null;
        }
        if (view == null) {
            round = 0;
        } else {
            round = Math.round(ed5Var.y0() + view.getBottom());
        }
        ed5Var.r = round;
        FrameLayout x0 = ed5Var.x0();
        int M = cn.M(16.0f) + x0.getBottom();
        float f6 = 1.0f - ((ed5Var.r - M) / (ed5Var.N - M));
        ed5Var.w = f6;
        float f7 = 0.0f;
        ed5Var.w = Utilities.i(f6, 1.0f, 0.0f);
        int M2 = cn.M(16.0f) + x0.getBottom();
        int i3 = ed5Var.r;
        if (i3 < M2) {
            ed5Var.r = M2;
            i3 = M2;
        }
        float f8 = ed5Var.y;
        ed5Var.y = 0.0f;
        if (i3 < cn.M(30.0f) + M2) {
            ed5Var.y = ((cn.M(30.0f) + M2) - ed5Var.r) / cn.M(30.0f);
        }
        if (ed5Var.L) {
            ed5Var.y = 1.0f;
            ed5Var.w = 1.0f;
        }
        if (f8 != ed5Var.y) {
            ed5Var.c.invalidate();
        }
        ed5Var.B0(ed5Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i4 = ed5Var.r;
        int measuredHeight2 = zt0Var.getMeasuredHeight();
        tj6 tj6Var = (tj6) zt0Var.c;
        FrameLayout frameLayout = (FrameLayout) zt0Var.e;
        TextView textView = (TextView) zt0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) zt0Var.d;
        int M3 = cn.M(16.0f);
        float max = Math.max((((((measuredHeight - ed5Var.M) - textView.getMeasuredHeight()) / 2.0f) + ed5Var.M) - zt0Var.getTop()) - textView.getTop(), M3 + (i4 - ((measuredHeight2 + measuredHeight) - ed5Var.M)));
        zt0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + cn.M(16.0f) + cn.M(16.0f));
        float f9 = ed5Var.w;
        float z3 = pl4.z(1.0f, f9, 0.4f, 0.6f);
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
        tj6Var.setAlpha(f10);
        if (ed5Var.H0()) {
            if (f10 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            frameLayout2.setVisibility(i2);
            frameLayout.setVisibility(i2);
            tj6Var.setVisibility(i2);
        }
        ed5Var.e.setAlpha(1.0f - ed5Var.w);
        ed5Var.e.setTranslationY((frameLayout2.getY() + zt0Var.getY()) - cn.M(30.0f));
        float M4 = cn.M(72.0f) - textView.getLeft();
        float f11 = ed5Var.w;
        if (f11 > 0.3f) {
            f2 = (f11 - 0.3f) / 0.7f;
        } else {
            f2 = 0.0f;
        }
        if (!ed5Var.H0()) {
            f7 = (1.0f - k93.h.getInterpolation(1.0f - f2)) * M4;
        }
        textView.setTranslationX(f7);
        if (!ed5Var.f) {
            invalidate();
        }
        ed5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * ed5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (ed5Var.Q) {
            int themedColor = ed5Var.getThemedColor(d7c.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ed5Var.a.f);
        }
        int themedColor2 = ed5Var.getThemedColor(d7c.d5);
        if (ed5Var.Q) {
            i = d7c.A6;
        } else {
            i = d7c.Ck;
        }
        int f12 = mr2.f(f10, themedColor2, ed5Var.getThemedColor(i));
        aVar = ((e) ed5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) ed5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f12);
        }
        textView.setTextColor(f12);
        paint.setAlpha((int) ((1.0f - f10) * 255.0f));
        if (paint.getAlpha() > 0) {
            z = true;
        } else {
            z = false;
        }
        ed5Var.A0(z);
        int i5 = d7c.Bk;
        z6cVar = ((e) ed5Var).resourceProvider;
        setLightStatusBar(d7c.s(d7c.u0(i5, z6cVar), paint.getColor()));
        if (!ed5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f10 <= 0.01f && ed5Var.v0()) {
            dx5Var = ((e) ed5Var).parentLayout;
            ((ActionBarLayout) dx5Var).o(canvas, 255, x0.getMeasuredHeight());
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        ed5 ed5Var = this.m0;
        if (!ed5Var.H0()) {
            aVar = ((e) ed5Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) ed5Var).actionBar;
                ImageView backButton = aVar2.getBackButton();
                if (backButton != null && backButton.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        RectF rectF = cn.P;
                        if (r4d.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
            zt0 zt0Var = ed5Var.H;
            float x = zt0Var.getX();
            FrameLayout frameLayout = (FrameLayout) zt0Var.e;
            FrameLayout frameLayout2 = (FrameLayout) zt0Var.d;
            tj6 tj6Var = (tj6) zt0Var.c;
            float x2 = tj6Var.getX() + x;
            float y = tj6Var.getY() + zt0Var.getY();
            RectF rectF2 = cn.P;
            rectF2.set(x2, y, tj6Var.getMeasuredWidth() + x2, tj6Var.getMeasuredHeight() + y);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.h0) && !ed5Var.c.M1 && (layout = tj6Var.getLayout()) != null) {
                CharSequence text = layout.getText();
                f = 1.0f;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0 && ed5Var.y < 1.0f) {
                        motionEvent.offsetLocation(-x2, -y);
                        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                this.h0 = false;
                            }
                        } else {
                            this.h0 = true;
                        }
                        tj6Var.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
            } else {
                f = 1.0f;
            }
            float x3 = frameLayout2.getX() + zt0Var.getX();
            float y2 = frameLayout2.getY() + zt0Var.getY();
            boolean isClickable = frameLayout2.isClickable();
            rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !ed5Var.c.M1 && isClickable && ed5Var.y < f) {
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
            float x4 = frameLayout.getX() + zt0Var.getX();
            float y3 = frameLayout.getY() + zt0Var.getY();
            rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
            if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !ed5Var.c.M1 && ed5Var.y < f) {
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
        ed5 ed5Var = this.m0;
        if (view == ed5Var.z0() && !ed5Var.H0()) {
            canvas.save();
            canvas.clipRect(0, ed5Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.onMeasure(int, int):void");
    }
}
