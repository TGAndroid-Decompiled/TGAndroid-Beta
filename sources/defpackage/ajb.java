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
public final class ajb extends bua {
    public final yi4 q0;
    public final ScaleGestureDetector r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public float v0;
    public float w0;
    public float x0;
    public final bjb y0;

    public ajb(bjb bjbVar, Activity activity) {
        super(activity, null);
        this.y0 = bjbVar;
        this.u0 = false;
        this.q0 = new yi4(activity, new yib(this));
        this.r0 = new ScaleGestureDetector(activity, new zib(this));
    }

    public final void Z(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        bjb bjbVar = this.y0;
        float width = bitmap.getWidth() / bjbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = bjbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = bjbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(bjbVar.i0.getX() + bjbVar.r.getX(), bjbVar.i0.getY() + bjbVar.r.getY());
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
        canvas.translate(bjbVar.r.getX(), bjbVar.r.getY());
        for (int i = 0; i < bjbVar.r.getChildCount(); i++) {
            View childAt = bjbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == bjbVar.i0) {
                    for (int i2 = 0; i2 < bjbVar.i0.getChildCount(); i2++) {
                        View childAt2 = bjbVar.i0.getChildAt(i2);
                        if (childAt2 != bjbVar.Y0 && childAt2 != bjbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ajb.dispatchDraw(android.graphics.Canvas):void");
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
        bjb bjbVar = this.y0;
        vm2 vm2Var = bjbVar.J0;
        boolean z2 = true;
        if (vm2Var != null && vm2Var.e) {
            float y = bjbVar.J0.getY() + bjbVar.j0.getY() + bjbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + bjbVar.J0.getHeight()) || this.t0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.t0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            bjbVar.J0.a(false, true);
            bjbVar.m0(true);
        }
        if (this.t0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.t0 = false;
        }
        this.r0.onTouchEvent(motionEvent);
        this.q0.E(motionEvent);
        if (motionEvent.getAction() == 1 && !this.s0) {
            if (bjbVar.r.getTranslationY() > 0.0f) {
                if (bjbVar.L > 0.4f) {
                    bjbVar.p(true);
                } else {
                    bjbVar.c();
                }
            } else {
                jx4 jx4Var = bjbVar.N0;
                if (jx4Var != null && jx4Var.getTranslationY() > 0.0f && !bjbVar.M0) {
                    if (bjbVar.R1 || bjbVar.N0.getTranslationY() >= bjbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    bjbVar.d(z2);
                }
            }
            bjbVar.M0 = false;
            bjbVar.X = false;
            bjbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        bjb bjbVar = this.y0;
        return (height - bjbVar.r.getBottom()) + bjbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.y0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        bjb bjbVar = this.y0;
        return (height - bjbVar.c0) - bjbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fu fuVar;
        s44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bjb bjbVar = this.y0;
        int i6 = bjbVar.a0;
        int measuredHeight2 = bjbVar.n0.getMeasuredHeight();
        if (bjbVar.W) {
            i6 = 0;
        }
        int i7 = bjbVar.T;
        int b = p1f.b((measuredWidth - i7) / 2, bjbVar.Z, (measuredWidth - bjbVar.b0) - i7);
        int i8 = bjbVar.T + b;
        if (bjbVar.W) {
            i5 = bjbVar.U;
        } else {
            int i9 = bjbVar.c0;
            int i10 = bjbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (bjbVar.K) {
                float f = bjbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = bjbVar.U;
                }
            }
            if (i11 - i6 >= pl.M(40.0f)) {
                i6 = i11;
            }
            i5 = bjbVar.U;
        }
        bjbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        bjbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        lib libVar = bjbVar.E2;
        if (libVar != null) {
            libVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jx4 jx4Var = bjbVar.N0;
        if (jx4Var != null) {
            jx4Var.layout((measuredWidth - jx4Var.getMeasuredWidth()) / 2, 0, (bjbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        rib ribVar = bjbVar.d1;
        if (ribVar != null && (emojiView = ribVar.f.getEmojiView()) != null) {
            emojiView.layout(bjbVar.Z, (measuredHeight - bjbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - bjbVar.b0, measuredHeight - bjbVar.c0);
        }
        fib fibVar = bjbVar.w1;
        if (fibVar != null) {
            s44 s44Var = fibVar.n2;
            if (s44Var != null) {
                s44Var.layout(bjbVar.Z, (measuredHeight - bjbVar.c0) - s44Var.getMeasuredHeight(), measuredWidth - bjbVar.b0, measuredHeight - bjbVar.c0);
            }
            za9 za9Var = bjbVar.w1.T1;
            if (za9Var != null) {
                int i12 = bjbVar.Z;
                za9Var.layout(i12, bjbVar.a0, za9Var.getMeasuredWidth() + i12, bjbVar.w1.T1.getMeasuredHeight() + bjbVar.a0);
                if (bjbVar.w1.T1.getReactionsWindow() != null) {
                    fuVar = bjbVar.w1.T1.getReactionsWindow().c;
                } else {
                    fuVar = null;
                }
                if (fuVar != null) {
                    int i13 = bjbVar.Z;
                    fuVar.layout(i13, bjbVar.a0, fuVar.getMeasuredWidth() + i13, fuVar.getMeasuredHeight() + bjbVar.a0);
                }
            }
        }
        mib mibVar = bjbVar.s1;
        if (mibVar != null) {
            mibVar.e.setPadding(0, bjbVar.a0, 0, bjbVar.c0);
            bjbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            bjbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        nib nibVar = bjbVar.t1;
        if (nibVar != null) {
            nibVar.f.setPadding(0, bjbVar.a0, 0, bjbVar.c0);
            bjbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            bjbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof hs3) {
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
        bjb bjbVar = this.y0;
        int i6 = (size - bjbVar.Z) - bjbVar.b0;
        int i7 = bjbVar.a0;
        int i8 = bjbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = pl.M(48.0f);
        bjbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            bjbVar.T = i6;
            bjbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            bjbVar.W = z;
        } else {
            bjbVar.W = false;
            bjbVar.U = tg4.f(size2, M, i8, i7);
            bjbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - bjbVar.U;
        if (bjbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        bjbVar.V = Utilities.j(i11 - i3, pl.M(68.0f), pl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (bjbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        bjbVar.r.measure(View.MeasureSpec.makeMeasureSpec(bjbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(bjbVar.U + bjbVar.V, 1073741824));
        bjbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        lib libVar = bjbVar.E2;
        if (libVar != null) {
            libVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jx4 jx4Var = bjbVar.N0;
        if (jx4Var != null) {
            jx4Var.measure(View.MeasureSpec.makeMeasureSpec(bjbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        rib ribVar = bjbVar.d1;
        if (ribVar != null) {
            s44 emojiView = ribVar.f.getEmojiView();
            R();
            pl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        fib fibVar = bjbVar.w1;
        if (fibVar != null) {
            s44 s44Var = fibVar.n2;
            if (s44Var != null) {
                s44Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(bjbVar.w1.n2.getLayoutParams().height, 1073741824));
            }
            za9 za9Var = bjbVar.w1.T1;
            if (za9Var != null) {
                measureChild(za9Var, i, i2);
                if (bjbVar.w1.T1.getReactionsWindow() != null) {
                    measureChild(bjbVar.w1.T1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof hs3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof k21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = pl.M(340.0f);
                if (bjbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        mib mibVar = bjbVar.s1;
        if (mibVar != null) {
            mibVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            bjbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        nib nibVar = bjbVar.t1;
        if (nibVar != null) {
            nibVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            bjbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
