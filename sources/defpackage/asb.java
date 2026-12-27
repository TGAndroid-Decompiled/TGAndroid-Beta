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
public final class asb extends FrameLayout {
    public final byte a;
    public final Object b;

    public asb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new p71(this);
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
                esb esbVar = (esb) obj;
                if (esbVar.H > 0.0f && esbVar.s != null) {
                    esbVar.w.reset();
                    float width = getWidth() / esbVar.n.getWidth();
                    esbVar.w.postScale(width, width);
                    esbVar.r.setLocalMatrix(esbVar.w);
                    esbVar.s.setAlpha((int) (esbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), esbVar.s);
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
                czb czbVar = (czb) obj;
                czbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = czbVar.j0.c;
                float f4 = czbVar.i0.c;
                float f5 = f3 / 2.0f;
                float translationX = czbVar.e.getTranslationX() + (f4 - f5) + czbVar.e.getPaddingLeft();
                float paddingTop = czbVar.e.getPaddingTop() + czbVar.e.getTop();
                float min = Math.min(czbVar.e.getTranslationX() + f4 + f5 + czbVar.e.getPaddingLeft(), czbVar.getWidth() - czbVar.d.getPaddingRight());
                float bottom = czbVar.e.getBottom();
                go goVar = czbVar.a0;
                if (czbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f6 = goVar.f(false, f);
                if (f6 > 0.0f) {
                    int i = (int) translationX;
                    ord.z4.setBounds(i, (int) paddingTop, an.M(32.0f) + i, (int) bottom);
                    ord.z4.setAlpha((int) (f6 * 255.0f));
                    ord.z4.draw(canvas);
                }
                go goVar2 = czbVar.b0;
                if (czbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float f7 = goVar2.f(false, f2);
                if (f7 > 0.0f) {
                    int i2 = (int) min;
                    ord.y4.setBounds(i2 - an.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    ord.y4.setAlpha((int) (f7 * 255.0f));
                    ord.y4.draw(canvas);
                }
                canvas.restore();
                if (czbVar.V.c < 1.0f) {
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
                    ((esb) this.b).onBackPressed();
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
                float a = ((p71) this.b).a(0.03f);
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
        yw5 yw5Var;
        yw5 yw5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                jud judVar = (jud) obj;
                aVar = ((e) judVar).actionBar;
                if (view == aVar) {
                    yw5Var = ((e) judVar).parentLayout;
                    if (yw5Var != null) {
                        yw5Var2 = ((e) judVar).parentLayout;
                        aVar2 = ((e) judVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) judVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) yw5Var2).o(canvas, 255, i);
                    }
                }
                return drawChild;
            case 4:
                u3e u3eVar = (u3e) obj;
                if (view == u3eVar.e1 && u3eVar.isInPreviewMode()) {
                    yw5 parentLayout = u3eVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.o(canvas, (int) (u3eVar.a0 * 255.0f), (int) (u3eVar.e1.getY() + u3eVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((vxe) obj).a && view.getTag() != vxe.r0) {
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
                yee yeeVar = (yee) this.b;
                Drawable drawable = yeeVar.k1;
                drawable.setBounds(0, (int) ((yeeVar.p1 - yeeVar.u0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                yee yeeVar = (yee) obj;
                if (motionEvent.getAction() == 0 && yeeVar.p1 != 0 && motionEvent.getY() < yeeVar.p1) {
                    yeeVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((vxe) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                czb czbVar = (czb) obj;
                int i3 = czbVar.n;
                if (czbVar.h == 0) {
                    M = an.M(8.0f);
                } else {
                    M = an.M(6.66f);
                }
                int i4 = czbVar.n;
                if (czbVar.h == 0) {
                    M2 = an.M(6.66f);
                } else {
                    M2 = an.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                jud judVar = (jud) obj;
                aVar = ((e) judVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) judVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) judVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) judVar.s0.getLayoutParams()).topMargin = measuredHeight;
                judVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(judVar.u0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                ybe ybeVar = (ybe) obj;
                ((ViewGroup.MarginLayoutParams) ybeVar.b.getLayoutParams()).bottomMargin = an.M(16.0f) + ybe.i0(ybeVar).d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((yee) this.b).L && super.onTouchEvent(motionEvent)) {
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
                    ((k1f) this.b).s0(true);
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
                ((p71) this.b).c(z);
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
                lvb lvbVar = (lvb) obj;
                if (getTranslationY() != f && lvbVar.g1 != null) {
                    super.setTranslationY(f);
                    lvbVar.g1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((yee) obj).A0();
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
                czb czbVar = (czb) this.b;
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
                    if (czbVar.e != null) {
                        for (int i2 = 0; i2 < czbVar.e.getChildCount(); i2++) {
                            zyb zybVar = czbVar.e;
                            if (z2) {
                                bzb bzbVar = (bzb) zybVar.getChildAt(i2);
                                Drawable drawable = bzbVar.b;
                                if (drawable instanceof pn) {
                                    ((pn) drawable).b(bzbVar);
                                }
                                bzbVar.c = true;
                            } else {
                                bzb bzbVar2 = (bzb) zybVar.getChildAt(i2);
                                Drawable drawable2 = bzbVar2.b;
                                if (drawable2 instanceof pn) {
                                    ((pn) drawable2).o(bzbVar2);
                                }
                                bzbVar2.c = false;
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

    public asb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
