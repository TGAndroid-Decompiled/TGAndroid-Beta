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
public final class gsb extends FrameLayout {
    public final byte a;
    public final Object b;

    public gsb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new v71(this);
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
                ksb ksbVar = (ksb) obj;
                if (ksbVar.H > 0.0f && ksbVar.s != null) {
                    ksbVar.w.reset();
                    float width = getWidth() / ksbVar.n.getWidth();
                    ksbVar.w.postScale(width, width);
                    ksbVar.r.setLocalMatrix(ksbVar.w);
                    ksbVar.s.setAlpha((int) (ksbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ksbVar.s);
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
                izb izbVar = (izb) obj;
                izbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = izbVar.j0.c;
                float f4 = izbVar.i0.c;
                float f5 = f3 / 2.0f;
                float translationX = izbVar.e.getTranslationX() + (f4 - f5) + izbVar.e.getPaddingLeft();
                float paddingTop = izbVar.e.getPaddingTop() + izbVar.e.getTop();
                float min = Math.min(izbVar.e.getTranslationX() + f4 + f5 + izbVar.e.getPaddingLeft(), izbVar.getWidth() - izbVar.d.getPaddingRight());
                float bottom = izbVar.e.getBottom();
                io ioVar = izbVar.a0;
                if (izbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f6 = ioVar.f(false, f);
                if (f6 > 0.0f) {
                    int i = (int) translationX;
                    l8c.z4.setBounds(i, (int) paddingTop, cn.M(32.0f) + i, (int) bottom);
                    l8c.z4.setAlpha((int) (f6 * 255.0f));
                    l8c.z4.draw(canvas);
                }
                io ioVar2 = izbVar.b0;
                if (izbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float f7 = ioVar2.f(false, f2);
                if (f7 > 0.0f) {
                    int i2 = (int) min;
                    l8c.y4.setBounds(i2 - cn.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    l8c.y4.setAlpha((int) (f7 * 255.0f));
                    l8c.y4.draw(canvas);
                }
                canvas.restore();
                if (izbVar.V.c < 1.0f) {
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
                    ((ksb) this.b).onBackPressed();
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
                float a = ((v71) this.b).a(0.03f);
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
        hx5 hx5Var;
        hx5 hx5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                hbc hbcVar = (hbc) obj;
                aVar = ((e) hbcVar).actionBar;
                if (view == aVar) {
                    hx5Var = ((e) hbcVar).parentLayout;
                    if (hx5Var != null) {
                        hx5Var2 = ((e) hbcVar).parentLayout;
                        aVar2 = ((e) hbcVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) hbcVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) hx5Var2).o(canvas, 255, i);
                    }
                }
                return drawChild;
            case 4:
                qkc qkcVar = (qkc) obj;
                if (view == qkcVar.e1 && qkcVar.isInPreviewMode()) {
                    hx5 parentLayout = qkcVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.o(canvas, (int) (qkcVar.a0 * 255.0f), (int) (qkcVar.e1.getY() + qkcVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((oed) obj).a && view.getTag() != oed.r0) {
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
                tvc tvcVar = (tvc) this.b;
                Drawable drawable = tvcVar.k1;
                drawable.setBounds(0, (int) ((tvcVar.p1 - tvcVar.u0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                tvc tvcVar = (tvc) obj;
                if (motionEvent.getAction() == 0 && tvcVar.p1 != 0 && motionEvent.getY() < tvcVar.p1) {
                    tvcVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((oed) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
        b36 b36Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                izb izbVar = (izb) obj;
                int i3 = izbVar.n;
                if (izbVar.h == 0) {
                    M = cn.M(8.0f);
                } else {
                    M = cn.M(6.66f);
                }
                int i4 = izbVar.n;
                if (izbVar.h == 0) {
                    M2 = cn.M(6.66f);
                } else {
                    M2 = cn.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                hbc hbcVar = (hbc) obj;
                aVar = ((e) hbcVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) hbcVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) hbcVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) hbcVar.s0.getLayoutParams()).topMargin = measuredHeight;
                hbcVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(hbcVar.u0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                usc uscVar = (usc) obj;
                int M3 = cn.M(16.0f);
                b36Var = ((e) uscVar).mSystemInsets;
                ((ViewGroup.MarginLayoutParams) uscVar.b.getLayoutParams()).bottomMargin = M3 + b36Var.d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((tvc) this.b).L && super.onTouchEvent(motionEvent)) {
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
                    ((cid) this.b).r0(true);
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
                ((v71) this.b).c(z);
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
                svb svbVar = (svb) obj;
                if (getTranslationY() != f && svbVar.g1 != null) {
                    super.setTranslationY(f);
                    svbVar.g1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((tvc) obj).A0();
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
                izb izbVar = (izb) this.b;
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
                    if (izbVar.e != null) {
                        for (int i2 = 0; i2 < izbVar.e.getChildCount(); i2++) {
                            fzb fzbVar = izbVar.e;
                            if (z2) {
                                hzb hzbVar = (hzb) fzbVar.getChildAt(i2);
                                Drawable drawable = hzbVar.b;
                                if (drawable instanceof rn) {
                                    ((rn) drawable).b(hzbVar);
                                }
                                hzbVar.c = true;
                            } else {
                                hzb hzbVar2 = (hzb) fzbVar.getChildAt(i2);
                                Drawable drawable2 = hzbVar2.b;
                                if (drawable2 instanceof rn) {
                                    ((rn) drawable2).o(hzbVar2);
                                }
                                hzbVar2.c = false;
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

    public gsb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
