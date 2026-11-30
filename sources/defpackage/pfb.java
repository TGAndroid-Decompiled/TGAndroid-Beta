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
public final class pfb extends rqa {
    public final yj3 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final qfb u0;

    public pfb(qfb qfbVar, Activity activity) {
        super(activity, null);
        this.u0 = qfbVar;
        this.q0 = false;
        this.m0 = new yj3(activity, new nfb(this));
        this.n0 = new ScaleGestureDetector(activity, new ofb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        qfb qfbVar = this.u0;
        float width = bitmap.getWidth() / qfbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = qfbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = qfbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(qfbVar.i0.getX() + qfbVar.r.getX(), qfbVar.i0.getY() + qfbVar.r.getY());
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
        canvas.translate(qfbVar.r.getX(), qfbVar.r.getY());
        for (int i = 0; i < qfbVar.r.getChildCount(); i++) {
            View childAt = qfbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == qfbVar.i0) {
                    for (int i2 = 0; i2 < qfbVar.i0.getChildCount(); i2++) {
                        View childAt2 = qfbVar.i0.getChildAt(i2);
                        if (childAt2 != qfbVar.Y0 && childAt2 != qfbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pfb.dispatchDraw(android.graphics.Canvas):void");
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
        qfb qfbVar = this.u0;
        ol2 ol2Var = qfbVar.J0;
        boolean z2 = true;
        if (ol2Var != null && ol2Var.e) {
            float y = qfbVar.J0.getY() + qfbVar.j0.getY() + qfbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + qfbVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            qfbVar.J0.a(false, true);
            qfbVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.F(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (qfbVar.r.getTranslationY() > 0.0f) {
                if (qfbVar.L > 0.4f) {
                    qfbVar.p(true);
                } else {
                    qfbVar.c();
                }
            } else {
                jv4 jv4Var = qfbVar.N0;
                if (jv4Var != null && jv4Var.getTranslationY() > 0.0f && !qfbVar.M0) {
                    if (qfbVar.R1 || qfbVar.N0.getTranslationY() >= qfbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    qfbVar.d(z2);
                }
            }
            qfbVar.M0 = false;
            qfbVar.X = false;
            qfbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        qfb qfbVar = this.u0;
        return (height - qfbVar.r.getBottom()) + qfbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        qfb qfbVar = this.u0;
        return (height - qfbVar.c0) - qfbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        st stVar;
        a34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qfb qfbVar = this.u0;
        int i6 = qfbVar.a0;
        int measuredHeight2 = qfbVar.n0.getMeasuredHeight();
        if (qfbVar.W) {
            i6 = 0;
        }
        int i7 = qfbVar.T;
        int b = xxe.b((measuredWidth - i7) / 2, qfbVar.Z, (measuredWidth - qfbVar.b0) - i7);
        int i8 = qfbVar.T + b;
        if (qfbVar.W) {
            i5 = qfbVar.U;
        } else {
            int i9 = qfbVar.c0;
            int i10 = qfbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (qfbVar.K) {
                float f = qfbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = qfbVar.U;
                }
            }
            if (i11 - i6 >= hl.M(40.0f)) {
                i6 = i11;
            }
            i5 = qfbVar.U;
        }
        qfbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        qfbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        afb afbVar = qfbVar.E2;
        if (afbVar != null) {
            afbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jv4 jv4Var = qfbVar.N0;
        if (jv4Var != null) {
            jv4Var.layout((measuredWidth - jv4Var.getMeasuredWidth()) / 2, 0, (qfbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        gfb gfbVar = qfbVar.d1;
        if (gfbVar != null && (emojiView = gfbVar.f.getEmojiView()) != null) {
            emojiView.layout(qfbVar.Z, (measuredHeight - qfbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - qfbVar.b0, measuredHeight - qfbVar.c0);
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            a34 a34Var = uebVar.j2;
            if (a34Var != null) {
                a34Var.layout(qfbVar.Z, (measuredHeight - qfbVar.c0) - a34Var.getMeasuredHeight(), measuredWidth - qfbVar.b0, measuredHeight - qfbVar.c0);
            }
            w79 w79Var = qfbVar.w1.P1;
            if (w79Var != null) {
                int i12 = qfbVar.Z;
                w79Var.layout(i12, qfbVar.a0, w79Var.getMeasuredWidth() + i12, qfbVar.w1.P1.getMeasuredHeight() + qfbVar.a0);
                if (qfbVar.w1.P1.getReactionsWindow() != null) {
                    stVar = qfbVar.w1.P1.getReactionsWindow().c;
                } else {
                    stVar = null;
                }
                if (stVar != null) {
                    int i13 = qfbVar.Z;
                    stVar.layout(i13, qfbVar.a0, stVar.getMeasuredWidth() + i13, stVar.getMeasuredHeight() + qfbVar.a0);
                }
            }
        }
        bfb bfbVar = qfbVar.s1;
        if (bfbVar != null) {
            bfbVar.e.setPadding(0, qfbVar.a0, 0, qfbVar.c0);
            qfbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            qfbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        cfb cfbVar = qfbVar.t1;
        if (cfbVar != null) {
            cfbVar.f.setPadding(0, qfbVar.a0, 0, qfbVar.c0);
            qfbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            qfbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof rq3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof m11) {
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
        qfb qfbVar = this.u0;
        int i6 = (size - qfbVar.Z) - qfbVar.b0;
        int i7 = qfbVar.a0;
        int i8 = qfbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = hl.M(48.0f);
        qfbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            qfbVar.T = i6;
            qfbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            qfbVar.W = z;
        } else {
            qfbVar.W = false;
            qfbVar.U = se4.f(size2, M, i8, i7);
            qfbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - qfbVar.U;
        if (qfbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        qfbVar.V = Utilities.j(i11 - i3, hl.M(68.0f), hl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (qfbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        qfbVar.r.measure(View.MeasureSpec.makeMeasureSpec(qfbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(qfbVar.U + qfbVar.V, 1073741824));
        qfbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        afb afbVar = qfbVar.E2;
        if (afbVar != null) {
            afbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jv4 jv4Var = qfbVar.N0;
        if (jv4Var != null) {
            jv4Var.measure(View.MeasureSpec.makeMeasureSpec(qfbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        gfb gfbVar = qfbVar.d1;
        if (gfbVar != null) {
            a34 emojiView = gfbVar.f.getEmojiView();
            Q();
            hl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            a34 a34Var = uebVar.j2;
            if (a34Var != null) {
                a34Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(qfbVar.w1.j2.getLayoutParams().height, 1073741824));
            }
            w79 w79Var = qfbVar.w1.P1;
            if (w79Var != null) {
                measureChild(w79Var, i, i2);
                if (qfbVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(qfbVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof rq3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof m11) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = hl.M(340.0f);
                if (qfbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        bfb bfbVar = qfbVar.s1;
        if (bfbVar != null) {
            bfbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            qfbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        cfb cfbVar = qfbVar.t1;
        if (cfbVar != null) {
            cfbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            qfbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
