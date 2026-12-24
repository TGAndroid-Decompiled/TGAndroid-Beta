package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lnb extends FrameLayout {
    public final byte a;
    public final Object b;

    public lnb(Activity activity) {
        super(activity);
        this.a = (byte) 4;
        this.b = new b61(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        switch (this.a) {
            case 1:
                nrb nrbVar = (nrb) this.b;
                nrbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = nrbVar.g0.c;
                float f4 = nrbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = nrbVar.e.getTranslationX() + (f4 - f5) + nrbVar.e.getPaddingLeft();
                float paddingTop = nrbVar.e.getPaddingTop() + nrbVar.e.getTop();
                float min = Math.min(nrbVar.e.getTranslationX() + f4 + f5 + nrbVar.e.getPaddingLeft(), nrbVar.getWidth() - nrbVar.d.getPaddingRight());
                float bottom = nrbVar.e.getBottom();
                gn gnVar = nrbVar.U;
                if (nrbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f6 = gnVar.f(false, f);
                if (f6 > 0.0f) {
                    int i = (int) translationX;
                    p0c.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    p0c.z4.setAlpha((int) (f6 * 255.0f));
                    p0c.z4.draw(canvas);
                }
                gn gnVar2 = nrbVar.V;
                if (nrbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float f7 = gnVar2.f(false, f2);
                if (f7 > 0.0f) {
                    int i2 = (int) min;
                    p0c.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    p0c.y4.setAlpha((int) (f7 * 255.0f));
                    p0c.y4.draw(canvas);
                }
                canvas.restore();
                if (nrbVar.S.c < 1.0f) {
                    canvas.restore();
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 4:
                float a = ((b61) this.b).a(0.03f);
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
        tr5 tr5Var;
        tr5 tr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 2:
                boolean drawChild = super.drawChild(canvas, view, j);
                k3c k3cVar = (k3c) obj;
                aVar = ((e) k3cVar).actionBar;
                if (view == aVar) {
                    tr5Var = ((e) k3cVar).parentLayout;
                    if (tr5Var != null) {
                        tr5Var2 = ((e) k3cVar).parentLayout;
                        aVar2 = ((e) k3cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) k3cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) tr5Var2).n(canvas, 255, i);
                    }
                }
                return drawChild;
            case 3:
                scc sccVar = (scc) obj;
                if (view == sccVar.b1 && sccVar.isInPreviewMode()) {
                    tr5 parentLayout = sccVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (sccVar.X * 255.0f), (int) (sccVar.b1.getY() + sccVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 7:
                if (((y4d) obj).a && view.getTag() != y4d.o0) {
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
            case 6:
                lnc lncVar = (lnc) this.b;
                Drawable drawable = lncVar.h1;
                drawable.setBounds(0, (int) ((lncVar.m1 - lncVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
            case 6:
                lnc lncVar = (lnc) obj;
                if (motionEvent.getAction() == 0 && lncVar.m1 != 0 && motionEvent.getY() < lncVar.m1) {
                    lncVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 7:
                if (((y4d) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
        hx5 hx5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                nrb nrbVar = (nrb) obj;
                int i3 = nrbVar.n;
                if (nrbVar.h == 0) {
                    M = bm.M(8.0f);
                } else {
                    M = bm.M(6.66f);
                }
                int i4 = nrbVar.n;
                if (nrbVar.h == 0) {
                    M2 = bm.M(6.66f);
                } else {
                    M2 = bm.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                k3c k3cVar = (k3c) obj;
                aVar = ((e) k3cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) k3cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) k3cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) k3cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                k3cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(k3cVar.r0, i, 0, i2, 0);
                return;
            case 3:
            case 4:
            default:
                super.onMeasure(i, i2);
                return;
            case 5:
                lkc lkcVar = (lkc) obj;
                int M3 = bm.M(16.0f);
                hx5Var = ((e) lkcVar).mSystemInsets;
                ((ViewGroup.MarginLayoutParams) lkcVar.b.getLayoutParams()).bottomMargin = M3 + hx5Var.d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                if (!((lnc) this.b).I && super.onTouchEvent(motionEvent)) {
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
            case 8:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((m8d) this.b).k0(true);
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
            case 4:
                super.setPressed(z);
                ((b61) this.b).c(z);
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
            case 0:
                xnb xnbVar = (xnb) obj;
                if (getTranslationY() != f && xnbVar.d1 != null) {
                    super.setTranslationY(f);
                    xnbVar.d1.y();
                    return;
                }
                return;
            case 6:
                super.setTranslationY(f);
                ((lnc) obj).A0();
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
            case 1:
                nrb nrbVar = (nrb) this.b;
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
                    if (nrbVar.e != null) {
                        for (int i2 = 0; i2 < nrbVar.e.getChildCount(); i2++) {
                            krb krbVar = nrbVar.e;
                            if (z2) {
                                mrb mrbVar = (mrb) krbVar.getChildAt(i2);
                                Drawable drawable = mrbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(mrbVar);
                                }
                                mrbVar.c = true;
                            } else {
                                mrb mrbVar2 = (mrb) krbVar.getChildAt(i2);
                                Drawable drawable2 = mrbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(mrbVar2);
                                }
                                mrbVar2.c = false;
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

    public lnb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
