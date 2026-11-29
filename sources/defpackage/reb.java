package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class reb extends rpa {
    public final tk3 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final seb u0;

    public reb(seb sebVar, Activity activity) {
        super(activity, null);
        this.u0 = sebVar;
        this.q0 = false;
        this.m0 = new tk3(activity, new peb(this));
        this.n0 = new ScaleGestureDetector(activity, new qeb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        seb sebVar = this.u0;
        float width = bitmap.getWidth() / sebVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = sebVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = sebVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(sebVar.i0.getX() + sebVar.r.getX(), sebVar.i0.getY() + sebVar.r.getY());
            try {
                Bitmap bitmap2 = textureView.getBitmap((int) (textureView.getWidth() / f), (int) (textureView.getHeight() / f));
                float f2 = 1.0f / width;
                canvas.scale(f2, f2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, new Paint(2));
                bitmap2.recycle();
            } catch (Exception unused) {
            }
            canvas.restore();
        }
        canvas.save();
        canvas.translate(sebVar.r.getX(), sebVar.r.getY());
        for (int i = 0; i < sebVar.r.getChildCount(); i++) {
            View childAt = sebVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == sebVar.i0) {
                    for (int i2 = 0; i2 < sebVar.i0.getChildCount(); i2++) {
                        View childAt2 = sebVar.i0.getChildAt(i2);
                        if (childAt2 != sebVar.Y0 && childAt2 != sebVar.C0 && childAt2.getVisibility() == 0) {
                            canvas.save();
                            canvas.translate(childAt2.getX(), childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    childAt.draw(canvas);
                }
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.reb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.u0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.o0 = false;
        seb sebVar = this.u0;
        lm2 lm2Var = sebVar.J0;
        boolean z2 = true;
        if (lm2Var != null && lm2Var.e) {
            float y = sebVar.J0.getY() + sebVar.j0.getY() + sebVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + sebVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            sebVar.J0.a(false, true);
            sebVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.F(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (sebVar.r.getTranslationY() > 0.0f) {
                if (sebVar.L > 0.4f) {
                    sebVar.p(true);
                } else {
                    sebVar.c();
                }
            } else {
                jv4 jv4Var = sebVar.N0;
                if (jv4Var != null && jv4Var.getTranslationY() > 0.0f && !sebVar.M0) {
                    if (sebVar.R1 || sebVar.N0.getTranslationY() >= sebVar.N0.getPadding()) {
                        z2 = false;
                    }
                    sebVar.d(z2);
                }
            }
            sebVar.M0 = false;
            sebVar.X = false;
            sebVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        seb sebVar = this.u0;
        return (height - sebVar.r.getBottom()) + sebVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        seb sebVar = this.u0;
        return (height - sebVar.c0) - sebVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        su suVar;
        t34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        seb sebVar = this.u0;
        int i6 = sebVar.a0;
        int measuredHeight2 = sebVar.n0.getMeasuredHeight();
        if (sebVar.W) {
            i6 = 0;
        }
        int i7 = sebVar.T;
        int b = owe.b((measuredWidth - i7) / 2, sebVar.Z, (measuredWidth - sebVar.b0) - i7);
        int i8 = sebVar.T + b;
        if (sebVar.W) {
            i5 = sebVar.U;
        } else {
            int i9 = sebVar.c0;
            int i10 = sebVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (sebVar.K) {
                float f = sebVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = sebVar.U;
                }
            }
            if (i11 - i6 >= hm.L(40.0f)) {
                i6 = i11;
            }
            i5 = sebVar.U;
        }
        sebVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        sebVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ceb cebVar = sebVar.E2;
        if (cebVar != null) {
            cebVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jv4 jv4Var = sebVar.N0;
        if (jv4Var != null) {
            jv4Var.layout((measuredWidth - jv4Var.getMeasuredWidth()) / 2, 0, (sebVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ieb iebVar = sebVar.d1;
        if (iebVar != null && (emojiView = iebVar.f.getEmojiView()) != null) {
            emojiView.layout(sebVar.Z, (measuredHeight - sebVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - sebVar.b0, measuredHeight - sebVar.c0);
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            t34 t34Var = wdbVar.j2;
            if (t34Var != null) {
                t34Var.layout(sebVar.Z, (measuredHeight - sebVar.c0) - t34Var.getMeasuredHeight(), measuredWidth - sebVar.b0, measuredHeight - sebVar.c0);
            }
            x69 x69Var = sebVar.w1.P1;
            if (x69Var != null) {
                int i12 = sebVar.Z;
                x69Var.layout(i12, sebVar.a0, x69Var.getMeasuredWidth() + i12, sebVar.w1.P1.getMeasuredHeight() + sebVar.a0);
                if (sebVar.w1.P1.getReactionsWindow() != null) {
                    suVar = sebVar.w1.P1.getReactionsWindow().c;
                } else {
                    suVar = null;
                }
                if (suVar != null) {
                    int i13 = sebVar.Z;
                    suVar.layout(i13, sebVar.a0, suVar.getMeasuredWidth() + i13, suVar.getMeasuredHeight() + sebVar.a0);
                }
            }
        }
        deb debVar = sebVar.s1;
        if (debVar != null) {
            debVar.e.setPadding(0, sebVar.a0, 0, sebVar.c0);
            sebVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            sebVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        eeb eebVar = sebVar.t1;
        if (eebVar != null) {
            eebVar.f.setPadding(0, sebVar.a0, 0, sebVar.c0);
            sebVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            sebVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof lr3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof l21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int f;
        int i3;
        int i4;
        int i5;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        seb sebVar = this.u0;
        int i6 = (size - sebVar.Z) - sebVar.b0;
        int i7 = sebVar.a0;
        int i8 = sebVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int L = hm.L(48.0f);
        sebVar.V = L;
        int i9 = ceil + L;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            sebVar.T = i6;
            sebVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            sebVar.W = z;
        } else {
            sebVar.W = false;
            sebVar.U = te4.f(size2, L, i8, i7);
            sebVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - sebVar.U;
        if (sebVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        sebVar.V = Utilities.j(i11 - i3, hm.L(68.0f), hm.L(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (sebVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        sebVar.r.measure(View.MeasureSpec.makeMeasureSpec(sebVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(sebVar.U + sebVar.V, 1073741824));
        sebVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ceb cebVar = sebVar.E2;
        if (cebVar != null) {
            cebVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jv4 jv4Var = sebVar.N0;
        if (jv4Var != null) {
            jv4Var.measure(View.MeasureSpec.makeMeasureSpec(sebVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        ieb iebVar = sebVar.d1;
        if (iebVar != null) {
            t34 emojiView = iebVar.f.getEmojiView();
            Q();
            hm.L(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            t34 t34Var = wdbVar.j2;
            if (t34Var != null) {
                t34Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(sebVar.w1.j2.getLayoutParams().height, 1073741824));
            }
            x69 x69Var = sebVar.w1.P1;
            if (x69Var != null) {
                measureChild(x69Var, i, i2);
                if (sebVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(sebVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof lr3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof l21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int L2 = hm.L(340.0f);
                if (sebVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(L2, size2 - i5), 1073741824));
            }
        }
        deb debVar = sebVar.s1;
        if (debVar != null) {
            debVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            sebVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        eeb eebVar = sebVar.t1;
        if (eebVar != null) {
            eebVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            sebVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
