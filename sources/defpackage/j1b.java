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
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class j1b extends FrameLayout {
    public final byte a;
    public final Object b;

    public j1b(Activity activity) {
        super(activity);
        this.a = (byte) 9;
        this.b = new l61(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                tgb tgbVar = (tgb) obj;
                if (tgbVar.H > 0.0f && tgbVar.s != null) {
                    tgbVar.w.reset();
                    float width = getWidth() / tgbVar.n.getWidth();
                    tgbVar.w.postScale(width, width);
                    tgbVar.r.setLocalMatrix(tgbVar.w);
                    tgbVar.s.setAlpha((int) (tgbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), tgbVar.s);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas2);
                return;
            case 5:
            default:
                super.dispatchDraw(canvas);
                return;
            case 6:
                enb enbVar = (enb) obj;
                enbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = enbVar.j0.c;
                float f4 = enbVar.i0.c;
                float f5 = f3 / 2.0f;
                float translationX = enbVar.e.getTranslationX() + (f4 - f5) + enbVar.e.getPaddingLeft();
                float paddingTop = enbVar.e.getPaddingTop() + enbVar.e.getTop();
                float min = Math.min(enbVar.e.getTranslationX() + f4 + f5 + enbVar.e.getPaddingLeft(), enbVar.getWidth() - enbVar.d.getPaddingRight());
                float bottom = enbVar.e.getBottom();
                sn snVar = enbVar.a0;
                if (enbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f6 = snVar.f(false, f);
                if (f6 > 0.0f) {
                    int i = (int) translationX;
                    aje.z4.setBounds(i, (int) paddingTop, nm.M(32.0f) + i, (int) bottom);
                    aje.z4.setAlpha((int) (f6 * 255.0f));
                    aje.z4.draw(canvas);
                }
                sn snVar2 = enbVar.b0;
                if (enbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float f7 = snVar2.f(false, f2);
                if (f7 > 0.0f) {
                    int i2 = (int) min;
                    aje.y4.setBounds(i2 - nm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    aje.y4.setAlpha((int) (f7 * 255.0f));
                    aje.y4.draw(canvas);
                }
                canvas.restore();
                if (enbVar.V.c < 1.0f) {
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
            case 4:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((tgb) this.b).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (((s7b) this.b).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 9:
                float a = ((l61) this.b).a(0.03f);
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
        jr5 jr5Var;
        jr5 jr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 7:
                boolean drawChild = super.drawChild(canvas, view, j);
                ple pleVar = (ple) obj;
                aVar = ((e) pleVar).actionBar;
                if (view == aVar) {
                    jr5Var = ((e) pleVar).parentLayout;
                    if (jr5Var != null) {
                        jr5Var2 = ((e) pleVar).parentLayout;
                        aVar2 = ((e) pleVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) pleVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) jr5Var2).o(canvas, 255, i);
                    }
                }
                return drawChild;
            case 8:
                uue uueVar = (uue) obj;
                if (view == uueVar.e1 && uueVar.isInPreviewMode()) {
                    jr5 parentLayout = uueVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.o(canvas, (int) (uueVar.a0 * 255.0f), (int) (uueVar.e1.getY() + uueVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 12:
                if (((iof) obj).a && view.getTag() != iof.r0) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                xbb xbbVar = (xbb) obj;
                ImageReceiver imageReceiver = xbbVar.C0;
                uua uuaVar = xbbVar.A0;
                if (xbbVar.B0 != null) {
                    canvas.save();
                    float e = xbbVar.z0.e(xbbVar.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, uuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, rh4.h(1.0f, e, 4.0f * e, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) uuaVar.a, (int) uuaVar.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 11:
                o5f o5fVar = (o5f) obj;
                Drawable drawable = o5fVar.k1;
                drawable.setBounds(0, (int) ((o5fVar.p1 - o5fVar.u0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
            case 11:
                o5f o5fVar = (o5f) obj;
                if (motionEvent.getAction() == 0 && o5fVar.p1 != 0 && motionEvent.getY() < o5fVar.p1) {
                    o5fVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((iof) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
            case 6:
                enb enbVar = (enb) obj;
                int i3 = enbVar.n;
                if (enbVar.h == 0) {
                    M = nm.M(8.0f);
                } else {
                    M = nm.M(6.66f);
                }
                int i4 = enbVar.n;
                if (enbVar.h == 0) {
                    M2 = nm.M(6.66f);
                } else {
                    M2 = nm.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 7:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                ple pleVar = (ple) obj;
                aVar = ((e) pleVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) pleVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) pleVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) pleVar.s0.getLayoutParams()).topMargin = measuredHeight;
                pleVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(pleVar.u0, i, 0, i2, 0);
                return;
            case 8:
            case 9:
            default:
                super.onMeasure(i, i2);
                return;
            case 10:
                q2f q2fVar = (q2f) obj;
                ((ViewGroup.MarginLayoutParams) q2fVar.b.getLayoutParams()).bottomMargin = nm.M(16.0f) + q2f.i0(q2fVar).d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 11:
                if (!((o5f) this.b).L && super.onTouchEvent(motionEvent)) {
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
            case 13:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((wrf) this.b).s0(true);
                    return;
                }
                return;
            default:
                super.onWindowFocusChanged(z);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 3:
                if (!((tcb) this.b).Z1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 9:
                super.setPressed(z);
                ((l61) this.b).c(z);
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
                super.setTranslationY(f);
                m1b m1bVar = ((c3b) obj).Y1;
                if (m1bVar != null && m1bVar.getVisibility() == 0) {
                    m1bVar.invalidate();
                    return;
                }
                return;
            case 5:
                xjb xjbVar = (xjb) obj;
                if (getTranslationY() != f && xjbVar.g1 != null) {
                    super.setTranslationY(f);
                    xjbVar.g1.y();
                    return;
                }
                return;
            case 11:
                super.setTranslationY(f);
                ((o5f) obj).A0();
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
            case 6:
                enb enbVar = (enb) this.b;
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
                    if (enbVar.e != null) {
                        for (int i2 = 0; i2 < enbVar.e.getChildCount(); i2++) {
                            j34 j34Var = enbVar.e;
                            if (z2) {
                                dnb dnbVar = (dnb) j34Var.getChildAt(i2);
                                Drawable drawable = dnbVar.b;
                                if (drawable instanceof cn) {
                                    ((cn) drawable).b(dnbVar);
                                }
                                dnbVar.c = true;
                            } else {
                                dnb dnbVar2 = (dnb) j34Var.getChildAt(i2);
                                Drawable drawable2 = dnbVar2.b;
                                if (drawable2 instanceof cn) {
                                    ((cn) drawable2).o(dnbVar2);
                                }
                                dnbVar2.c = false;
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

    public j1b(xbb xbbVar, Context context) {
        super(context);
        this.a = (byte) 2;
        this.b = xbbVar;
        setWillNotDraw(false);
    }

    public j1b(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
