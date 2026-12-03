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
public final class aeb extends FrameLayout {
    public final byte a;
    public final Object b;

    public aeb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new t51(this);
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
                eeb eebVar = (eeb) obj;
                if (eebVar.E > 0.0f && eebVar.s != null) {
                    eebVar.w.reset();
                    float width = getWidth() / eebVar.n.getWidth();
                    eebVar.w.postScale(width, width);
                    eebVar.r.setLocalMatrix(eebVar.w);
                    eebVar.s.setAlpha((int) (eebVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), eebVar.s);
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
                vkb vkbVar = (vkb) obj;
                vkbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = vkbVar.g0.c;
                float f4 = vkbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = vkbVar.e.getTranslationX() + (f4 - f5) + vkbVar.e.getPaddingLeft();
                float paddingTop = vkbVar.e.getPaddingTop() + vkbVar.e.getTop();
                float min = Math.min(vkbVar.e.getTranslationX() + f4 + f5 + vkbVar.e.getPaddingLeft(), vkbVar.getWidth() - vkbVar.d.getPaddingRight());
                float bottom = vkbVar.e.getBottom();
                tm tmVar = vkbVar.U;
                if (vkbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = tmVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    wtb.F4.setBounds(i, (int) paddingTop, ol.M(32.0f) + i, (int) bottom);
                    wtb.F4.setAlpha((int) (e * 255.0f));
                    wtb.F4.draw(canvas);
                }
                tm tmVar2 = vkbVar.V;
                if (vkbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = tmVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    wtb.E4.setBounds(i2 - ol.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    wtb.E4.setAlpha((int) (e2 * 255.0f));
                    wtb.E4.draw(canvas);
                }
                canvas.restore();
                if (vkbVar.S.c < 1.0f) {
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
                    ((eeb) this.b).onBackPressed();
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
                float a = ((t51) this.b).a(0.03f);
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
        qo5 qo5Var;
        qo5 qo5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                mwb mwbVar = (mwb) obj;
                aVar = ((e) mwbVar).actionBar;
                if (view == aVar) {
                    qo5Var = ((e) mwbVar).parentLayout;
                    if (qo5Var != null) {
                        qo5Var2 = ((e) mwbVar).parentLayout;
                        aVar2 = ((e) mwbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) mwbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) qo5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                q5c q5cVar = (q5c) obj;
                if (view == q5cVar.b1 && q5cVar.isInPreviewMode()) {
                    qo5 parentLayout = q5cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (q5cVar.X * 255.0f), (int) (q5cVar.b1.getY() + q5cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((exc) obj).a && view.getTag() != exc.o0) {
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
                igc igcVar = (igc) this.b;
                Drawable drawable = igcVar.h1;
                drawable.setBounds(0, (int) ((igcVar.m1 - igcVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                igc igcVar = (igc) obj;
                if (motionEvent.getAction() == 0 && igcVar.m1 != 0 && motionEvent.getY() < igcVar.m1) {
                    igcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((exc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                vkb vkbVar = (vkb) obj;
                int i3 = vkbVar.n;
                if (vkbVar.h == 0) {
                    M = ol.M(8.0f);
                } else {
                    M = ol.M(6.66f);
                }
                int i4 = vkbVar.n;
                if (vkbVar.h == 0) {
                    M2 = ol.M(6.66f);
                } else {
                    M2 = ol.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                mwb mwbVar = (mwb) obj;
                aVar = ((e) mwbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) mwbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) mwbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) mwbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                mwbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(mwbVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((odc) obj).M.getLayoutParams()).topMargin = ol.M(16.0f) + ol.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((igc) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((r0d) this.b).k0(true);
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
                ((t51) this.b).c(z);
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
                nhb nhbVar = (nhb) obj;
                if (getTranslationY() != f && nhbVar.d1 != null) {
                    super.setTranslationY(f);
                    nhbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((igc) obj).z0();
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
                vkb vkbVar = (vkb) this.b;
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
                    if (vkbVar.e != null) {
                        for (int i2 = 0; i2 < vkbVar.e.getChildCount(); i2++) {
                            skb skbVar = vkbVar.e;
                            if (z2) {
                                ukb ukbVar = (ukb) skbVar.getChildAt(i2);
                                Drawable drawable = ukbVar.b;
                                if (drawable instanceof dm) {
                                    ((dm) drawable).b(ukbVar);
                                }
                                ukbVar.c = true;
                            } else {
                                ukb ukbVar2 = (ukb) skbVar.getChildAt(i2);
                                Drawable drawable2 = ukbVar2.b;
                                if (drawable2 instanceof dm) {
                                    ((dm) drawable2).o(ukbVar2);
                                }
                                ukbVar2.c = false;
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

    public aeb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
