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
public final class tub extends j5b {
    public final mo4 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final uub i0;

    public tub(uub uubVar, Activity activity) {
        super(activity, null);
        this.i0 = uubVar;
        this.e0 = false;
        this.a0 = new mo4(activity, new rub(this));
        this.b0 = new ScaleGestureDetector(activity, new sub(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        uub uubVar = this.i0;
        float width = bitmap.getWidth() / uubVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = uubVar.b1.getTextureView();
        if (textureView == null) {
            textureView = uubVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(uubVar.l0.getX() + uubVar.r.getX(), uubVar.l0.getY() + uubVar.r.getY());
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
        canvas.translate(uubVar.r.getX(), uubVar.r.getY());
        for (int i = 0; i < uubVar.r.getChildCount(); i++) {
            View childAt = uubVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == uubVar.l0) {
                    for (int i2 = 0; i2 < uubVar.l0.getChildCount(); i2++) {
                        View childAt2 = uubVar.l0.getChildAt(i2);
                        if (childAt2 != uubVar.b1 && childAt2 != uubVar.F0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tub.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.i0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.c0 = false;
        uub uubVar = this.i0;
        tp2 tp2Var = uubVar.M0;
        boolean z2 = true;
        if (tp2Var != null && tp2Var.e) {
            float y = uubVar.M0.getY() + uubVar.m0.getY() + uubVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + uubVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            uubVar.M0.a(false, true);
            uubVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.u(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (uubVar.r.getTranslationY() > 0.0f) {
                if (uubVar.O > 0.4f) {
                    uubVar.p(true);
                } else {
                    uubVar.c();
                }
            } else {
                n35 n35Var = uubVar.Q0;
                if (n35Var != null && n35Var.getTranslationY() > 0.0f && !uubVar.P0) {
                    if (uubVar.U1 || uubVar.Q0.getTranslationY() >= uubVar.Q0.getPadding()) {
                        z2 = false;
                    }
                    uubVar.d(z2);
                }
            }
            uubVar.P0 = false;
            uubVar.a0 = false;
            uubVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        uub uubVar = this.i0;
        return (height - uubVar.r.getBottom()) + uubVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        uub uubVar = this.i0;
        return (height - uubVar.f0) - uubVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xfa xfaVar;
        n94 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        uub uubVar = this.i0;
        int i6 = uubVar.d0;
        int measuredHeight2 = uubVar.q0.getMeasuredHeight();
        if (uubVar.Z) {
            i6 = 0;
        }
        int i7 = uubVar.W;
        int b = igf.b((measuredWidth - i7) / 2, uubVar.c0, (measuredWidth - uubVar.e0) - i7);
        int i8 = uubVar.W + b;
        if (uubVar.Z) {
            i5 = uubVar.X;
        } else {
            int i9 = uubVar.f0;
            int i10 = uubVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (uubVar.N) {
                float f = uubVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = uubVar.X;
                }
            }
            if (i11 - i6 >= cn.M(40.0f)) {
                i6 = i11;
            }
            i5 = uubVar.X;
        }
        uubVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        uubVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        eub eubVar = uubVar.H2;
        if (eubVar != null) {
            eubVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        n35 n35Var = uubVar.Q0;
        if (n35Var != null) {
            n35Var.layout((measuredWidth - n35Var.getMeasuredWidth()) / 2, 0, (uubVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        kub kubVar = uubVar.g1;
        if (kubVar != null && (emojiView = kubVar.f.getEmojiView()) != null) {
            emojiView.layout(uubVar.c0, (measuredHeight - uubVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - uubVar.e0, measuredHeight - uubVar.f0);
        }
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            n94 n94Var = ytbVar.Z1;
            if (n94Var != null) {
                n94Var.layout(uubVar.c0, (measuredHeight - uubVar.f0) - n94Var.getMeasuredHeight(), measuredWidth - uubVar.e0, measuredHeight - uubVar.f0);
            }
            bl9 bl9Var = uubVar.z1.F1;
            if (bl9Var != null) {
                int i12 = uubVar.c0;
                bl9Var.layout(i12, uubVar.d0, bl9Var.getMeasuredWidth() + i12, uubVar.z1.F1.getMeasuredHeight() + uubVar.d0);
                if (uubVar.z1.F1.getReactionsWindow() != null) {
                    xfaVar = uubVar.z1.F1.getReactionsWindow().c;
                } else {
                    xfaVar = null;
                }
                if (xfaVar != null) {
                    int i13 = uubVar.c0;
                    xfaVar.layout(i13, uubVar.d0, xfaVar.getMeasuredWidth() + i13, xfaVar.getMeasuredHeight() + uubVar.d0);
                }
            }
        }
        fub fubVar = uubVar.v1;
        if (fubVar != null) {
            fubVar.e.setPadding(0, uubVar.d0, 0, uubVar.f0);
            uubVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            uubVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        gub gubVar = uubVar.w1;
        if (gubVar != null) {
            gubVar.f.setPadding(0, uubVar.d0, 0, uubVar.f0);
            uubVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            uubVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof zw3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof k41) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        uub uubVar = this.i0;
        int i7 = (size - uubVar.c0) - uubVar.e0;
        int i8 = uubVar.d0;
        int i9 = uubVar.f0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = cn.M(48.0f);
        uubVar.Y = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            uubVar.W = i7;
            uubVar.X = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            uubVar.Z = z;
        } else {
            uubVar.Z = false;
            uubVar.X = ((size2 - M) - i9) - i8;
            uubVar.W = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - uubVar.X;
        if (uubVar.Z) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        uubVar.Y = Utilities.j(i12 - i4, cn.M(68.0f), cn.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (uubVar.Z) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        uubVar.r.measure(View.MeasureSpec.makeMeasureSpec(uubVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(uubVar.X + uubVar.Y, 1073741824));
        uubVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        eub eubVar = uubVar.H2;
        if (eubVar != null) {
            eubVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        n35 n35Var = uubVar.Q0;
        if (n35Var != null) {
            n35Var.measure(View.MeasureSpec.makeMeasureSpec(uubVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        kub kubVar = uubVar.g1;
        if (kubVar != null) {
            n94 emojiView = kubVar.f.getEmojiView();
            J();
            cn.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            n94 n94Var = ytbVar.Z1;
            if (n94Var != null) {
                n94Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(uubVar.z1.Z1.getLayoutParams().height, 1073741824));
            }
            bl9 bl9Var = uubVar.z1.F1;
            if (bl9Var != null) {
                measureChild(bl9Var, i, i2);
                if (uubVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(uubVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof zw3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof k41) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = cn.M(340.0f);
                if (uubVar.Z) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        fub fubVar = uubVar.v1;
        if (fubVar != null) {
            fubVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            uubVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        gub gubVar = uubVar.w1;
        if (gubVar != null) {
            gubVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            uubVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
