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
public final class ebb extends FrameLayout {
    public final byte a;
    public final Object b;

    public ebb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new v51(this);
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
                ibb ibbVar = (ibb) obj;
                if (ibbVar.E > 0.0f && ibbVar.s != null) {
                    ibbVar.w.reset();
                    float width = getWidth() / ibbVar.n.getWidth();
                    ibbVar.w.postScale(width, width);
                    ibbVar.r.setLocalMatrix(ibbVar.w);
                    ibbVar.s.setAlpha((int) (ibbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ibbVar.s);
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
                aib aibVar = (aib) obj;
                aibVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = aibVar.g0.c;
                float f4 = aibVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = aibVar.e.getTranslationX() + (f4 - f5) + aibVar.e.getPaddingLeft();
                float paddingTop = aibVar.e.getPaddingTop() + aibVar.e.getTop();
                float min = Math.min(aibVar.e.getTranslationX() + f4 + f5 + aibVar.e.getPaddingLeft(), aibVar.getWidth() - aibVar.d.getPaddingRight());
                float bottom = aibVar.e.getBottom();
                mn mnVar = aibVar.U;
                if (aibVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = mnVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    brb.F4.setBounds(i, (int) paddingTop, hm.L(32.0f) + i, (int) bottom);
                    brb.F4.setAlpha((int) (e * 255.0f));
                    brb.F4.draw(canvas);
                }
                mn mnVar2 = aibVar.V;
                if (aibVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = mnVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    brb.E4.setBounds(i2 - hm.L(32.0f), (int) paddingTop, i2, (int) bottom);
                    brb.E4.setAlpha((int) (e2 * 255.0f));
                    brb.E4.draw(canvas);
                }
                canvas.restore();
                if (aibVar.S.c < 1.0f) {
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
                    ((ibb) this.b).onBackPressed();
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
                float a = ((v51) this.b).a(0.03f);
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
        qm5 qm5Var;
        qm5 qm5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                stb stbVar = (stb) obj;
                aVar = ((e) stbVar).actionBar;
                if (view == aVar) {
                    qm5Var = ((e) stbVar).parentLayout;
                    if (qm5Var != null) {
                        qm5Var2 = ((e) stbVar).parentLayout;
                        aVar2 = ((e) stbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) stbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) qm5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                u2c u2cVar = (u2c) obj;
                if (view == u2cVar.b1 && u2cVar.isInPreviewMode()) {
                    qm5 parentLayout = u2cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (u2cVar.X * 255.0f), (int) (u2cVar.b1.getY() + u2cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((euc) obj).a && view.getTag() != euc.o0) {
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
                ldc ldcVar = (ldc) this.b;
                Drawable drawable = ldcVar.l1;
                drawable.setBounds(0, (int) ((ldcVar.q1 - ldcVar.t0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                ldc ldcVar = (ldc) obj;
                if (motionEvent.getAction() == 0 && ldcVar.q1 != 0 && motionEvent.getY() < ldcVar.q1) {
                    ldcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((euc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        int L2;
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                aib aibVar = (aib) obj;
                int i3 = aibVar.n;
                if (aibVar.h == 0) {
                    L = hm.L(8.0f);
                } else {
                    L = hm.L(6.66f);
                }
                int i4 = aibVar.n;
                if (aibVar.h == 0) {
                    L2 = hm.L(6.66f);
                } else {
                    L2 = hm.L(8.0f);
                }
                setPadding(i3, L, i4, L2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                stb stbVar = (stb) obj;
                aVar = ((e) stbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) stbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) stbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) stbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                stbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(stbVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((rac) obj).M.getLayoutParams()).topMargin = hm.L(16.0f) + hm.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((ldc) this.b).J && super.onTouchEvent(motionEvent)) {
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
                    ((rxc) this.b).k0(true);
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
                ((v51) this.b).c(z);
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
                seb sebVar = (seb) obj;
                if (getTranslationY() != f && sebVar.d1 != null) {
                    super.setTranslationY(f);
                    sebVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((ldc) obj).F0();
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
                aib aibVar = (aib) this.b;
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
                    if (aibVar.e != null) {
                        for (int i2 = 0; i2 < aibVar.e.getChildCount(); i2++) {
                            xhb xhbVar = aibVar.e;
                            if (z2) {
                                zhb zhbVar = (zhb) xhbVar.getChildAt(i2);
                                Drawable drawable = zhbVar.b;
                                if (drawable instanceof wm) {
                                    ((wm) drawable).b(zhbVar);
                                }
                                zhbVar.c = true;
                            } else {
                                zhb zhbVar2 = (zhb) xhbVar.getChildAt(i2);
                                Drawable drawable2 = zhbVar2.b;
                                if (drawable2 instanceof wm) {
                                    ((wm) drawable2).o(zhbVar2);
                                }
                                zhbVar2.c = false;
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

    public ebb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
