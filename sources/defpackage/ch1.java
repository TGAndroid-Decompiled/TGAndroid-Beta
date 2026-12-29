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
public final class ch1 extends uwa {
    public final kh1 a0;
    public final lwf b0;
    public final kh1 c0;

    public ch1(kh1 kh1Var, Context context) {
        super(context, null);
        this.c0 = kh1Var;
        this.a0 = kh1Var;
        this.b0 = new lwf();
    }

    @Override
    public final void M(Drawable drawable) {
        lwf lwfVar = this.b0;
        v65 c = lwfVar.c(drawable);
        lwfVar.a(c);
        Typeface typeface = nm.a;
        kh1 kh1Var = this.c0;
        kh1Var.a.a = c;
        o02 o02Var = kh1Var.a0;
        if (o02Var != null) {
            o02Var.invalidate();
        }
    }

    public final void Q(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        kh1 kh1Var = this.a0;
        if (kh1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, kh1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, kh1Var.w.getY());
        kh1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = kh1Var.w.getChildCount();
            ov ovVar = kh1Var.w;
            if (i < childCount) {
                View childAt = ovVar.getChildAt(i);
                RectF rectF2 = kh1Var.T0;
                if (rectF != null && kh1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), kh1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), kh1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof pd2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        pd2 pd2Var = (pd2) childAt;
                        if (pd2Var.M0()) {
                            canvas.save();
                            canvas.translate(0.0f, pd2Var.c0);
                            pd2Var.N0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        kh1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (pd2Var.v2()) {
                            canvas.save();
                            canvas.translate(pd2Var.getX(), pd2Var.getY());
                            pd2Var.k1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof pm1;
                        ov ovVar2 = kh1Var.w;
                        if (z2) {
                            ovVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((pm1) childAt).K(canvas);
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
        tm4 tm4Var = tm4.h;
        if (tm4Var != null && tm4Var.b) {
            ud0 ud0Var = (ud0) tm4.t().e;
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
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null && dc7Var.u4() && dc7Var.T != 0) {
            long E0 = dc7.E0(dc7Var.k);
            kh1 kh1Var = this.c0;
            if (E0 == (-kh1Var.f.id)) {
                MediaController.x().o0(kh1Var.V0(false), kh1Var.i0, kh1Var.h0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        kh1 kh1Var = this.c0;
        v65 v65Var = kh1Var.a.a;
        if (v65Var instanceof z65) {
            z65 z65Var = (z65) v65Var;
            z65Var.h = size;
            z65Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) kh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) kh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) kh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != kh1Var.w && childAt != kh1Var.n) {
                        if (childAt == kh1Var.L) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), View.MeasureSpec.getSize(i2)) + (kh1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
