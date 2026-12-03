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
public final class nhb extends psa {
    public final do4 q0;
    public final ScaleGestureDetector r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public float v0;
    public float w0;
    public float x0;
    public final ohb y0;

    public nhb(ohb ohbVar, Activity activity) {
        super(activity, null);
        this.y0 = ohbVar;
        this.u0 = false;
        this.q0 = new do4(activity, new lhb(this));
        this.r0 = new ScaleGestureDetector(activity, new mhb(this));
    }

    public final void Z(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        ohb ohbVar = this.y0;
        float width = bitmap.getWidth() / ohbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = ohbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = ohbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(ohbVar.i0.getX() + ohbVar.r.getX(), ohbVar.i0.getY() + ohbVar.r.getY());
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
        canvas.translate(ohbVar.r.getX(), ohbVar.r.getY());
        for (int i = 0; i < ohbVar.r.getChildCount(); i++) {
            View childAt = ohbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == ohbVar.i0) {
                    for (int i2 = 0; i2 < ohbVar.i0.getChildCount(); i2++) {
                        View childAt2 = ohbVar.i0.getChildAt(i2);
                        if (childAt2 != ohbVar.Y0 && childAt2 != ohbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.y0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.s0 = false;
        ohb ohbVar = this.y0;
        wm2 wm2Var = ohbVar.J0;
        boolean z2 = true;
        if (wm2Var != null && wm2Var.e) {
            float y = ohbVar.J0.getY() + ohbVar.j0.getY() + ohbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + ohbVar.J0.getHeight()) || this.t0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.t0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            ohbVar.J0.a(false, true);
            ohbVar.m0(true);
        }
        if (this.t0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.t0 = false;
        }
        this.r0.onTouchEvent(motionEvent);
        this.q0.Y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.s0) {
            if (ohbVar.r.getTranslationY() > 0.0f) {
                if (ohbVar.L > 0.4f) {
                    ohbVar.p(true);
                } else {
                    ohbVar.c();
                }
            } else {
                bx4 bx4Var = ohbVar.N0;
                if (bx4Var != null && bx4Var.getTranslationY() > 0.0f && !ohbVar.M0) {
                    if (ohbVar.R1 || ohbVar.N0.getTranslationY() >= ohbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    ohbVar.d(z2);
                }
            }
            ohbVar.M0 = false;
            ohbVar.X = false;
            ohbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        ohb ohbVar = this.y0;
        return (height - ohbVar.r.getBottom()) + ohbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.y0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        ohb ohbVar = this.y0;
        return (height - ohbVar.c0) - ohbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fu fuVar;
        s44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ohb ohbVar = this.y0;
        int i6 = ohbVar.a0;
        int measuredHeight2 = ohbVar.n0.getMeasuredHeight();
        if (ohbVar.W) {
            i6 = 0;
        }
        int i7 = ohbVar.T;
        int b = yze.b((measuredWidth - i7) / 2, ohbVar.Z, (measuredWidth - ohbVar.b0) - i7);
        int i8 = ohbVar.T + b;
        if (ohbVar.W) {
            i5 = ohbVar.U;
        } else {
            int i9 = ohbVar.c0;
            int i10 = ohbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (ohbVar.K) {
                float f = ohbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = ohbVar.U;
                }
            }
            if (i11 - i6 >= pl.M(40.0f)) {
                i6 = i11;
            }
            i5 = ohbVar.U;
        }
        ohbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        ohbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ygb ygbVar = ohbVar.E2;
        if (ygbVar != null) {
            ygbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        bx4 bx4Var = ohbVar.N0;
        if (bx4Var != null) {
            bx4Var.layout((measuredWidth - bx4Var.getMeasuredWidth()) / 2, 0, (ohbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ehb ehbVar = ohbVar.d1;
        if (ehbVar != null && (emojiView = ehbVar.f.getEmojiView()) != null) {
            emojiView.layout(ohbVar.Z, (measuredHeight - ohbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - ohbVar.b0, measuredHeight - ohbVar.c0);
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            s44 s44Var = sgbVar.n2;
            if (s44Var != null) {
                s44Var.layout(ohbVar.Z, (measuredHeight - ohbVar.c0) - s44Var.getMeasuredHeight(), measuredWidth - ohbVar.b0, measuredHeight - ohbVar.c0);
            }
            s99 s99Var = ohbVar.w1.T1;
            if (s99Var != null) {
                int i12 = ohbVar.Z;
                s99Var.layout(i12, ohbVar.a0, s99Var.getMeasuredWidth() + i12, ohbVar.w1.T1.getMeasuredHeight() + ohbVar.a0);
                if (ohbVar.w1.T1.getReactionsWindow() != null) {
                    fuVar = ohbVar.w1.T1.getReactionsWindow().c;
                } else {
                    fuVar = null;
                }
                if (fuVar != null) {
                    int i13 = ohbVar.Z;
                    fuVar.layout(i13, ohbVar.a0, fuVar.getMeasuredWidth() + i13, fuVar.getMeasuredHeight() + ohbVar.a0);
                }
            }
        }
        zgb zgbVar = ohbVar.s1;
        if (zgbVar != null) {
            zgbVar.e.setPadding(0, ohbVar.a0, 0, ohbVar.c0);
            ohbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            ohbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        ahb ahbVar = ohbVar.t1;
        if (ahbVar != null) {
            ahbVar.f.setPadding(0, ohbVar.a0, 0, ohbVar.c0);
            ohbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            ohbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof gs3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof k21) {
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
        ohb ohbVar = this.y0;
        int i6 = (size - ohbVar.Z) - ohbVar.b0;
        int i7 = ohbVar.a0;
        int i8 = ohbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = pl.M(48.0f);
        ohbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            ohbVar.T = i6;
            ohbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            ohbVar.W = z;
        } else {
            ohbVar.W = false;
            ohbVar.U = en4.f(size2, M, i8, i7);
            ohbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - ohbVar.U;
        if (ohbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        ohbVar.V = Utilities.j(i11 - i3, pl.M(68.0f), pl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (ohbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        ohbVar.r.measure(View.MeasureSpec.makeMeasureSpec(ohbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(ohbVar.U + ohbVar.V, 1073741824));
        ohbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ygb ygbVar = ohbVar.E2;
        if (ygbVar != null) {
            ygbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        bx4 bx4Var = ohbVar.N0;
        if (bx4Var != null) {
            bx4Var.measure(View.MeasureSpec.makeMeasureSpec(ohbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        ehb ehbVar = ohbVar.d1;
        if (ehbVar != null) {
            s44 emojiView = ehbVar.f.getEmojiView();
            R();
            pl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            s44 s44Var = sgbVar.n2;
            if (s44Var != null) {
                s44Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(ohbVar.w1.n2.getLayoutParams().height, 1073741824));
            }
            s99 s99Var = ohbVar.w1.T1;
            if (s99Var != null) {
                measureChild(s99Var, i, i2);
                if (ohbVar.w1.T1.getReactionsWindow() != null) {
                    measureChild(ohbVar.w1.T1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof gs3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof k21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = pl.M(340.0f);
                if (ohbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        zgb zgbVar = ohbVar.s1;
        if (zgbVar != null) {
            zgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            ohbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        ahb ahbVar = ohbVar.t1;
        if (ahbVar != null) {
            ahbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            ohbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
