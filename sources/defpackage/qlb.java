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
public final class qlb extends uwa {
    public final zd3 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final rlb i0;

    public qlb(rlb rlbVar, Activity activity) {
        super(activity, null);
        this.i0 = rlbVar;
        this.e0 = false;
        this.a0 = new zd3(activity, new plb(this));
        this.b0 = new ScaleGestureDetector(activity, new k18(this, (byte) 1));
    }

    public final void Q(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        rlb rlbVar = this.i0;
        float width = bitmap.getWidth() / rlbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = rlbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = rlbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(rlbVar.l0.getX() + rlbVar.r.getX(), rlbVar.l0.getY() + rlbVar.r.getY());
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
        canvas.translate(rlbVar.r.getX(), rlbVar.r.getY());
        for (int i = 0; i < rlbVar.r.getChildCount(); i++) {
            View childAt = rlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == rlbVar.l0) {
                    for (int i2 = 0; i2 < rlbVar.l0.getChildCount(); i2++) {
                        View childAt2 = rlbVar.l0.getChildAt(i2);
                        if (childAt2 != rlbVar.b1 && childAt2 != rlbVar.F0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qlb.dispatchDraw(android.graphics.Canvas):void");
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
        rlb rlbVar = this.i0;
        zm2 zm2Var = rlbVar.M0;
        boolean z2 = true;
        if (zm2Var != null && zm2Var.e) {
            float y = rlbVar.M0.getY() + rlbVar.m0.getY() + rlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + rlbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            rlbVar.M0.a(false, true);
            rlbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.w0(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (rlbVar.r.getTranslationY() > 0.0f) {
                if (rlbVar.O > 0.4f) {
                    rlbVar.p(true);
                } else {
                    rlbVar.c();
                }
            } else {
                kz4 kz4Var = rlbVar.Q0;
                if (kz4Var != null && kz4Var.getTranslationY() > 0.0f && !rlbVar.P0) {
                    if (rlbVar.U1 || rlbVar.Q0.getTranslationY() >= rlbVar.Q0.getPadding()) {
                        z2 = false;
                    }
                    rlbVar.d(z2);
                }
            }
            rlbVar.P0 = false;
            rlbVar.a0 = false;
            rlbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        rlb rlbVar = this.i0;
        return (height - rlbVar.r.getBottom()) + rlbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        rlb rlbVar = this.i0;
        return (height - rlbVar.f0) - rlbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        p8a p8aVar;
        u54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        rlb rlbVar = this.i0;
        int i6 = rlbVar.d0;
        int measuredHeight2 = rlbVar.q0.getMeasuredHeight();
        if (rlbVar.Z) {
            i6 = 0;
        }
        int i7 = rlbVar.W;
        int b = mvh.b((measuredWidth - i7) / 2, rlbVar.c0, (measuredWidth - rlbVar.e0) - i7);
        int i8 = rlbVar.W + b;
        if (rlbVar.Z) {
            i5 = rlbVar.X;
        } else {
            int i9 = rlbVar.f0;
            int i10 = rlbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (rlbVar.N) {
                float f = rlbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = rlbVar.X;
                }
            }
            if (i11 - i6 >= nm.M(40.0f)) {
                i6 = i11;
            }
            i5 = rlbVar.X;
        }
        rlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        rlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        clb clbVar = rlbVar.H2;
        if (clbVar != null) {
            clbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        kz4 kz4Var = rlbVar.Q0;
        if (kz4Var != null) {
            kz4Var.layout((measuredWidth - kz4Var.getMeasuredWidth()) / 2, 0, (rlbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ilb ilbVar = rlbVar.g1;
        if (ilbVar != null && (emojiView = ilbVar.f.getEmojiView()) != null) {
            emojiView.layout(rlbVar.c0, (measuredHeight - rlbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - rlbVar.e0, measuredHeight - rlbVar.f0);
        }
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            u54 u54Var = wkbVar.Z1;
            if (u54Var != null) {
                u54Var.layout(rlbVar.c0, (measuredHeight - rlbVar.f0) - u54Var.getMeasuredHeight(), measuredWidth - rlbVar.e0, measuredHeight - rlbVar.f0);
            }
            ne9 ne9Var = rlbVar.z1.F1;
            if (ne9Var != null) {
                int i12 = rlbVar.c0;
                ne9Var.layout(i12, rlbVar.d0, ne9Var.getMeasuredWidth() + i12, rlbVar.z1.F1.getMeasuredHeight() + rlbVar.d0);
                if (rlbVar.z1.F1.getReactionsWindow() != null) {
                    p8aVar = rlbVar.z1.F1.getReactionsWindow().c;
                } else {
                    p8aVar = null;
                }
                if (p8aVar != null) {
                    int i13 = rlbVar.c0;
                    p8aVar.layout(i13, rlbVar.d0, p8aVar.getMeasuredWidth() + i13, p8aVar.getMeasuredHeight() + rlbVar.d0);
                }
            }
        }
        dlb dlbVar = rlbVar.v1;
        if (dlbVar != null) {
            dlbVar.e.setPadding(0, rlbVar.d0, 0, rlbVar.f0);
            rlbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            rlbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        elb elbVar = rlbVar.w1;
        if (elbVar != null) {
            elbVar.f.setPadding(0, rlbVar.d0, 0, rlbVar.f0);
            rlbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            rlbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ut3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof f31) {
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
        rlb rlbVar = this.i0;
        int i7 = (size - rlbVar.c0) - rlbVar.e0;
        int i8 = rlbVar.d0;
        int i9 = rlbVar.f0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = nm.M(48.0f);
        rlbVar.Y = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            rlbVar.W = i7;
            rlbVar.X = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            rlbVar.Z = z;
        } else {
            rlbVar.Z = false;
            rlbVar.X = ((size2 - M) - i9) - i8;
            rlbVar.W = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - rlbVar.X;
        if (rlbVar.Z) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        rlbVar.Y = Utilities.j(i12 - i4, nm.M(68.0f), nm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (rlbVar.Z) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        rlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(rlbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(rlbVar.X + rlbVar.Y, 1073741824));
        rlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        clb clbVar = rlbVar.H2;
        if (clbVar != null) {
            clbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        kz4 kz4Var = rlbVar.Q0;
        if (kz4Var != null) {
            kz4Var.measure(View.MeasureSpec.makeMeasureSpec(rlbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        ilb ilbVar = rlbVar.g1;
        if (ilbVar != null) {
            u54 emojiView = ilbVar.f.getEmojiView();
            J();
            nm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            u54 u54Var = wkbVar.Z1;
            if (u54Var != null) {
                u54Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(rlbVar.z1.Z1.getLayoutParams().height, 1073741824));
            }
            ne9 ne9Var = rlbVar.z1.F1;
            if (ne9Var != null) {
                measureChild(ne9Var, i, i2);
                if (rlbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(rlbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof ut3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof f31) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = nm.M(340.0f);
                if (rlbVar.Z) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        dlb dlbVar = rlbVar.v1;
        if (dlbVar != null) {
            dlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            rlbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        elb elbVar = rlbVar.w1;
        if (elbVar != null) {
            elbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            rlbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
