package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bh1 extends zua {
    public final jh1 a0;
    public final rsf b0;
    public final jh1 c0;

    public bh1(jh1 jh1Var, Context context) {
        super(context, null);
        this.c0 = jh1Var;
        this.a0 = jh1Var;
        this.b0 = new rsf();
    }

    @Override
    public final void M(Drawable drawable) {
        rsf rsfVar = this.b0;
        u65 c = rsfVar.c(drawable);
        rsfVar.a(c);
        Typeface typeface = nm.a;
        jh1 jh1Var = this.c0;
        jh1Var.a.a = c;
        n02 n02Var = jh1Var.a0;
        if (n02Var != null) {
            n02Var.invalidate();
        }
    }

    public final void Q(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        jh1 jh1Var = this.a0;
        if (jh1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, jh1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, jh1Var.w.getY());
        jh1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = jh1Var.w.getChildCount();
            ov ovVar = jh1Var.w;
            if (i < childCount) {
                View childAt = ovVar.getChildAt(i);
                RectF rectF2 = jh1Var.T0;
                if (rectF != null && jh1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), jh1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), jh1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof od2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        od2 od2Var = (od2) childAt;
                        if (od2Var.M0()) {
                            canvas.save();
                            canvas.translate(0.0f, od2Var.c0);
                            od2Var.N0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        jh1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (od2Var.t2()) {
                            canvas.save();
                            canvas.translate(od2Var.getX(), od2Var.getY());
                            od2Var.k1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof om1;
                        ov ovVar2 = jh1Var.w;
                        if (z2) {
                            ovVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((om1) childAt).K(canvas);
                            canvas.restore();
                        } else {
                            ovVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                ovVar.getClass();
                canvas.restore();
                return;
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sm4 sm4Var = sm4.h;
        if (sm4Var != null && sm4Var.b) {
            ud0 ud0Var = (ud0) sm4.t().e;
            if (ud0Var != null) {
                ud0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && xa7Var.t4() && xa7Var.T != 0) {
            long E0 = xa7.E0(xa7Var.k);
            jh1 jh1Var = this.c0;
            if (E0 == (-jh1Var.f.id)) {
                MediaController.x().o0(jh1Var.V0(false), jh1Var.i0, jh1Var.h0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        jh1 jh1Var = this.c0;
        u65 u65Var = jh1Var.a.a;
        if (u65Var instanceof y65) {
            y65 y65Var = (y65) u65Var;
            y65Var.h = size;
            y65Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) jh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) jh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) jh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) jh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != jh1Var.w && childAt != jh1Var.n) {
                        if (childAt == jh1Var.L) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), View.MeasureSpec.getSize(i2)) + (jh1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
