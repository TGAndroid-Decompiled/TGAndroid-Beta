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
public final class mhb extends osa {
    public final bo4 q0;
    public final ScaleGestureDetector r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public float v0;
    public float w0;
    public float x0;
    public final nhb y0;

    public mhb(nhb nhbVar, Activity activity) {
        super(activity, null);
        this.y0 = nhbVar;
        this.u0 = false;
        this.q0 = new bo4(activity, new khb(this));
        this.r0 = new ScaleGestureDetector(activity, new lhb(this));
    }

    public final void Z(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        nhb nhbVar = this.y0;
        float width = bitmap.getWidth() / nhbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = nhbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = nhbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(nhbVar.i0.getX() + nhbVar.r.getX(), nhbVar.i0.getY() + nhbVar.r.getY());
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
        canvas.translate(nhbVar.r.getX(), nhbVar.r.getY());
        for (int i = 0; i < nhbVar.r.getChildCount(); i++) {
            View childAt = nhbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == nhbVar.i0) {
                    for (int i2 = 0; i2 < nhbVar.i0.getChildCount(); i2++) {
                        View childAt2 = nhbVar.i0.getChildAt(i2);
                        if (childAt2 != nhbVar.Y0 && childAt2 != nhbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhb.dispatchDraw(android.graphics.Canvas):void");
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
        nhb nhbVar = this.y0;
        vm2 vm2Var = nhbVar.J0;
        boolean z2 = true;
        if (vm2Var != null && vm2Var.e) {
            float y = nhbVar.J0.getY() + nhbVar.j0.getY() + nhbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + nhbVar.J0.getHeight()) || this.t0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.t0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            nhbVar.J0.a(false, true);
            nhbVar.m0(true);
        }
        if (this.t0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.t0 = false;
        }
        this.r0.onTouchEvent(motionEvent);
        this.q0.Y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.s0) {
            if (nhbVar.r.getTranslationY() > 0.0f) {
                if (nhbVar.L > 0.4f) {
                    nhbVar.p(true);
                } else {
                    nhbVar.c();
                }
            } else {
                zw4 zw4Var = nhbVar.N0;
                if (zw4Var != null && zw4Var.getTranslationY() > 0.0f && !nhbVar.M0) {
                    if (nhbVar.R1 || nhbVar.N0.getTranslationY() >= nhbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    nhbVar.d(z2);
                }
            }
            nhbVar.M0 = false;
            nhbVar.X = false;
            nhbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        nhb nhbVar = this.y0;
        return (height - nhbVar.r.getBottom()) + nhbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.y0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        nhb nhbVar = this.y0;
        return (height - nhbVar.c0) - nhbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        eu euVar;
        r44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nhb nhbVar = this.y0;
        int i6 = nhbVar.a0;
        int measuredHeight2 = nhbVar.n0.getMeasuredHeight();
        if (nhbVar.W) {
            i6 = 0;
        }
        int i7 = nhbVar.T;
        int b = yze.b((measuredWidth - i7) / 2, nhbVar.Z, (measuredWidth - nhbVar.b0) - i7);
        int i8 = nhbVar.T + b;
        if (nhbVar.W) {
            i5 = nhbVar.U;
        } else {
            int i9 = nhbVar.c0;
            int i10 = nhbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (nhbVar.K) {
                float f = nhbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = nhbVar.U;
                }
            }
            if (i11 - i6 >= ol.M(40.0f)) {
                i6 = i11;
            }
            i5 = nhbVar.U;
        }
        nhbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        nhbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        xgb xgbVar = nhbVar.E2;
        if (xgbVar != null) {
            xgbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        zw4 zw4Var = nhbVar.N0;
        if (zw4Var != null) {
            zw4Var.layout((measuredWidth - zw4Var.getMeasuredWidth()) / 2, 0, (nhbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        dhb dhbVar = nhbVar.d1;
        if (dhbVar != null && (emojiView = dhbVar.f.getEmojiView()) != null) {
            emojiView.layout(nhbVar.Z, (measuredHeight - nhbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - nhbVar.b0, measuredHeight - nhbVar.c0);
        }
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            r44 r44Var = rgbVar.n2;
            if (r44Var != null) {
                r44Var.layout(nhbVar.Z, (measuredHeight - nhbVar.c0) - r44Var.getMeasuredHeight(), measuredWidth - nhbVar.b0, measuredHeight - nhbVar.c0);
            }
            q99 q99Var = nhbVar.w1.T1;
            if (q99Var != null) {
                int i12 = nhbVar.Z;
                q99Var.layout(i12, nhbVar.a0, q99Var.getMeasuredWidth() + i12, nhbVar.w1.T1.getMeasuredHeight() + nhbVar.a0);
                if (nhbVar.w1.T1.getReactionsWindow() != null) {
                    euVar = nhbVar.w1.T1.getReactionsWindow().c;
                } else {
                    euVar = null;
                }
                if (euVar != null) {
                    int i13 = nhbVar.Z;
                    euVar.layout(i13, nhbVar.a0, euVar.getMeasuredWidth() + i13, euVar.getMeasuredHeight() + nhbVar.a0);
                }
            }
        }
        ygb ygbVar = nhbVar.s1;
        if (ygbVar != null) {
            ygbVar.e.setPadding(0, nhbVar.a0, 0, nhbVar.c0);
            nhbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            nhbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        zgb zgbVar = nhbVar.t1;
        if (zgbVar != null) {
            zgbVar.f.setPadding(0, nhbVar.a0, 0, nhbVar.c0);
            nhbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            nhbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof fs3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof j21) {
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
        nhb nhbVar = this.y0;
        int i6 = (size - nhbVar.Z) - nhbVar.b0;
        int i7 = nhbVar.a0;
        int i8 = nhbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = ol.M(48.0f);
        nhbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            nhbVar.T = i6;
            nhbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            nhbVar.W = z;
        } else {
            nhbVar.W = false;
            nhbVar.U = ig4.f(size2, M, i8, i7);
            nhbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - nhbVar.U;
        if (nhbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        nhbVar.V = Utilities.j(i11 - i3, ol.M(68.0f), ol.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (nhbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        nhbVar.r.measure(View.MeasureSpec.makeMeasureSpec(nhbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(nhbVar.U + nhbVar.V, 1073741824));
        nhbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        xgb xgbVar = nhbVar.E2;
        if (xgbVar != null) {
            xgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        zw4 zw4Var = nhbVar.N0;
        if (zw4Var != null) {
            zw4Var.measure(View.MeasureSpec.makeMeasureSpec(nhbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        dhb dhbVar = nhbVar.d1;
        if (dhbVar != null) {
            r44 emojiView = dhbVar.f.getEmojiView();
            R();
            ol.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            r44 r44Var = rgbVar.n2;
            if (r44Var != null) {
                r44Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(nhbVar.w1.n2.getLayoutParams().height, 1073741824));
            }
            q99 q99Var = nhbVar.w1.T1;
            if (q99Var != null) {
                measureChild(q99Var, i, i2);
                if (nhbVar.w1.T1.getReactionsWindow() != null) {
                    measureChild(nhbVar.w1.T1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof fs3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof j21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = ol.M(340.0f);
                if (nhbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        ygb ygbVar = nhbVar.s1;
        if (ygbVar != null) {
            ygbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            nhbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        zgb zgbVar = nhbVar.t1;
        if (zgbVar != null) {
            zgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            nhbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
