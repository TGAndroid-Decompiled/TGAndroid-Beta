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
public final class ng1 extends cqa {
    public final vg1 a0;
    public final f4g b0;
    public final vg1 c0;

    public ng1(vg1 vg1Var, Context context) {
        super(context, null);
        this.c0 = vg1Var;
        this.a0 = vg1Var;
        this.b0 = new f4g();
    }

    @Override
    public final void M(Drawable drawable) {
        f4g f4gVar = this.b0;
        b45 c = f4gVar.c(drawable);
        f4gVar.a(c);
        Typeface typeface = pm.a;
        vg1 vg1Var = this.c0;
        vg1Var.a.a = c;
        kz1 kz1Var = vg1Var.a0;
        if (kz1Var != null) {
            kz1Var.invalidate();
        }
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        vg1 vg1Var = this.a0;
        if (vg1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, vg1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, vg1Var.w.getY());
        vg1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = vg1Var.w.getChildCount();
            pv pvVar = vg1Var.w;
            if (i < childCount) {
                View childAt = pvVar.getChildAt(i);
                RectF rectF2 = vg1Var.T0;
                if (rectF != null && vg1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), vg1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), vg1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof hc2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        hc2 hc2Var = (hc2) childAt;
                        if (hc2Var.M0()) {
                            canvas.save();
                            canvas.translate(0.0f, hc2Var.c0);
                            hc2Var.N0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        vg1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (hc2Var.v2()) {
                            canvas.save();
                            canvas.translate(hc2Var.getX(), hc2Var.getY());
                            hc2Var.k1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof wl1;
                        pv pvVar2 = vg1Var.w;
                        if (z2) {
                            pvVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((wl1) childAt).F(canvas);
                            canvas.restore();
                        } else {
                            pvVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                pvVar.getClass();
                canvas.restore();
                return;
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gk4 gk4Var = gk4.h;
        if (gk4Var != null && gk4Var.b) {
            pd0 pd0Var = (pd0) gk4.u().e;
            if (pd0Var != null) {
                pd0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null && z77Var.u4() && z77Var.T != 0) {
            long E0 = z77.E0(z77Var.k);
            vg1 vg1Var = this.c0;
            if (E0 == (-vg1Var.f.id)) {
                MediaController.x().o0(vg1Var.V0(false), vg1Var.i0, vg1Var.h0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        vg1 vg1Var = this.c0;
        b45 b45Var = vg1Var.a.a;
        if (b45Var instanceof f45) {
            f45 f45Var = (f45) b45Var;
            f45Var.h = size;
            f45Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) vg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) vg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) vg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) vg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != vg1Var.w && childAt != vg1Var.n) {
                        if (childAt == vg1Var.L) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), View.MeasureSpec.getSize(i2)) + (vg1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
