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
public final class hdb extends FrameLayout {
    public final byte a;
    public final Object b;

    public hdb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new h51(this);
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
                ldb ldbVar = (ldb) obj;
                if (ldbVar.E > 0.0f && ldbVar.s != null) {
                    ldbVar.w.reset();
                    float width = getWidth() / ldbVar.n.getWidth();
                    ldbVar.w.postScale(width, width);
                    ldbVar.r.setLocalMatrix(ldbVar.w);
                    ldbVar.s.setAlpha((int) (ldbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ldbVar.s);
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
                ckb ckbVar = (ckb) obj;
                ckbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = ckbVar.g0.c;
                float f4 = ckbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = ckbVar.e.getTranslationX() + (f4 - f5) + ckbVar.e.getPaddingLeft();
                float paddingTop = ckbVar.e.getPaddingTop() + ckbVar.e.getTop();
                float min = Math.min(ckbVar.e.getTranslationX() + f4 + f5 + ckbVar.e.getPaddingLeft(), ckbVar.getWidth() - ckbVar.d.getPaddingRight());
                float bottom = ckbVar.e.getBottom();
                lm lmVar = ckbVar.U;
                if (ckbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = lmVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    ctb.F4.setBounds(i, (int) paddingTop, gl.M(32.0f) + i, (int) bottom);
                    ctb.F4.setAlpha((int) (e * 255.0f));
                    ctb.F4.draw(canvas);
                }
                lm lmVar2 = ckbVar.V;
                if (ckbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = lmVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    ctb.E4.setBounds(i2 - gl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    ctb.E4.setAlpha((int) (e2 * 255.0f));
                    ctb.E4.draw(canvas);
                }
                canvas.restore();
                if (ckbVar.S.c < 1.0f) {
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
                    ((ldb) this.b).onBackPressed();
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
                float a = ((h51) this.b).a(0.03f);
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
        xn5 xn5Var;
        xn5 xn5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                svb svbVar = (svb) obj;
                aVar = ((e) svbVar).actionBar;
                if (view == aVar) {
                    xn5Var = ((e) svbVar).parentLayout;
                    if (xn5Var != null) {
                        xn5Var2 = ((e) svbVar).parentLayout;
                        aVar2 = ((e) svbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) svbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) xn5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                w4c w4cVar = (w4c) obj;
                if (view == w4cVar.b1 && w4cVar.isInPreviewMode()) {
                    xn5 parentLayout = w4cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (w4cVar.X * 255.0f), (int) (w4cVar.b1.getY() + w4cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((iwc) obj).a && view.getTag() != iwc.o0) {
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
                mfc mfcVar = (mfc) this.b;
                Drawable drawable = mfcVar.h1;
                drawable.setBounds(0, (int) ((mfcVar.m1 - mfcVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                mfc mfcVar = (mfc) obj;
                if (motionEvent.getAction() == 0 && mfcVar.m1 != 0 && motionEvent.getY() < mfcVar.m1) {
                    mfcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((iwc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                ckb ckbVar = (ckb) obj;
                int i3 = ckbVar.n;
                if (ckbVar.h == 0) {
                    M = gl.M(8.0f);
                } else {
                    M = gl.M(6.66f);
                }
                int i4 = ckbVar.n;
                if (ckbVar.h == 0) {
                    M2 = gl.M(6.66f);
                } else {
                    M2 = gl.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                svb svbVar = (svb) obj;
                aVar = ((e) svbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) svbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) svbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) svbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                svbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(svbVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((scc) obj).M.getLayoutParams()).topMargin = gl.M(16.0f) + gl.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((mfc) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((vzc) this.b).j0(true);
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
                ((h51) this.b).c(z);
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
                ugb ugbVar = (ugb) obj;
                if (getTranslationY() != f && ugbVar.d1 != null) {
                    super.setTranslationY(f);
                    ugbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((mfc) obj).z0();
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
                ckb ckbVar = (ckb) this.b;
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
                    if (ckbVar.e != null) {
                        for (int i2 = 0; i2 < ckbVar.e.getChildCount(); i2++) {
                            zjb zjbVar = ckbVar.e;
                            if (z2) {
                                bkb bkbVar = (bkb) zjbVar.getChildAt(i2);
                                Drawable drawable = bkbVar.b;
                                if (drawable instanceof vl) {
                                    ((vl) drawable).b(bkbVar);
                                }
                                bkbVar.c = true;
                            } else {
                                bkb bkbVar2 = (bkb) zjbVar.getChildAt(i2);
                                Drawable drawable2 = bkbVar2.b;
                                if (drawable2 instanceof vl) {
                                    ((vl) drawable2).o(bkbVar2);
                                }
                                bkbVar2.c = false;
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

    public hdb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
