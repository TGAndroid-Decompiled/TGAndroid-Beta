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
public final class lib extends FrameLayout {
    public final byte a;
    public final Object b;

    public lib(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new e61(this);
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
                pib pibVar = (pib) obj;
                if (pibVar.E > 0.0f && pibVar.s != null) {
                    pibVar.w.reset();
                    float width = getWidth() / pibVar.n.getWidth();
                    pibVar.w.postScale(width, width);
                    pibVar.r.setLocalMatrix(pibVar.w);
                    pibVar.s.setAlpha((int) (pibVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pibVar.s);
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
                fpb fpbVar = (fpb) obj;
                fpbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = fpbVar.g0.c;
                float f4 = fpbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = fpbVar.e.getTranslationX() + (f4 - f5) + fpbVar.e.getPaddingLeft();
                float paddingTop = fpbVar.e.getPaddingTop() + fpbVar.e.getTop();
                float min = Math.min(fpbVar.e.getTranslationX() + f4 + f5 + fpbVar.e.getPaddingLeft(), fpbVar.getWidth() - fpbVar.d.getPaddingRight());
                float bottom = fpbVar.e.getBottom();
                gn gnVar = fpbVar.U;
                if (fpbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = gnVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    eyb.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    eyb.z4.setAlpha((int) (e * 255.0f));
                    eyb.z4.draw(canvas);
                }
                gn gnVar2 = fpbVar.V;
                if (fpbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = gnVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    eyb.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    eyb.y4.setAlpha((int) (e2 * 255.0f));
                    eyb.y4.draw(canvas);
                }
                canvas.restore();
                if (fpbVar.S.c < 1.0f) {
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
                    ((pib) this.b).onBackPressed();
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
                float a = ((e61) this.b).a(0.03f);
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
        gr5 gr5Var;
        gr5 gr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                y0c y0cVar = (y0c) obj;
                aVar = ((e) y0cVar).actionBar;
                if (view == aVar) {
                    gr5Var = ((e) y0cVar).parentLayout;
                    if (gr5Var != null) {
                        gr5Var2 = ((e) y0cVar).parentLayout;
                        aVar2 = ((e) y0cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) y0cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) gr5Var2).n(canvas, 255, i);
                    }
                }
                return drawChild;
            case 4:
                bac bacVar = (bac) obj;
                if (view == bacVar.b1 && bacVar.isInPreviewMode()) {
                    gr5 parentLayout = bacVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (bacVar.X * 255.0f), (int) (bacVar.b1.getY() + bacVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((q1d) obj).a && view.getTag() != q1d.o0) {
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
                rkc rkcVar = (rkc) this.b;
                Drawable drawable = rkcVar.h1;
                drawable.setBounds(0, (int) ((rkcVar.m1 - rkcVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                rkc rkcVar = (rkc) obj;
                if (motionEvent.getAction() == 0 && rkcVar.m1 != 0 && motionEvent.getY() < rkcVar.m1) {
                    rkcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((q1d) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
        vw5 vw5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                fpb fpbVar = (fpb) obj;
                int i3 = fpbVar.n;
                if (fpbVar.h == 0) {
                    M = bm.M(8.0f);
                } else {
                    M = bm.M(6.66f);
                }
                int i4 = fpbVar.n;
                if (fpbVar.h == 0) {
                    M2 = bm.M(6.66f);
                } else {
                    M2 = bm.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                y0c y0cVar = (y0c) obj;
                aVar = ((e) y0cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) y0cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) y0cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) y0cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                y0cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(y0cVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                vhc vhcVar = (vhc) obj;
                int M3 = bm.M(16.0f);
                vw5Var = ((e) vhcVar).mSystemInsets;
                ((ViewGroup.MarginLayoutParams) vhcVar.b.getLayoutParams()).bottomMargin = M3 + vw5Var.d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((rkc) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((d5d) this.b).l0(true);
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
                ((e61) this.b).c(z);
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
                xlb xlbVar = (xlb) obj;
                if (getTranslationY() != f && xlbVar.d1 != null) {
                    super.setTranslationY(f);
                    xlbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((rkc) obj).z0();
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
                fpb fpbVar = (fpb) this.b;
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
                    if (fpbVar.e != null) {
                        for (int i2 = 0; i2 < fpbVar.e.getChildCount(); i2++) {
                            cpb cpbVar = fpbVar.e;
                            if (z2) {
                                epb epbVar = (epb) cpbVar.getChildAt(i2);
                                Drawable drawable = epbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(epbVar);
                                }
                                epbVar.c = true;
                            } else {
                                epb epbVar2 = (epb) cpbVar.getChildAt(i2);
                                Drawable drawable2 = epbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(epbVar2);
                                }
                                epbVar2.c = false;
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

    public lib(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
