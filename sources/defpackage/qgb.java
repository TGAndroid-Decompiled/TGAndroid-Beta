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
public final class qgb extends sra {
    public final th4 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final rgb u0;

    public qgb(rgb rgbVar, Activity activity) {
        super(activity, null);
        this.u0 = rgbVar;
        this.q0 = false;
        this.m0 = new th4(activity, new ogb(this));
        this.n0 = new ScaleGestureDetector(activity, new pgb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        rgb rgbVar = this.u0;
        float width = bitmap.getWidth() / rgbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = rgbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = rgbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(rgbVar.i0.getX() + rgbVar.r.getX(), rgbVar.i0.getY() + rgbVar.r.getY());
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
        canvas.translate(rgbVar.r.getX(), rgbVar.r.getY());
        for (int i = 0; i < rgbVar.r.getChildCount(); i++) {
            View childAt = rgbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == rgbVar.i0) {
                    for (int i2 = 0; i2 < rgbVar.i0.getChildCount(); i2++) {
                        View childAt2 = rgbVar.i0.getChildAt(i2);
                        if (childAt2 != rgbVar.Y0 && childAt2 != rgbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qgb.dispatchDraw(android.graphics.Canvas):void");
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
        rgb rgbVar = this.u0;
        hm2 hm2Var = rgbVar.J0;
        boolean z2 = true;
        if (hm2Var != null && hm2Var.e) {
            float y = rgbVar.J0.getY() + rgbVar.j0.getY() + rgbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + rgbVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            rgbVar.J0.a(false, true);
            rgbVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.W(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (rgbVar.r.getTranslationY() > 0.0f) {
                if (rgbVar.L > 0.4f) {
                    rgbVar.p(true);
                } else {
                    rgbVar.c();
                }
            } else {
                fw4 fw4Var = rgbVar.N0;
                if (fw4Var != null && fw4Var.getTranslationY() > 0.0f && !rgbVar.M0) {
                    if (rgbVar.R1 || rgbVar.N0.getTranslationY() >= rgbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    rgbVar.d(z2);
                }
            }
            rgbVar.M0 = false;
            rgbVar.X = false;
            rgbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        rgb rgbVar = this.u0;
        return (height - rgbVar.r.getBottom()) + rgbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        rgb rgbVar = this.u0;
        return (height - rgbVar.c0) - rgbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        rt rtVar;
        w34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        rgb rgbVar = this.u0;
        int i6 = rgbVar.a0;
        int measuredHeight2 = rgbVar.n0.getMeasuredHeight();
        if (rgbVar.W) {
            i6 = 0;
        }
        int i7 = rgbVar.T;
        int b = xye.b((measuredWidth - i7) / 2, rgbVar.Z, (measuredWidth - rgbVar.b0) - i7);
        int i8 = rgbVar.T + b;
        if (rgbVar.W) {
            i5 = rgbVar.U;
        } else {
            int i9 = rgbVar.c0;
            int i10 = rgbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (rgbVar.K) {
                float f = rgbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = rgbVar.U;
                }
            }
            if (i11 - i6 >= gl.M(40.0f)) {
                i6 = i11;
            }
            i5 = rgbVar.U;
        }
        rgbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        rgbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        bgb bgbVar = rgbVar.E2;
        if (bgbVar != null) {
            bgbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        fw4 fw4Var = rgbVar.N0;
        if (fw4Var != null) {
            fw4Var.layout((measuredWidth - fw4Var.getMeasuredWidth()) / 2, 0, (rgbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        hgb hgbVar = rgbVar.d1;
        if (hgbVar != null && (emojiView = hgbVar.f.getEmojiView()) != null) {
            emojiView.layout(rgbVar.Z, (measuredHeight - rgbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - rgbVar.b0, measuredHeight - rgbVar.c0);
        }
        vfb vfbVar = rgbVar.w1;
        if (vfbVar != null) {
            w34 w34Var = vfbVar.j2;
            if (w34Var != null) {
                w34Var.layout(rgbVar.Z, (measuredHeight - rgbVar.c0) - w34Var.getMeasuredHeight(), measuredWidth - rgbVar.b0, measuredHeight - rgbVar.c0);
            }
            w89 w89Var = rgbVar.w1.P1;
            if (w89Var != null) {
                int i12 = rgbVar.Z;
                w89Var.layout(i12, rgbVar.a0, w89Var.getMeasuredWidth() + i12, rgbVar.w1.P1.getMeasuredHeight() + rgbVar.a0);
                if (rgbVar.w1.P1.getReactionsWindow() != null) {
                    rtVar = rgbVar.w1.P1.getReactionsWindow().c;
                } else {
                    rtVar = null;
                }
                if (rtVar != null) {
                    int i13 = rgbVar.Z;
                    rtVar.layout(i13, rgbVar.a0, rtVar.getMeasuredWidth() + i13, rtVar.getMeasuredHeight() + rgbVar.a0);
                }
            }
        }
        cgb cgbVar = rgbVar.s1;
        if (cgbVar != null) {
            cgbVar.e.setPadding(0, rgbVar.a0, 0, rgbVar.c0);
            rgbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            rgbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        dgb dgbVar = rgbVar.t1;
        if (dgbVar != null) {
            dgbVar.f.setPadding(0, rgbVar.a0, 0, rgbVar.c0);
            rgbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            rgbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof lr3) {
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
        rgb rgbVar = this.u0;
        int i6 = (size - rgbVar.Z) - rgbVar.b0;
        int i7 = rgbVar.a0;
        int i8 = rgbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = gl.M(48.0f);
        rgbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            rgbVar.T = i6;
            rgbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            rgbVar.W = z;
        } else {
            rgbVar.W = false;
            rgbVar.U = nf4.f(size2, M, i8, i7);
            rgbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - rgbVar.U;
        if (rgbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        rgbVar.V = Utilities.j(i11 - i3, gl.M(68.0f), gl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (rgbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        rgbVar.r.measure(View.MeasureSpec.makeMeasureSpec(rgbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(rgbVar.U + rgbVar.V, 1073741824));
        rgbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        bgb bgbVar = rgbVar.E2;
        if (bgbVar != null) {
            bgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        fw4 fw4Var = rgbVar.N0;
        if (fw4Var != null) {
            fw4Var.measure(View.MeasureSpec.makeMeasureSpec(rgbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        hgb hgbVar = rgbVar.d1;
        if (hgbVar != null) {
            w34 emojiView = hgbVar.f.getEmojiView();
            Q();
            gl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        vfb vfbVar = rgbVar.w1;
        if (vfbVar != null) {
            w34 w34Var = vfbVar.j2;
            if (w34Var != null) {
                w34Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(rgbVar.w1.j2.getLayoutParams().height, 1073741824));
            }
            w89 w89Var = rgbVar.w1.P1;
            if (w89Var != null) {
                measureChild(w89Var, i, i2);
                if (rgbVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(rgbVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof lr3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof x11) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = gl.M(340.0f);
                if (rgbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        cgb cgbVar = rgbVar.s1;
        if (cgbVar != null) {
            cgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            rgbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        dgb dgbVar = rgbVar.t1;
        if (dgbVar != null) {
            dgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            rgbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
