package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ecb extends FrameLayout {
    public final byte a;
    public final Object b;

    public ecb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new w41(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                icb icbVar = (icb) obj;
                if (icbVar.E > 0.0f && icbVar.s != null) {
                    icbVar.w.reset();
                    float width = getWidth() / icbVar.n.getWidth();
                    icbVar.w.postScale(width, width);
                    icbVar.r.setLocalMatrix(icbVar.w);
                    icbVar.s.setAlpha((int) (icbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), icbVar.s);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas2);
                return;
            case 1:
            default:
                super.dispatchDraw(canvas);
                return;
            case 2:
                xib xibVar = (xib) obj;
                xibVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = xibVar.g0.c;
                float f4 = xibVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = xibVar.e.getTranslationX() + (f4 - f5) + xibVar.e.getPaddingLeft();
                float paddingTop = xibVar.e.getPaddingTop() + xibVar.e.getTop();
                float min = Math.min(xibVar.e.getTranslationX() + f4 + f5 + xibVar.e.getPaddingLeft(), xibVar.getWidth() - xibVar.d.getPaddingRight());
                float bottom = xibVar.e.getBottom();
                mm mmVar = xibVar.U;
                if (xibVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = mmVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    xrb.F4.setBounds(i, (int) paddingTop, hl.M(32.0f) + i, (int) bottom);
                    xrb.F4.setAlpha((int) (e * 255.0f));
                    xrb.F4.draw(canvas);
                }
                mm mmVar2 = xibVar.V;
                if (xibVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = mmVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    xrb.E4.setBounds(i2 - hl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    xrb.E4.setAlpha((int) (e2 * 255.0f));
                    xrb.E4.draw(canvas);
                }
                canvas.restore();
                if (xibVar.S.c < 1.0f) {
                    canvas.restore();
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((icb) this.b).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((w41) this.b).a(0.03f);
                canvas.save();
                canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
                super.draw(canvas);
                canvas.restore();
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        zm5 zm5Var;
        zm5 zm5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                nub nubVar = (nub) obj;
                aVar = ((e) nubVar).actionBar;
                if (view == aVar) {
                    zm5Var = ((e) nubVar).parentLayout;
                    if (zm5Var != null) {
                        zm5Var2 = ((e) nubVar).parentLayout;
                        aVar2 = ((e) nubVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) nubVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) zm5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                r3c r3cVar = (r3c) obj;
                if (view == r3cVar.b1 && r3cVar.isInPreviewMode()) {
                    zm5 parentLayout = r3cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (r3cVar.X * 255.0f), (int) (r3cVar.b1.getY() + r3cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((fvc) obj).a && view.getTag() != fvc.o0) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 7:
                hec hecVar = (hec) this.b;
                Drawable drawable = hecVar.l1;
                drawable.setBounds(0, (int) ((hecVar.q1 - hecVar.t0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                hec hecVar = (hec) obj;
                if (motionEvent.getAction() == 0 && hecVar.q1 != 0 && motionEvent.getY() < hecVar.q1) {
                    hecVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((fvc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                xib xibVar = (xib) obj;
                int i3 = xibVar.n;
                if (xibVar.h == 0) {
                    M = hl.M(8.0f);
                } else {
                    M = hl.M(6.66f);
                }
                int i4 = xibVar.n;
                if (xibVar.h == 0) {
                    M2 = hl.M(6.66f);
                } else {
                    M2 = hl.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                nub nubVar = (nub) obj;
                aVar = ((e) nubVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) nubVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) nubVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) nubVar.p0.getLayoutParams()).topMargin = measuredHeight;
                nubVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(nubVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((nbc) obj).M.getLayoutParams()).topMargin = hl.M(16.0f) + hl.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((hec) this.b).J && super.onTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 9:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((syc) this.b).j0(true);
                    return;
                }
                return;
            default:
                super.onWindowFocusChanged(z);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 5:
                super.setPressed(z);
                ((w41) this.b).c(z);
                return;
            default:
                super.setPressed(z);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                qfb qfbVar = (qfb) obj;
                if (getTranslationY() != f && qfbVar.d1 != null) {
                    super.setTranslationY(f);
                    qfbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((hec) obj).F0();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 2:
                xib xibVar = (xib) this.b;
                if (getVisibility() == i) {
                    z = true;
                } else {
                    z = false;
                }
                super.setVisibility(i);
                if (!z) {
                    if (i == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (xibVar.e != null) {
                        for (int i2 = 0; i2 < xibVar.e.getChildCount(); i2++) {
                            uib uibVar = xibVar.e;
                            if (z2) {
                                wib wibVar = (wib) uibVar.getChildAt(i2);
                                Drawable drawable = wibVar.b;
                                if (drawable instanceof wl) {
                                    ((wl) drawable).b(wibVar);
                                }
                                wibVar.c = true;
                            } else {
                                wib wibVar2 = (wib) uibVar.getChildAt(i2);
                                Drawable drawable2 = wibVar2.b;
                                if (drawable2 instanceof wl) {
                                    ((wl) drawable2).o(wibVar2);
                                }
                                wibVar2.c = false;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public ecb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
