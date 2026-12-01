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
public final class ugb extends wra {
    public final th4 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final vgb u0;

    public ugb(vgb vgbVar, Activity activity) {
        super(activity, null);
        this.u0 = vgbVar;
        this.q0 = false;
        this.m0 = new th4(activity, new sgb(this));
        this.n0 = new ScaleGestureDetector(activity, new tgb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        vgb vgbVar = this.u0;
        float width = bitmap.getWidth() / vgbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = vgbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = vgbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(vgbVar.i0.getX() + vgbVar.r.getX(), vgbVar.i0.getY() + vgbVar.r.getY());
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
        canvas.translate(vgbVar.r.getX(), vgbVar.r.getY());
        for (int i = 0; i < vgbVar.r.getChildCount(); i++) {
            View childAt = vgbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == vgbVar.i0) {
                    for (int i2 = 0; i2 < vgbVar.i0.getChildCount(); i2++) {
                        View childAt2 = vgbVar.i0.getChildAt(i2);
                        if (childAt2 != vgbVar.Y0 && childAt2 != vgbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.dispatchDraw(android.graphics.Canvas):void");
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
        vgb vgbVar = this.u0;
        hm2 hm2Var = vgbVar.J0;
        boolean z2 = true;
        if (hm2Var != null && hm2Var.e) {
            float y = vgbVar.J0.getY() + vgbVar.j0.getY() + vgbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + vgbVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            vgbVar.J0.a(false, true);
            vgbVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.W(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (vgbVar.r.getTranslationY() > 0.0f) {
                if (vgbVar.L > 0.4f) {
                    vgbVar.p(true);
                } else {
                    vgbVar.c();
                }
            } else {
                fw4 fw4Var = vgbVar.N0;
                if (fw4Var != null && fw4Var.getTranslationY() > 0.0f && !vgbVar.M0) {
                    if (vgbVar.R1 || vgbVar.N0.getTranslationY() >= vgbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    vgbVar.d(z2);
                }
            }
            vgbVar.M0 = false;
            vgbVar.X = false;
            vgbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        vgb vgbVar = this.u0;
        return (height - vgbVar.r.getBottom()) + vgbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        vgb vgbVar = this.u0;
        return (height - vgbVar.c0) - vgbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        rt rtVar;
        w34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        vgb vgbVar = this.u0;
        int i6 = vgbVar.a0;
        int measuredHeight2 = vgbVar.n0.getMeasuredHeight();
        if (vgbVar.W) {
            i6 = 0;
        }
        int i7 = vgbVar.T;
        int b = bze.b((measuredWidth - i7) / 2, vgbVar.Z, (measuredWidth - vgbVar.b0) - i7);
        int i8 = vgbVar.T + b;
        if (vgbVar.W) {
            i5 = vgbVar.U;
        } else {
            int i9 = vgbVar.c0;
            int i10 = vgbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (vgbVar.K) {
                float f = vgbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = vgbVar.U;
                }
            }
            if (i11 - i6 >= gl.M(40.0f)) {
                i6 = i11;
            }
            i5 = vgbVar.U;
        }
        vgbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        vgbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        fgb fgbVar = vgbVar.E2;
        if (fgbVar != null) {
            fgbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        fw4 fw4Var = vgbVar.N0;
        if (fw4Var != null) {
            fw4Var.layout((measuredWidth - fw4Var.getMeasuredWidth()) / 2, 0, (vgbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        lgb lgbVar = vgbVar.d1;
        if (lgbVar != null && (emojiView = lgbVar.f.getEmojiView()) != null) {
            emojiView.layout(vgbVar.Z, (measuredHeight - vgbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - vgbVar.b0, measuredHeight - vgbVar.c0);
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            w34 w34Var = zfbVar.j2;
            if (w34Var != null) {
                w34Var.layout(vgbVar.Z, (measuredHeight - vgbVar.c0) - w34Var.getMeasuredHeight(), measuredWidth - vgbVar.b0, measuredHeight - vgbVar.c0);
            }
            a99 a99Var = vgbVar.w1.P1;
            if (a99Var != null) {
                int i12 = vgbVar.Z;
                a99Var.layout(i12, vgbVar.a0, a99Var.getMeasuredWidth() + i12, vgbVar.w1.P1.getMeasuredHeight() + vgbVar.a0);
                if (vgbVar.w1.P1.getReactionsWindow() != null) {
                    rtVar = vgbVar.w1.P1.getReactionsWindow().c;
                } else {
                    rtVar = null;
                }
                if (rtVar != null) {
                    int i13 = vgbVar.Z;
                    rtVar.layout(i13, vgbVar.a0, rtVar.getMeasuredWidth() + i13, rtVar.getMeasuredHeight() + vgbVar.a0);
                }
            }
        }
        ggb ggbVar = vgbVar.s1;
        if (ggbVar != null) {
            ggbVar.e.setPadding(0, vgbVar.a0, 0, vgbVar.c0);
            vgbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            vgbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        hgb hgbVar = vgbVar.t1;
        if (hgbVar != null) {
            hgbVar.f.setPadding(0, vgbVar.a0, 0, vgbVar.c0);
            vgbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            vgbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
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
        vgb vgbVar = this.u0;
        int i6 = (size - vgbVar.Z) - vgbVar.b0;
        int i7 = vgbVar.a0;
        int i8 = vgbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = gl.M(48.0f);
        vgbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            vgbVar.T = i6;
            vgbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            vgbVar.W = z;
        } else {
            vgbVar.W = false;
            vgbVar.U = nf4.f(size2, M, i8, i7);
            vgbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - vgbVar.U;
        if (vgbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        vgbVar.V = Utilities.j(i11 - i3, gl.M(68.0f), gl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (vgbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        vgbVar.r.measure(View.MeasureSpec.makeMeasureSpec(vgbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(vgbVar.U + vgbVar.V, 1073741824));
        vgbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        fgb fgbVar = vgbVar.E2;
        if (fgbVar != null) {
            fgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        fw4 fw4Var = vgbVar.N0;
        if (fw4Var != null) {
            fw4Var.measure(View.MeasureSpec.makeMeasureSpec(vgbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        lgb lgbVar = vgbVar.d1;
        if (lgbVar != null) {
            w34 emojiView = lgbVar.f.getEmojiView();
            Q();
            gl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            w34 w34Var = zfbVar.j2;
            if (w34Var != null) {
                w34Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(vgbVar.w1.j2.getLayoutParams().height, 1073741824));
            }
            a99 a99Var = vgbVar.w1.P1;
            if (a99Var != null) {
                measureChild(a99Var, i, i2);
                if (vgbVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(vgbVar.w1.P1.getReactionsWindow().c, i, i2);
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
                if (vgbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        ggb ggbVar = vgbVar.s1;
        if (ggbVar != null) {
            ggbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            vgbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        hgb hgbVar = vgbVar.t1;
        if (hgbVar != null) {
            hgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            vgbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
