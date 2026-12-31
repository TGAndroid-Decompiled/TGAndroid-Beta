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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kna extends FrameLayout {
    public final byte a;
    public final Object b;

    public kna(Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.b = new a61(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                kbb kbbVar = (kbb) obj;
                if (kbbVar.H > 0.0f && kbbVar.s != null) {
                    kbbVar.w.reset();
                    float width = getWidth() / kbbVar.n.getWidth();
                    kbbVar.w.postScale(width, width);
                    kbbVar.r.setLocalMatrix(kbbVar.w);
                    kbbVar.s.setAlpha((int) (kbbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), kbbVar.s);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas2);
                return;
            case 7:
            default:
                super.dispatchDraw(canvas);
                return;
            case 8:
                bib bibVar = (bib) obj;
                bibVar.c(canvas);
                super.dispatchDraw(canvas);
                float f3 = bibVar.j0.c;
                float f4 = bibVar.i0.c;
                float f5 = f3 / 2.0f;
                float translationX = bibVar.e.getTranslationX() + (f4 - f5) + bibVar.e.getPaddingLeft();
                float paddingTop = bibVar.e.getPaddingTop() + bibVar.e.getTop();
                float min = Math.min(bibVar.e.getTranslationX() + f4 + f5 + bibVar.e.getPaddingLeft(), bibVar.getWidth() - bibVar.d.getPaddingRight());
                float bottom = bibVar.e.getBottom();
                un unVar = bibVar.a0;
                if (bibVar.e.canScrollHorizontally(-1)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f6 = unVar.f(false, f);
                if (f6 > 0.0f) {
                    int i = (int) translationX;
                    ave.z4.setBounds(i, (int) paddingTop, pm.M(32.0f) + i, (int) bottom);
                    ave.z4.setAlpha((int) (f6 * 255.0f));
                    ave.z4.draw(canvas);
                }
                un unVar2 = bibVar.b0;
                if (bibVar.e.canScrollHorizontally(1)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                float f7 = unVar2.f(false, f2);
                if (f7 > 0.0f) {
                    int i2 = (int) min;
                    ave.y4.setBounds(i2 - pm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    ave.y4.setAlpha((int) (f7 * 255.0f));
                    ave.y4.draw(canvas);
                }
                canvas.restore();
                if (bibVar.V.c < 1.0f) {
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
            case 6:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((kbb) this.b).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ona onaVar = (ona) obj;
                if (motionEvent.getActionMasked() == 0 && (onaVar.h0 || motionEvent.getY() >= onaVar.e0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 3:
                if (((n2b) obj).x0) {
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
            case 11:
                float a = ((a61) this.b).a(0.03f);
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
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kna.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                p6b p6bVar = (p6b) obj;
                ImageReceiver imageReceiver = p6bVar.C0;
                xpa xpaVar = p6bVar.A0;
                if (p6bVar.B0 != null) {
                    canvas.save();
                    float e = p6bVar.z0.e(p6bVar.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, xpaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, of4.g(1.0f, e, 4.0f * e, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) xpaVar.a, (int) xpaVar.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 13:
                khf khfVar = (khf) obj;
                Drawable drawable = khfVar.k1;
                drawable.setBounds(0, (int) ((khfVar.p1 - khfVar.u0) - getTranslationY()), getMeasuredWidth(), getMeasuredHeight());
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
            case 13:
                khf khfVar = (khf) obj;
                if (motionEvent.getAction() == 0 && khfVar.p1 != 0 && motionEvent.getY() < khfVar.p1) {
                    khfVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 14:
                if (((c0g) obj).a || super.onInterceptTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        switch (this.a) {
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                exa exaVar = (exa) this.b;
                kl5 kl5Var = exaVar.i;
                if (kl5Var != null && kl5Var.d.getChildCount() >= 2 && exaVar.u != null && exaVar.n != null) {
                    View childAt2 = kl5Var.d.getChildAt(1);
                    float f = 0.0f;
                    float f2 = 0.0f;
                    while (childAt2 != null) {
                        if (childAt2 != exaVar.n) {
                            f += childAt2.getLeft() - childAt2.getScrollX();
                            f2 += childAt2.getTop() - childAt2.getScrollY();
                            if (childAt2.getParent() instanceof View) {
                                childAt2 = (View) childAt2.getParent();
                            } else {
                                childAt2 = null;
                            }
                        } else {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) exaVar.u.getLayoutParams();
                            exaVar.u.setTranslationY(((f2 - exaVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - exaVar.u.getMeasuredHeight());
                            exaVar.u.q(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - exaVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - pm.M(12.0f));
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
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
            case 8:
                bib bibVar = (bib) obj;
                int i3 = bibVar.n;
                if (bibVar.h == 0) {
                    M = pm.M(8.0f);
                } else {
                    M = pm.M(6.66f);
                }
                int i4 = bibVar.n;
                if (bibVar.h == 0) {
                    M2 = pm.M(6.66f);
                } else {
                    M2 = pm.M(8.0f);
                }
                setPadding(i3, M, i4, M2);
                super.onMeasure(i, i2);
                return;
            case 9:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                kxe kxeVar = (kxe) obj;
                aVar = ((e) kxeVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) kxeVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) kxeVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) kxeVar.s0.getLayoutParams()).topMargin = measuredHeight;
                kxeVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                measureChildWithMargins(kxeVar.u0, i, 0, i2, 0);
                return;
            case 10:
            case 11:
            default:
                super.onMeasure(i, i2);
                return;
            case 12:
                nef nefVar = (nef) obj;
                ((ViewGroup.MarginLayoutParams) nefVar.b.getLayoutParams()).bottomMargin = pm.M(16.0f) + nef.f0(nefVar).d;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 13:
                if (!((khf) this.b).L && super.onTouchEvent(motionEvent)) {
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
            case 15:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((m3g) this.b).r0(true);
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
            case 5:
                if (!((l7b) this.b).Z1) {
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
            case 11:
                super.setPressed(z);
                ((a61) this.b).c(z);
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
                super.setTranslationY(f);
                lwa lwaVar = ((zxa) obj).Y1;
                if (lwaVar != null && lwaVar.getVisibility() == 0) {
                    lwaVar.invalidate();
                    return;
                }
                return;
            case 7:
                neb nebVar = (neb) obj;
                if (getTranslationY() != f && nebVar.g1 != null) {
                    super.setTranslationY(f);
                    nebVar.g1.y();
                    return;
                }
                return;
            case 13:
                super.setTranslationY(f);
                ((khf) obj).z0();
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
            case 8:
                bib bibVar = (bib) this.b;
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
                    if (bibVar.e != null) {
                        for (int i2 = 0; i2 < bibVar.e.getChildCount(); i2++) {
                            q14 q14Var = bibVar.e;
                            if (z2) {
                                aib aibVar = (aib) q14Var.getChildAt(i2);
                                Drawable drawable = aibVar.b;
                                if (drawable instanceof en) {
                                    ((en) drawable).b(aibVar);
                                }
                                aibVar.c = true;
                            } else {
                                aib aibVar2 = (aib) q14Var.getChildAt(i2);
                                Drawable drawable2 = aibVar2.b;
                                if (drawable2 instanceof en) {
                                    ((en) drawable2).o(aibVar2);
                                }
                                aibVar2.c = false;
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

    public kna(p6b p6bVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.b = p6bVar;
        setWillNotDraw(false);
    }

    public kna(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    public kna(ona onaVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = onaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }
}
