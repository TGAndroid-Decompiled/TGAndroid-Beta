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
public final class c3b extends FrameLayout {
    public final byte a;
    public final Object b;

    public c3b(Activity activity) {
        super(activity);
        this.a = (byte) 9;
        this.b = new m61(this);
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
                oib oibVar = (oib) obj;
                if (oibVar.H > 0.0f && oibVar.s != null) {
                    oibVar.w.reset();
                    float width = getWidth() / oibVar.n.getWidth();
                    oibVar.w.postScale(width, width);
                    oibVar.r.setLocalMatrix(oibVar.w);
                    oibVar.s.setAlpha((int) (oibVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), oibVar.s);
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
                mpb mpbVar = (mpb) obj;
                mpbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = mpbVar.j0.c;
                float f4 = mpbVar.i0.c;
                float f5 = f3 / 2.0f;
                float translationX = mpbVar.e.getTranslationX() + (f4 - f5) + mpbVar.e.getPaddingLeft();
                float paddingTop = mpbVar.e.getPaddingTop() + mpbVar.e.getTop();
                float min = Math.min(mpbVar.e.getTranslationX() + f4 + f5 + mpbVar.e.getPaddingLeft(), mpbVar.getWidth() - mpbVar.d.getPaddingRight());
                float bottom = mpbVar.e.getBottom();
                sn snVar = mpbVar.a0;
                if (mpbVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f6 = snVar.f(false, f);
                if (f6 > 0.0f) {
                    int i = (int) translationX;
                    yle.z4.setBounds(i, (int) paddingTop, nm.M(32.0f) + i, (int) bottom);
                    yle.z4.setAlpha((int) (f6 * 255.0f));
                    yle.z4.draw(canvas);
                }
                sn snVar2 = mpbVar.b0;
                if (mpbVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float f7 = snVar2.f(false, f2);
                if (f7 > 0.0f) {
                    int i2 = (int) min;
                    yle.y4.setBounds(i2 - nm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    yle.y4.setAlpha((int) (f7 * 255.0f));
                    yle.y4.draw(canvas);
                }
                canvas.restore();
                if (mpbVar.V.c < 1.0f) {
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
                    ((oib) this.b).onBackPressed();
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
                if (((l9b) this.b).x0) {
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
                float a = ((m61) this.b).a(0.03f);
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
        lr5 lr5Var;
        lr5 lr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 7:
                boolean drawChild = super.drawChild(canvas, view, j);
                ooe ooeVar = (ooe) obj;
                aVar = ((e) ooeVar).actionBar;
                if (view == aVar) {
                    lr5Var = ((e) ooeVar).parentLayout;
                    if (lr5Var != null) {
                        lr5Var2 = ((e) ooeVar).parentLayout;
                        aVar2 = ((e) ooeVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) ooeVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) lr5Var2).o(canvas, 255, i);
                    }
                }
                return drawChild;
            case 8:
                xxe xxeVar = (xxe) obj;
                if (view == xxeVar.e1 && xxeVar.isInPreviewMode()) {
                    lr5 parentLayout = xxeVar.getParentLayout();
                    ActionBarLayout actionBarLayout = (ActionBarLayout) parentLayout;
                    actionBarLayout.o(canvas, (int) (xxeVar.a0 * 255.0f), (int) (xxeVar.e1.getY() + xxeVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 12:
                if (((csf) obj).a && view.getTag() != csf.r0) {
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
                qdb qdbVar = (qdb) obj;
                ImageReceiver imageReceiver = qdbVar.C0;
                owa owaVar = qdbVar.A0;
                if (qdbVar.B0 != null) {
                    canvas.save();
                    float e = qdbVar.z0.e(qdbVar.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, owaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, sh4.h(1.0f, e, 4.0f * e, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) owaVar.a, (int) owaVar.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 11:
                g9f g9fVar = (g9f) obj;
                Drawable drawable = g9fVar.k1;
                drawable.setBounds(0, (int) ((g9fVar.p1 - g9fVar.u0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
                g9f g9fVar = (g9f) obj;
                if (motionEvent.getAction() == 0 && g9fVar.p1 != 0 && motionEvent.getY() < g9fVar.p1) {
                    g9fVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((csf) obj).a || super.onInterceptTouchEvent(motionEvent)) {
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
                mpb mpbVar = (mpb) obj;
                int i3 = mpbVar.n;
                if (mpbVar.h == 0) {
                    M = nm.M(8.0f);
                } else {
                    M = nm.M(6.66f);
                }
                int i4 = mpbVar.n;
                if (mpbVar.h == 0) {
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
                ooe ooeVar = (ooe) obj;
                aVar = ((e) ooeVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) ooeVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) ooeVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) ooeVar.s0.getLayoutParams()).topMargin = measuredHeight;
                ooeVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(ooeVar.u0, i, 0, i2, 0);
                return;
            case 8:
            case 9:
            default:
                super.onMeasure(i, i2);
                return;
            case 10:
                i6f i6fVar = (i6f) obj;
                ((ViewGroup.MarginLayoutParams) i6fVar.b.getLayoutParams()).bottomMargin = nm.M(16.0f) + i6f.i0(i6fVar).d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 11:
                if (!((g9f) this.b).L && super.onTouchEvent(motionEvent)) {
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
                    ((pvf) this.b).s0(true);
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
                if (!((meb) this.b).Z1) {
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
                ((m61) this.b).c(z);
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
                f3b f3bVar = ((v4b) obj).Y1;
                if (f3bVar != null && f3bVar.getVisibility() == 0) {
                    f3bVar.invalidate();
                    return;
                }
                return;
            case 5:
                rlb rlbVar = (rlb) obj;
                if (getTranslationY() != f && rlbVar.g1 != null) {
                    super.setTranslationY(f);
                    rlbVar.g1.y();
                    return;
                }
                return;
            case 11:
                super.setTranslationY(f);
                ((g9f) obj).A0();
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
                mpb mpbVar = (mpb) this.b;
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
                    if (mpbVar.e != null) {
                        for (int i2 = 0; i2 < mpbVar.e.getChildCount(); i2++) {
                            k34 k34Var = mpbVar.e;
                            if (z2) {
                                lpb lpbVar = (lpb) k34Var.getChildAt(i2);
                                Drawable drawable = lpbVar.b;
                                if (drawable instanceof cn) {
                                    ((cn) drawable).b(lpbVar);
                                }
                                lpbVar.c = true;
                            } else {
                                lpb lpbVar2 = (lpb) k34Var.getChildAt(i2);
                                Drawable drawable2 = lpbVar2.b;
                                if (drawable2 instanceof cn) {
                                    ((cn) drawable2).o(lpbVar2);
                                }
                                lpbVar2.c = false;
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

    public c3b(qdb qdbVar, Context context) {
        super(context);
        this.a = (byte) 2;
        this.b = qdbVar;
        setWillNotDraw(false);
    }

    public c3b(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
