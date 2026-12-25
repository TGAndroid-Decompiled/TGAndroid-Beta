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
public final class irb extends FrameLayout {
    public final byte a;
    public final Object b;

    public irb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new t71(this);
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
                mrb mrbVar = (mrb) obj;
                if (mrbVar.H > 0.0f && mrbVar.s != null) {
                    mrbVar.w.reset();
                    float width = getWidth() / mrbVar.n.getWidth();
                    mrbVar.w.postScale(width, width);
                    mrbVar.r.setLocalMatrix(mrbVar.w);
                    mrbVar.s.setAlpha((int) (mrbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), mrbVar.s);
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
                cyb cybVar = (cyb) obj;
                cybVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = cybVar.j0.c;
                float f4 = cybVar.i0.c;
                float f5 = f3 / 2.0f;
                float translationX = cybVar.e.getTranslationX() + (f4 - f5) + cybVar.e.getPaddingLeft();
                float paddingTop = cybVar.e.getPaddingTop() + cybVar.e.getTop();
                float min = Math.min(cybVar.e.getTranslationX() + f4 + f5 + cybVar.e.getPaddingLeft(), cybVar.getWidth() - cybVar.d.getPaddingRight());
                float bottom = cybVar.e.getBottom();
                io ioVar = cybVar.a0;
                if (cybVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f6 = ioVar.f(false, f);
                if (f6 > 0.0f) {
                    int i = (int) translationX;
                    d7c.z4.setBounds(i, (int) paddingTop, cn.M(32.0f) + i, (int) bottom);
                    d7c.z4.setAlpha((int) (f6 * 255.0f));
                    d7c.z4.draw(canvas);
                }
                io ioVar2 = cybVar.b0;
                if (cybVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float f7 = ioVar2.f(false, f2);
                if (f7 > 0.0f) {
                    int i2 = (int) min;
                    d7c.y4.setBounds(i2 - cn.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    d7c.y4.setAlpha((int) (f7 * 255.0f));
                    d7c.y4.draw(canvas);
                }
                canvas.restore();
                if (cybVar.V.c < 1.0f) {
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
                    ((mrb) this.b).onBackPressed();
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
                float a = ((t71) this.b).a(0.03f);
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
        dx5 dx5Var;
        dx5 dx5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                y9c y9cVar = (y9c) obj;
                aVar = ((e) y9cVar).actionBar;
                if (view == aVar) {
                    dx5Var = ((e) y9cVar).parentLayout;
                    if (dx5Var != null) {
                        dx5Var2 = ((e) y9cVar).parentLayout;
                        aVar2 = ((e) y9cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) y9cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) dx5Var2).o(canvas, 255, i);
                    }
                }
                return drawChild;
            case 4:
                gjc gjcVar = (gjc) obj;
                if (view == gjcVar.e1 && gjcVar.isInPreviewMode()) {
                    dx5 parentLayout = gjcVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.o(canvas, (int) (gjcVar.a0 * 255.0f), (int) (gjcVar.e1.getY() + gjcVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (((edd) obj).a && view.getTag() != edd.r0) {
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
                kuc kucVar = (kuc) this.b;
                Drawable drawable = kucVar.k1;
                drawable.setBounds(0, (int) ((kucVar.p1 - kucVar.u0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                kuc kucVar = (kuc) obj;
                if (motionEvent.getAction() == 0 && kucVar.p1 != 0 && motionEvent.getY() < kucVar.p1) {
                    kucVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                if (((edd) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                cyb cybVar = (cyb) obj;
                int i3 = cybVar.n;
                if (cybVar.h == 0) {
                    M = cn.M(8.0f);
                } else {
                    M = cn.M(6.66f);
                }
                int i4 = cybVar.n;
                if (cybVar.h == 0) {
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
                y9c y9cVar = (y9c) obj;
                aVar = ((e) y9cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) y9cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) y9cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) y9cVar.s0.getLayoutParams()).topMargin = measuredHeight;
                y9cVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(y9cVar.u0, i, 0, i2, 0);
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                lrc lrcVar = (lrc) obj;
                ((ViewGroup.MarginLayoutParams) lrcVar.b.getLayoutParams()).bottomMargin = cn.M(16.0f) + lrc.h0(lrcVar).d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                if (!((kuc) this.b).L && super.onTouchEvent(motionEvent)) {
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
                    ((tgd) this.b).r0(true);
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
                ((t71) this.b).c(z);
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
                uub uubVar = (uub) obj;
                if (getTranslationY() != f && uubVar.g1 != null) {
                    super.setTranslationY(f);
                    uubVar.g1.y();
                    return;
                }
                return;
            case 7:
                super.setTranslationY(f);
                ((kuc) obj).A0();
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
                cyb cybVar = (cyb) this.b;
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
                    if (cybVar.e != null) {
                        for (int i2 = 0; i2 < cybVar.e.getChildCount(); i2++) {
                            zxb zxbVar = cybVar.e;
                            if (z2) {
                                byb bybVar = (byb) zxbVar.getChildAt(i2);
                                Drawable drawable = bybVar.b;
                                if (drawable instanceof rn) {
                                    ((rn) drawable).b(bybVar);
                                }
                                bybVar.c = true;
                            } else {
                                byb bybVar2 = (byb) zxbVar.getChildAt(i2);
                                Drawable drawable2 = bybVar2.b;
                                if (drawable2 instanceof rn) {
                                    ((rn) drawable2).o(bybVar2);
                                }
                                bybVar2.c = false;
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

    public irb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
