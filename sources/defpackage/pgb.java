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
public final class pgb extends FrameLayout {
    public final byte a;
    public final Object b;

    public pgb(Activity activity) {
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
                tgb tgbVar = (tgb) obj;
                if (tgbVar.E > 0.0f && tgbVar.s != null) {
                    tgbVar.w.reset();
                    float width = getWidth() / tgbVar.n.getWidth();
                    tgbVar.w.postScale(width, width);
                    tgbVar.r.setLocalMatrix(tgbVar.w);
                    tgbVar.s.setAlpha((int) (tgbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), tgbVar.s);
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
                jnb jnbVar = (jnb) obj;
                jnbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = jnbVar.g0.c;
                float f4 = jnbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = jnbVar.e.getTranslationX() + (f4 - f5) + jnbVar.e.getPaddingLeft();
                float paddingTop = jnbVar.e.getPaddingTop() + jnbVar.e.getTop();
                float min = Math.min(jnbVar.e.getTranslationX() + f4 + f5 + jnbVar.e.getPaddingLeft(), jnbVar.getWidth() - jnbVar.d.getPaddingRight());
                float bottom = jnbVar.e.getBottom();
                fn fnVar = jnbVar.U;
                if (jnbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = fnVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    jwb.F4.setBounds(i, (int) paddingTop, am.M(32.0f) + i, (int) bottom);
                    jwb.F4.setAlpha((int) (e * 255.0f));
                    jwb.F4.draw(canvas);
                }
                fn fnVar2 = jnbVar.V;
                if (jnbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = fnVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    jwb.E4.setBounds(i2 - am.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    jwb.E4.setAlpha((int) (e2 * 255.0f));
                    jwb.E4.draw(canvas);
                }
                canvas.restore();
                if (jnbVar.S.c < 1.0f) {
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
                    ((tgb) this.b).onBackPressed();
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
        iq5 iq5Var;
        iq5 iq5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                zyb zybVar = (zyb) obj;
                aVar = ((e) zybVar).actionBar;
                if (view == aVar) {
                    iq5Var = ((e) zybVar).parentLayout;
                    if (iq5Var != null) {
                        iq5Var2 = ((e) zybVar).parentLayout;
                        aVar2 = ((e) zybVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) zybVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) iq5Var2).n(canvas, 255, i);
                    }
                }
                return drawChild;
            case 4:
                z7c z7cVar = (z7c) obj;
                if (view == z7cVar.b1 && z7cVar.isInPreviewMode()) {
                    iq5 parentLayout = z7cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (z7cVar.X * 255.0f), (int) (z7cVar.b1.getY() + z7cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((nzc) obj).a && view.getTag() != nzc.o0) {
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
                pic picVar = (pic) this.b;
                Drawable drawable = picVar.h1;
                drawable.setBounds(0, (int) ((picVar.m1 - picVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                pic picVar = (pic) obj;
                if (motionEvent.getAction() == 0 && picVar.m1 != 0 && motionEvent.getY() < picVar.m1) {
                    picVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((nzc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
        xv5 xv5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                jnb jnbVar = (jnb) obj;
                int i3 = jnbVar.n;
                if (jnbVar.h == 0) {
                    M = am.M(8.0f);
                } else {
                    M = am.M(6.66f);
                }
                int i4 = jnbVar.n;
                if (jnbVar.h == 0) {
                    M2 = am.M(6.66f);
                } else {
                    M2 = am.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                zyb zybVar = (zyb) obj;
                aVar = ((e) zybVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) zybVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) zybVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) zybVar.p0.getLayoutParams()).topMargin = measuredHeight;
                zybVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(zybVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                tfc tfcVar = (tfc) obj;
                int M3 = am.M(16.0f);
                xv5Var = ((e) tfcVar).mSystemInsets;
                ((ViewGroup.MarginLayoutParams) tfcVar.b.getLayoutParams()).bottomMargin = M3 + xv5Var.d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((pic) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((x2d) this.b).l0(true);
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
                bkb bkbVar = (bkb) obj;
                if (getTranslationY() != f && bkbVar.d1 != null) {
                    super.setTranslationY(f);
                    bkbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((pic) obj).z0();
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
                jnb jnbVar = (jnb) this.b;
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
                    if (jnbVar.e != null) {
                        for (int i2 = 0; i2 < jnbVar.e.getChildCount(); i2++) {
                            gnb gnbVar = jnbVar.e;
                            if (z2) {
                                inb inbVar = (inb) gnbVar.getChildAt(i2);
                                Drawable drawable = inbVar.b;
                                if (drawable instanceof pm) {
                                    ((pm) drawable).b(inbVar);
                                }
                                inbVar.c = true;
                            } else {
                                inb inbVar2 = (inb) gnbVar.getChildAt(i2);
                                Drawable drawable2 = inbVar2.b;
                                if (drawable2 instanceof pm) {
                                    ((pm) drawable2).o(inbVar2);
                                }
                                inbVar2.c = false;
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

    public pgb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
