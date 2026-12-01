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
public final class idb extends FrameLayout {
    public final byte a;
    public final Object b;

    public idb(Activity activity) {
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
                mdb mdbVar = (mdb) obj;
                if (mdbVar.E > 0.0f && mdbVar.s != null) {
                    mdbVar.w.reset();
                    float width = getWidth() / mdbVar.n.getWidth();
                    mdbVar.w.postScale(width, width);
                    mdbVar.r.setLocalMatrix(mdbVar.w);
                    mdbVar.s.setAlpha((int) (mdbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), mdbVar.s);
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
                dkb dkbVar = (dkb) obj;
                dkbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = dkbVar.g0.c;
                float f4 = dkbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = dkbVar.e.getTranslationX() + (f4 - f5) + dkbVar.e.getPaddingLeft();
                float paddingTop = dkbVar.e.getPaddingTop() + dkbVar.e.getTop();
                float min = Math.min(dkbVar.e.getTranslationX() + f4 + f5 + dkbVar.e.getPaddingLeft(), dkbVar.getWidth() - dkbVar.d.getPaddingRight());
                float bottom = dkbVar.e.getBottom();
                lm lmVar = dkbVar.U;
                if (dkbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = lmVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    etb.F4.setBounds(i, (int) paddingTop, gl.M(32.0f) + i, (int) bottom);
                    etb.F4.setAlpha((int) (e * 255.0f));
                    etb.F4.draw(canvas);
                }
                lm lmVar2 = dkbVar.V;
                if (dkbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = lmVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    etb.E4.setBounds(i2 - gl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    etb.E4.setAlpha((int) (e2 * 255.0f));
                    etb.E4.draw(canvas);
                }
                canvas.restore();
                if (dkbVar.S.c < 1.0f) {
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
                    ((mdb) this.b).onBackPressed();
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
        wn5 wn5Var;
        wn5 wn5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                uvb uvbVar = (uvb) obj;
                aVar = ((e) uvbVar).actionBar;
                if (view == aVar) {
                    wn5Var = ((e) uvbVar).parentLayout;
                    if (wn5Var != null) {
                        wn5Var2 = ((e) uvbVar).parentLayout;
                        aVar2 = ((e) uvbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) uvbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) wn5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                y4c y4cVar = (y4c) obj;
                if (view == y4cVar.b1 && y4cVar.isInPreviewMode()) {
                    wn5 parentLayout = y4cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (y4cVar.X * 255.0f), (int) (y4cVar.b1.getY() + y4cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((jwc) obj).a && view.getTag() != jwc.o0) {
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
                ofc ofcVar = (ofc) this.b;
                Drawable drawable = ofcVar.h1;
                drawable.setBounds(0, (int) ((ofcVar.m1 - ofcVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                ofc ofcVar = (ofc) obj;
                if (motionEvent.getAction() == 0 && ofcVar.m1 != 0 && motionEvent.getY() < ofcVar.m1) {
                    ofcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((jwc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                dkb dkbVar = (dkb) obj;
                int i3 = dkbVar.n;
                if (dkbVar.h == 0) {
                    M = gl.M(8.0f);
                } else {
                    M = gl.M(6.66f);
                }
                int i4 = dkbVar.n;
                if (dkbVar.h == 0) {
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
                uvb uvbVar = (uvb) obj;
                aVar = ((e) uvbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) uvbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) uvbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) uvbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                uvbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(uvbVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((ucc) obj).M.getLayoutParams()).topMargin = gl.M(16.0f) + gl.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((ofc) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((xzc) this.b).k0(true);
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
                vgb vgbVar = (vgb) obj;
                if (getTranslationY() != f && vgbVar.d1 != null) {
                    super.setTranslationY(f);
                    vgbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((ofc) obj).z0();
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
                dkb dkbVar = (dkb) this.b;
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
                    if (dkbVar.e != null) {
                        for (int i2 = 0; i2 < dkbVar.e.getChildCount(); i2++) {
                            akb akbVar = dkbVar.e;
                            if (z2) {
                                ckb ckbVar = (ckb) akbVar.getChildAt(i2);
                                Drawable drawable = ckbVar.b;
                                if (drawable instanceof vl) {
                                    ((vl) drawable).b(ckbVar);
                                }
                                ckbVar.c = true;
                            } else {
                                ckb ckbVar2 = (ckb) akbVar.getChildAt(i2);
                                Drawable drawable2 = ckbVar2.b;
                                if (drawable2 instanceof vl) {
                                    ((vl) drawable2).o(ckbVar2);
                                }
                                ckbVar2.c = false;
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

    public idb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
