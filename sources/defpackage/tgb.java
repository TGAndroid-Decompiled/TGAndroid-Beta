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
public final class tgb extends vra {
    public final uh4 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final ugb u0;

    public tgb(ugb ugbVar, Activity activity) {
        super(activity, null);
        this.u0 = ugbVar;
        this.q0 = false;
        this.m0 = new uh4(activity, new rgb(this));
        this.n0 = new ScaleGestureDetector(activity, new sgb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        ugb ugbVar = this.u0;
        float width = bitmap.getWidth() / ugbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = ugbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = ugbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(ugbVar.i0.getX() + ugbVar.r.getX(), ugbVar.i0.getY() + ugbVar.r.getY());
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
        canvas.translate(ugbVar.r.getX(), ugbVar.r.getY());
        for (int i = 0; i < ugbVar.r.getChildCount(); i++) {
            View childAt = ugbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == ugbVar.i0) {
                    for (int i2 = 0; i2 < ugbVar.i0.getChildCount(); i2++) {
                        View childAt2 = ugbVar.i0.getChildAt(i2);
                        if (childAt2 != ugbVar.Y0 && childAt2 != ugbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tgb.dispatchDraw(android.graphics.Canvas):void");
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
        ugb ugbVar = this.u0;
        hm2 hm2Var = ugbVar.J0;
        boolean z2 = true;
        if (hm2Var != null && hm2Var.e) {
            float y = ugbVar.J0.getY() + ugbVar.j0.getY() + ugbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + ugbVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            ugbVar.J0.a(false, true);
            ugbVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.W(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (ugbVar.r.getTranslationY() > 0.0f) {
                if (ugbVar.L > 0.4f) {
                    ugbVar.p(true);
                } else {
                    ugbVar.c();
                }
            } else {
                gw4 gw4Var = ugbVar.N0;
                if (gw4Var != null && gw4Var.getTranslationY() > 0.0f && !ugbVar.M0) {
                    if (ugbVar.R1 || ugbVar.N0.getTranslationY() >= ugbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    ugbVar.d(z2);
                }
            }
            ugbVar.M0 = false;
            ugbVar.X = false;
            ugbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        ugb ugbVar = this.u0;
        return (height - ugbVar.r.getBottom()) + ugbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        ugb ugbVar = this.u0;
        return (height - ugbVar.c0) - ugbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        rt rtVar;
        x34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ugb ugbVar = this.u0;
        int i6 = ugbVar.a0;
        int measuredHeight2 = ugbVar.n0.getMeasuredHeight();
        if (ugbVar.W) {
            i6 = 0;
        }
        int i7 = ugbVar.T;
        int b = aze.b((measuredWidth - i7) / 2, ugbVar.Z, (measuredWidth - ugbVar.b0) - i7);
        int i8 = ugbVar.T + b;
        if (ugbVar.W) {
            i5 = ugbVar.U;
        } else {
            int i9 = ugbVar.c0;
            int i10 = ugbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (ugbVar.K) {
                float f = ugbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = ugbVar.U;
                }
            }
            if (i11 - i6 >= gl.M(40.0f)) {
                i6 = i11;
            }
            i5 = ugbVar.U;
        }
        ugbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        ugbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        egb egbVar = ugbVar.E2;
        if (egbVar != null) {
            egbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        gw4 gw4Var = ugbVar.N0;
        if (gw4Var != null) {
            gw4Var.layout((measuredWidth - gw4Var.getMeasuredWidth()) / 2, 0, (ugbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null && (emojiView = kgbVar.f.getEmojiView()) != null) {
            emojiView.layout(ugbVar.Z, (measuredHeight - ugbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - ugbVar.b0, measuredHeight - ugbVar.c0);
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            x34 x34Var = yfbVar.j2;
            if (x34Var != null) {
                x34Var.layout(ugbVar.Z, (measuredHeight - ugbVar.c0) - x34Var.getMeasuredHeight(), measuredWidth - ugbVar.b0, measuredHeight - ugbVar.c0);
            }
            y89 y89Var = ugbVar.w1.P1;
            if (y89Var != null) {
                int i12 = ugbVar.Z;
                y89Var.layout(i12, ugbVar.a0, y89Var.getMeasuredWidth() + i12, ugbVar.w1.P1.getMeasuredHeight() + ugbVar.a0);
                if (ugbVar.w1.P1.getReactionsWindow() != null) {
                    rtVar = ugbVar.w1.P1.getReactionsWindow().c;
                } else {
                    rtVar = null;
                }
                if (rtVar != null) {
                    int i13 = ugbVar.Z;
                    rtVar.layout(i13, ugbVar.a0, rtVar.getMeasuredWidth() + i13, rtVar.getMeasuredHeight() + ugbVar.a0);
                }
            }
        }
        fgb fgbVar = ugbVar.s1;
        if (fgbVar != null) {
            fgbVar.e.setPadding(0, ugbVar.a0, 0, ugbVar.c0);
            ugbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            ugbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        ggb ggbVar = ugbVar.t1;
        if (ggbVar != null) {
            ggbVar.f.setPadding(0, ugbVar.a0, 0, ugbVar.c0);
            ugbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            ugbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof mr3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof x11) {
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
        ugb ugbVar = this.u0;
        int i6 = (size - ugbVar.Z) - ugbVar.b0;
        int i7 = ugbVar.a0;
        int i8 = ugbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = gl.M(48.0f);
        ugbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            ugbVar.T = i6;
            ugbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            ugbVar.W = z;
        } else {
            ugbVar.W = false;
            ugbVar.U = of4.f(size2, M, i8, i7);
            ugbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - ugbVar.U;
        if (ugbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        ugbVar.V = Utilities.j(i11 - i3, gl.M(68.0f), gl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (ugbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        ugbVar.r.measure(View.MeasureSpec.makeMeasureSpec(ugbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(ugbVar.U + ugbVar.V, 1073741824));
        ugbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        egb egbVar = ugbVar.E2;
        if (egbVar != null) {
            egbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        gw4 gw4Var = ugbVar.N0;
        if (gw4Var != null) {
            gw4Var.measure(View.MeasureSpec.makeMeasureSpec(ugbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null) {
            x34 emojiView = kgbVar.f.getEmojiView();
            Q();
            gl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            x34 x34Var = yfbVar.j2;
            if (x34Var != null) {
                x34Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(ugbVar.w1.j2.getLayoutParams().height, 1073741824));
            }
            y89 y89Var = ugbVar.w1.P1;
            if (y89Var != null) {
                measureChild(y89Var, i, i2);
                if (ugbVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(ugbVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof mr3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof x11) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = gl.M(340.0f);
                if (ugbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        fgb fgbVar = ugbVar.s1;
        if (fgbVar != null) {
            fgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            ugbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        ggb ggbVar = ugbVar.t1;
        if (ggbVar != null) {
            ggbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            ugbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
