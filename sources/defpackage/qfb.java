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
public final class qfb extends FrameLayout {
    public final byte a;
    public final Object b;

    public qfb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new u51(this);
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
                ufb ufbVar = (ufb) obj;
                if (ufbVar.E > 0.0f && ufbVar.s != null) {
                    ufbVar.w.reset();
                    float width = getWidth() / ufbVar.n.getWidth();
                    ufbVar.w.postScale(width, width);
                    ufbVar.r.setLocalMatrix(ufbVar.w);
                    ufbVar.s.setAlpha((int) (ufbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ufbVar.s);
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
                jmb jmbVar = (jmb) obj;
                jmbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = jmbVar.g0.c;
                float f4 = jmbVar.f0.c;
                float f5 = f3 / 2.0f;
                float translationX = jmbVar.e.getTranslationX() + (f4 - f5) + jmbVar.e.getPaddingLeft();
                float paddingTop = jmbVar.e.getPaddingTop() + jmbVar.e.getTop();
                float min = Math.min(jmbVar.e.getTranslationX() + f4 + f5 + jmbVar.e.getPaddingLeft(), jmbVar.getWidth() - jmbVar.d.getPaddingRight());
                float bottom = jmbVar.e.getBottom();
                um umVar = jmbVar.U;
                if (jmbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = umVar.e(false, f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    lvb.F4.setBounds(i, (int) paddingTop, pl.M(32.0f) + i, (int) bottom);
                    lvb.F4.setAlpha((int) (e * 255.0f));
                    lvb.F4.draw(canvas);
                }
                um umVar2 = jmbVar.V;
                if (jmbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float e2 = umVar2.e(false, f2);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    lvb.E4.setBounds(i2 - pl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    lvb.E4.setAlpha((int) (e2 * 255.0f));
                    lvb.E4.draw(canvas);
                }
                canvas.restore();
                if (jmbVar.S.c < 1.0f) {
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
                    ((ufb) this.b).onBackPressed();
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
                float a = ((u51) this.b).a(0.03f);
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
        zo5 zo5Var;
        zo5 zo5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                cyb cybVar = (cyb) obj;
                aVar = ((e) cybVar).actionBar;
                if (view == aVar) {
                    zo5Var = ((e) cybVar).parentLayout;
                    if (zo5Var != null) {
                        zo5Var2 = ((e) cybVar).parentLayout;
                        aVar2 = ((e) cybVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) cybVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) zo5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                f7c f7cVar = (f7c) obj;
                if (view == f7cVar.b1 && f7cVar.isInPreviewMode()) {
                    zo5 parentLayout = f7cVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.n(canvas, (int) (f7cVar.X * 255.0f), (int) (f7cVar.b1.getY() + f7cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((wyc) obj).a && view.getTag() != wyc.o0) {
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
                yhc yhcVar = (yhc) this.b;
                Drawable drawable = yhcVar.h1;
                drawable.setBounds(0, (int) ((yhcVar.m1 - yhcVar.r0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                yhc yhcVar = (yhc) obj;
                if (motionEvent.getAction() == 0 && yhcVar.m1 != 0 && motionEvent.getY() < yhcVar.m1) {
                    yhcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((wyc) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                jmb jmbVar = (jmb) obj;
                int i3 = jmbVar.n;
                if (jmbVar.h == 0) {
                    M = pl.M(8.0f);
                } else {
                    M = pl.M(6.66f);
                }
                int i4 = jmbVar.n;
                if (jmbVar.h == 0) {
                    M2 = pl.M(6.66f);
                } else {
                    M2 = pl.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                cyb cybVar = (cyb) obj;
                aVar = ((e) cybVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) cybVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) cybVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) cybVar.p0.getLayoutParams()).topMargin = measuredHeight;
                cybVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(cybVar.r0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((efc) obj).M.getLayoutParams()).topMargin = pl.M(16.0f) + pl.m;
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((yhc) this.b).I && super.onTouchEvent(motionEvent)) {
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
                    ((f2d) this.b).k0(true);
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
                ((u51) this.b).c(z);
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
                bjb bjbVar = (bjb) obj;
                if (getTranslationY() != f && bjbVar.d1 != null) {
                    super.setTranslationY(f);
                    bjbVar.d1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((yhc) obj).z0();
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
                jmb jmbVar = (jmb) this.b;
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
                    if (jmbVar.e != null) {
                        for (int i2 = 0; i2 < jmbVar.e.getChildCount(); i2++) {
                            gmb gmbVar = jmbVar.e;
                            if (z2) {
                                imb imbVar = (imb) gmbVar.getChildAt(i2);
                                Drawable drawable = imbVar.b;
                                if (drawable instanceof em) {
                                    ((em) drawable).b(imbVar);
                                }
                                imbVar.c = true;
                            } else {
                                imb imbVar2 = (imb) gmbVar.getChildAt(i2);
                                Drawable drawable2 = imbVar2.b;
                                if (drawable2 instanceof em) {
                                    ((em) drawable2).o(imbVar2);
                                }
                                imbVar2.c = false;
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

    public qfb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
