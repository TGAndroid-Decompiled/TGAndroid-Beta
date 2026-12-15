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
public final class iib extends FrameLayout {
    public final byte a;
    public final Object b;

    public iib(Activity activity) {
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
                mib mibVar = (mib) obj;
                if (mibVar.E > 0.0f && mibVar.s != null) {
                    mibVar.w.reset();
                    float width = getWidth() / mibVar.n.getWidth();
                    mibVar.w.postScale(width, width);
                    mibVar.r.setLocalMatrix(mibVar.w);
                    mibVar.s.setAlpha((int) (mibVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), mibVar.s);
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
                bpb bpbVar = (bpb) obj;
                bpbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = bpbVar.g0.c;
                float f4 = bpbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = bpbVar.e.getTranslationX() + (f4 - f5) + bpbVar.e.getPaddingLeft();
                float paddingTop = bpbVar.e.getPaddingTop() + bpbVar.e.getTop();
                float min = Math.min(bpbVar.e.getTranslationX() + f4 + f5 + bpbVar.e.getPaddingLeft(), bpbVar.getWidth() - bpbVar.d.getPaddingRight());
                float bottom = bpbVar.e.getBottom();
                gn gnVar = bpbVar.U;
                if (bpbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = gnVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    cyb.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    cyb.z4.setAlpha((int) (e * 255.0f));
                    cyb.z4.draw(canvas);
                }
                gn gnVar2 = bpbVar.V;
                if (bpbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = gnVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    cyb.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    cyb.y4.setAlpha((int) (e2 * 255.0f));
                    cyb.y4.draw(canvas);
                }
                canvas.restore();
                if (bpbVar.S.c < 1.0f) {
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
                    ((mib) this.b).onBackPressed();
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
        fr5 fr5Var;
        fr5 fr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                w0c w0cVar = (w0c) obj;
                aVar = ((e) w0cVar).actionBar;
                if (view == aVar) {
                    fr5Var = ((e) w0cVar).parentLayout;
                    if (fr5Var != null) {
                        fr5Var2 = ((e) w0cVar).parentLayout;
                        aVar2 = ((e) w0cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) w0cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) fr5Var2).n(canvas, 255, i);
                    }
                }
                return drawChild;
            case 4:
                z9c z9cVar = (z9c) obj;
                if (view == z9cVar.b1 && z9cVar.isInPreviewMode()) {
                    fr5 parentLayout = z9cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (z9cVar.X * 255.0f), (int) (z9cVar.b1.getY() + z9cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((o1d) obj).a && view.getTag() != o1d.o0) {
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
                pkc pkcVar = (pkc) this.b;
                Drawable drawable = pkcVar.h1;
                drawable.setBounds(0, (int) ((pkcVar.m1 - pkcVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                pkc pkcVar = (pkc) obj;
                if (motionEvent.getAction() == 0 && pkcVar.m1 != 0 && motionEvent.getY() < pkcVar.m1) {
                    pkcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((o1d) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
        uw5 uw5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                bpb bpbVar = (bpb) obj;
                int i3 = bpbVar.n;
                if (bpbVar.h == 0) {
                    M = bm.M(8.0f);
                } else {
                    M = bm.M(6.66f);
                }
                int i4 = bpbVar.n;
                if (bpbVar.h == 0) {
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
                w0c w0cVar = (w0c) obj;
                aVar = ((e) w0cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) w0cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) w0cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) w0cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                w0cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(w0cVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                thc thcVar = (thc) obj;
                int M3 = bm.M(16.0f);
                uw5Var = ((e) thcVar).mSystemInsets;
                ((ViewGroup.MarginLayoutParams) thcVar.b.getLayoutParams()).bottomMargin = M3 + uw5Var.d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((pkc) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((b5d) this.b).l0(true);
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
                ulb ulbVar = (ulb) obj;
                if (getTranslationY() != f && ulbVar.d1 != null) {
                    super.setTranslationY(f);
                    ulbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((pkc) obj).z0();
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
                bpb bpbVar = (bpb) this.b;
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
                    if (bpbVar.e != null) {
                        for (int i2 = 0; i2 < bpbVar.e.getChildCount(); i2++) {
                            yob yobVar = bpbVar.e;
                            if (z2) {
                                apb apbVar = (apb) yobVar.getChildAt(i2);
                                Drawable drawable = apbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(apbVar);
                                }
                                apbVar.c = true;
                            } else {
                                apb apbVar2 = (apb) yobVar.getChildAt(i2);
                                Drawable drawable2 = apbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(apbVar2);
                                }
                                apbVar2.c = false;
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

    public iib(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
