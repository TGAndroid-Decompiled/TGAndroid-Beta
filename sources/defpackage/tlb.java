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
public final class tlb extends mwa {
    public final xl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final ulb f0;

    public tlb(ulb ulbVar, Activity activity) {
        super(activity, null);
        this.f0 = ulbVar;
        this.b0 = false;
        this.U = new xl4(activity, new rlb(this));
        this.V = new ScaleGestureDetector(activity, new slb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        ulb ulbVar = this.f0;
        float width = bitmap.getWidth() / ulbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = ulbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = ulbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(ulbVar.i0.getX() + ulbVar.r.getX(), ulbVar.i0.getY() + ulbVar.r.getY());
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
        canvas.translate(ulbVar.r.getX(), ulbVar.r.getY());
        for (int i = 0; i < ulbVar.r.getChildCount(); i++) {
            View childAt = ulbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == ulbVar.i0) {
                    for (int i2 = 0; i2 < ulbVar.i0.getChildCount(); i2++) {
                        View childAt2 = ulbVar.i0.getChildAt(i2);
                        if (childAt2 != ulbVar.Y0 && childAt2 != ulbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tlb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.f0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.W = false;
        ulb ulbVar = this.f0;
        qn2 qn2Var = ulbVar.J0;
        boolean z2 = true;
        if (qn2Var != null && qn2Var.e) {
            float y = ulbVar.J0.getY() + ulbVar.j0.getY() + ulbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + ulbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            ulbVar.J0.a(false, true);
            ulbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (ulbVar.r.getTranslationY() > 0.0f) {
                if (ulbVar.L > 0.4f) {
                    ulbVar.p(true);
                } else {
                    ulbVar.c();
                }
            } else {
                hy4 hy4Var = ulbVar.N0;
                if (hy4Var != null && hy4Var.getTranslationY() > 0.0f && !ulbVar.M0) {
                    if (ulbVar.R1 || ulbVar.N0.getTranslationY() >= ulbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    ulbVar.d(z2);
                }
            }
            ulbVar.M0 = false;
            ulbVar.X = false;
            ulbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        ulb ulbVar = this.f0;
        return (height - ulbVar.r.getBottom()) + ulbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        ulb ulbVar = this.f0;
        return (height - ulbVar.c0) - ulbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        m7a m7aVar;
        o54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ulb ulbVar = this.f0;
        int i6 = ulbVar.a0;
        int measuredHeight2 = ulbVar.n0.getMeasuredHeight();
        if (ulbVar.W) {
            i6 = 0;
        }
        int i7 = ulbVar.T;
        int b = m4f.b((measuredWidth - i7) / 2, ulbVar.Z, (measuredWidth - ulbVar.b0) - i7);
        int i8 = ulbVar.T + b;
        if (ulbVar.W) {
            i5 = ulbVar.U;
        } else {
            int i9 = ulbVar.c0;
            int i10 = ulbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (ulbVar.K) {
                float f = ulbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = ulbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = ulbVar.U;
        }
        ulbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        ulbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        elb elbVar = ulbVar.E2;
        if (elbVar != null) {
            elbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        hy4 hy4Var = ulbVar.N0;
        if (hy4Var != null) {
            hy4Var.layout((measuredWidth - hy4Var.getMeasuredWidth()) / 2, 0, (ulbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        klb klbVar = ulbVar.d1;
        if (klbVar != null && (emojiView = klbVar.f.getEmojiView()) != null) {
            emojiView.layout(ulbVar.Z, (measuredHeight - ulbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - ulbVar.b0, measuredHeight - ulbVar.c0);
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            o54 o54Var = ykbVar.U1;
            if (o54Var != null) {
                o54Var.layout(ulbVar.Z, (measuredHeight - ulbVar.c0) - o54Var.getMeasuredHeight(), measuredWidth - ulbVar.b0, measuredHeight - ulbVar.c0);
            }
            jd9 jd9Var = ulbVar.w1.A1;
            if (jd9Var != null) {
                int i12 = ulbVar.Z;
                jd9Var.layout(i12, ulbVar.a0, jd9Var.getMeasuredWidth() + i12, ulbVar.w1.A1.getMeasuredHeight() + ulbVar.a0);
                if (ulbVar.w1.A1.getReactionsWindow() != null) {
                    m7aVar = ulbVar.w1.A1.getReactionsWindow().c;
                } else {
                    m7aVar = null;
                }
                if (m7aVar != null) {
                    int i13 = ulbVar.Z;
                    m7aVar.layout(i13, ulbVar.a0, m7aVar.getMeasuredWidth() + i13, m7aVar.getMeasuredHeight() + ulbVar.a0);
                }
            }
        }
        flb flbVar = ulbVar.s1;
        if (flbVar != null) {
            flbVar.e.setPadding(0, ulbVar.a0, 0, ulbVar.c0);
            ulbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            ulbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        glb glbVar = ulbVar.t1;
        if (glbVar != null) {
            glbVar.f.setPadding(0, ulbVar.a0, 0, ulbVar.c0);
            ulbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            ulbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof dt3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof u21) {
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
        ulb ulbVar = this.f0;
        int i7 = (size - ulbVar.Z) - ulbVar.b0;
        int i8 = ulbVar.a0;
        int i9 = ulbVar.c0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        ulbVar.V = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            ulbVar.T = i7;
            ulbVar.U = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            ulbVar.W = z;
        } else {
            ulbVar.W = false;
            ulbVar.U = ((size2 - M) - i9) - i8;
            ulbVar.T = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - ulbVar.U;
        if (ulbVar.W) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        ulbVar.V = Utilities.j(i12 - i4, bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (ulbVar.W) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        ulbVar.r.measure(View.MeasureSpec.makeMeasureSpec(ulbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(ulbVar.U + ulbVar.V, 1073741824));
        ulbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        elb elbVar = ulbVar.E2;
        if (elbVar != null) {
            elbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        hy4 hy4Var = ulbVar.N0;
        if (hy4Var != null) {
            hy4Var.measure(View.MeasureSpec.makeMeasureSpec(ulbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        klb klbVar = ulbVar.d1;
        if (klbVar != null) {
            o54 emojiView = klbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            o54 o54Var = ykbVar.U1;
            if (o54Var != null) {
                o54Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(ulbVar.w1.U1.getLayoutParams().height, 1073741824));
            }
            jd9 jd9Var = ulbVar.w1.A1;
            if (jd9Var != null) {
                measureChild(jd9Var, i, i2);
                if (ulbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(ulbVar.w1.A1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof dt3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof u21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = bm.M(340.0f);
                if (ulbVar.W) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        flb flbVar = ulbVar.s1;
        if (flbVar != null) {
            flbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            ulbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        glb glbVar = ulbVar.t1;
        if (glbVar != null) {
            glbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            ulbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
