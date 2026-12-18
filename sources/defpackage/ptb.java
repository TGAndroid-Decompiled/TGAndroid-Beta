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
public final class ptb extends l4b {
    public final kn4 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final qtb i0;

    public ptb(qtb qtbVar, Activity activity) {
        super(activity, null);
        this.i0 = qtbVar;
        this.e0 = false;
        this.a0 = new kn4(activity, new otb(this));
        this.b0 = new ScaleGestureDetector(activity, new z58(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        qtb qtbVar = this.i0;
        float width = bitmap.getWidth() / qtbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = qtbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = qtbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(qtbVar.l0.getX() + qtbVar.r.getX(), qtbVar.l0.getY() + qtbVar.r.getY());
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
        canvas.translate(qtbVar.r.getX(), qtbVar.r.getY());
        for (int i = 0; i < qtbVar.r.getChildCount(); i++) {
            View childAt = qtbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == qtbVar.l0) {
                    for (int i2 = 0; i2 < qtbVar.l0.getChildCount(); i2++) {
                        View childAt2 = qtbVar.l0.getChildAt(i2);
                        if (childAt2 != qtbVar.b1 && childAt2 != qtbVar.F0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptb.dispatchDraw(android.graphics.Canvas):void");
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
        qtb qtbVar = this.i0;
        to2 to2Var = qtbVar.M0;
        boolean z2 = true;
        if (to2Var != null && to2Var.e) {
            float y = qtbVar.M0.getY() + qtbVar.m0.getY() + qtbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + qtbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            qtbVar.M0.a(false, true);
            qtbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.u(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (qtbVar.r.getTranslationY() > 0.0f) {
                if (qtbVar.O > 0.4f) {
                    qtbVar.p(true);
                } else {
                    qtbVar.c();
                }
            } else {
                l25 l25Var = qtbVar.Q0;
                if (l25Var != null && l25Var.getTranslationY() > 0.0f && !qtbVar.P0) {
                    if (qtbVar.U1 || qtbVar.Q0.getTranslationY() >= qtbVar.Q0.getPadding()) {
                        z2 = false;
                    }
                    qtbVar.d(z2);
                }
            }
            qtbVar.P0 = false;
            qtbVar.a0 = false;
            qtbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        qtb qtbVar = this.i0;
        return (height - qtbVar.r.getBottom()) + qtbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        qtb qtbVar = this.i0;
        return (height - qtbVar.f0) - qtbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        gfa gfaVar;
        i84 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qtb qtbVar = this.i0;
        int i6 = qtbVar.d0;
        int measuredHeight2 = qtbVar.q0.getMeasuredHeight();
        if (qtbVar.Z) {
            i6 = 0;
        }
        int i7 = qtbVar.W;
        int b = dff.b((measuredWidth - i7) / 2, qtbVar.c0, (measuredWidth - qtbVar.e0) - i7);
        int i8 = qtbVar.W + b;
        if (qtbVar.Z) {
            i5 = qtbVar.X;
        } else {
            int i9 = qtbVar.f0;
            int i10 = qtbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (qtbVar.N) {
                float f = qtbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = qtbVar.X;
                }
            }
            if (i11 - i6 >= cm.M(40.0f)) {
                i6 = i11;
            }
            i5 = qtbVar.X;
        }
        qtbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        qtbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        btb btbVar = qtbVar.H2;
        if (btbVar != null) {
            btbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        l25 l25Var = qtbVar.Q0;
        if (l25Var != null) {
            l25Var.layout((measuredWidth - l25Var.getMeasuredWidth()) / 2, 0, (qtbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        htb htbVar = qtbVar.g1;
        if (htbVar != null && (emojiView = htbVar.f.getEmojiView()) != null) {
            emojiView.layout(qtbVar.c0, (measuredHeight - qtbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - qtbVar.e0, measuredHeight - qtbVar.f0);
        }
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            i84 i84Var = vsbVar.X1;
            if (i84Var != null) {
                i84Var.layout(qtbVar.c0, (measuredHeight - qtbVar.f0) - i84Var.getMeasuredHeight(), measuredWidth - qtbVar.e0, measuredHeight - qtbVar.f0);
            }
            hk9 hk9Var = qtbVar.z1.D1;
            if (hk9Var != null) {
                int i12 = qtbVar.c0;
                hk9Var.layout(i12, qtbVar.d0, hk9Var.getMeasuredWidth() + i12, qtbVar.z1.D1.getMeasuredHeight() + qtbVar.d0);
                if (qtbVar.z1.D1.getReactionsWindow() != null) {
                    gfaVar = qtbVar.z1.D1.getReactionsWindow().c;
                } else {
                    gfaVar = null;
                }
                if (gfaVar != null) {
                    int i13 = qtbVar.c0;
                    gfaVar.layout(i13, qtbVar.d0, gfaVar.getMeasuredWidth() + i13, gfaVar.getMeasuredHeight() + qtbVar.d0);
                }
            }
        }
        ctb ctbVar = qtbVar.v1;
        if (ctbVar != null) {
            ctbVar.e.setPadding(0, qtbVar.d0, 0, qtbVar.f0);
            qtbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            qtbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        dtb dtbVar = qtbVar.w1;
        if (dtbVar != null) {
            dtbVar.f.setPadding(0, qtbVar.d0, 0, qtbVar.f0);
            qtbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            qtbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof uv3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof m31) {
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
        qtb qtbVar = this.i0;
        int i7 = (size - qtbVar.c0) - qtbVar.e0;
        int i8 = qtbVar.d0;
        int i9 = qtbVar.f0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = cm.M(48.0f);
        qtbVar.Y = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            qtbVar.W = i7;
            qtbVar.X = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            qtbVar.Z = z;
        } else {
            qtbVar.Z = false;
            qtbVar.X = ((size2 - M) - i9) - i8;
            qtbVar.W = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - qtbVar.X;
        if (qtbVar.Z) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        qtbVar.Y = Utilities.j(i12 - i4, cm.M(68.0f), cm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (qtbVar.Z) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        qtbVar.r.measure(View.MeasureSpec.makeMeasureSpec(qtbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(qtbVar.X + qtbVar.Y, 1073741824));
        qtbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        btb btbVar = qtbVar.H2;
        if (btbVar != null) {
            btbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        l25 l25Var = qtbVar.Q0;
        if (l25Var != null) {
            l25Var.measure(View.MeasureSpec.makeMeasureSpec(qtbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        htb htbVar = qtbVar.g1;
        if (htbVar != null) {
            i84 emojiView = htbVar.f.getEmojiView();
            J();
            cm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            i84 i84Var = vsbVar.X1;
            if (i84Var != null) {
                i84Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(qtbVar.z1.X1.getLayoutParams().height, 1073741824));
            }
            hk9 hk9Var = qtbVar.z1.D1;
            if (hk9Var != null) {
                measureChild(hk9Var, i, i2);
                if (qtbVar.z1.D1.getReactionsWindow() != null) {
                    measureChild(qtbVar.z1.D1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof uv3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof m31) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = cm.M(340.0f);
                if (qtbVar.Z) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        ctb ctbVar = qtbVar.v1;
        if (ctbVar != null) {
            ctbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            qtbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        dtb dtbVar = qtbVar.w1;
        if (dtbVar != null) {
            dtbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            qtbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
