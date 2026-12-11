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
public final class akb extends bva {
    public final fj4 T;
    public final ScaleGestureDetector U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public float b0;
    public float c0;
    public float d0;
    public final bkb e0;

    public akb(bkb bkbVar, Activity activity) {
        super(activity, null);
        this.e0 = bkbVar;
        this.a0 = false;
        this.T = new fj4(activity, new yjb(this));
        this.U = new ScaleGestureDetector(activity, new zjb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        bkb bkbVar = this.e0;
        float width = bitmap.getWidth() / bkbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = bkbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = bkbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(bkbVar.i0.getX() + bkbVar.r.getX(), bkbVar.i0.getY() + bkbVar.r.getY());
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
        canvas.translate(bkbVar.r.getX(), bkbVar.r.getY());
        for (int i = 0; i < bkbVar.r.getChildCount(); i++) {
            View childAt = bkbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == bkbVar.i0) {
                    for (int i2 = 0; i2 < bkbVar.i0.getChildCount(); i2++) {
                        View childAt2 = bkbVar.i0.getChildAt(i2);
                        if (childAt2 != bkbVar.Y0 && childAt2 != bkbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.akb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.e0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.V = false;
        bkb bkbVar = this.e0;
        en2 en2Var = bkbVar.J0;
        boolean z2 = true;
        if (en2Var != null && en2Var.e) {
            float y = bkbVar.J0.getY() + bkbVar.j0.getY() + bkbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + bkbVar.J0.getHeight()) || this.W) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.W = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            bkbVar.J0.a(false, true);
            bkbVar.m0(true);
        }
        if (this.W && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.W = false;
        }
        this.U.onTouchEvent(motionEvent);
        this.T.U(motionEvent);
        if (motionEvent.getAction() == 1 && !this.V) {
            if (bkbVar.r.getTranslationY() > 0.0f) {
                if (bkbVar.L > 0.4f) {
                    bkbVar.p(true);
                } else {
                    bkbVar.c();
                }
            } else {
                rx4 rx4Var = bkbVar.N0;
                if (rx4Var != null && rx4Var.getTranslationY() > 0.0f && !bkbVar.M0) {
                    if (bkbVar.R1 || bkbVar.N0.getTranslationY() >= bkbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    bkbVar.d(z2);
                }
            }
            bkbVar.M0 = false;
            bkbVar.X = false;
            bkbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        bkb bkbVar = this.e0;
        return (height - bkbVar.r.getBottom()) + bkbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.e0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        bkb bkbVar = this.e0;
        return (height - bkbVar.c0) - bkbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        f6a f6aVar;
        y44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bkb bkbVar = this.e0;
        int i6 = bkbVar.a0;
        int measuredHeight2 = bkbVar.n0.getMeasuredHeight();
        if (bkbVar.W) {
            i6 = 0;
        }
        int i7 = bkbVar.T;
        int b = i2f.b((measuredWidth - i7) / 2, bkbVar.Z, (measuredWidth - bkbVar.b0) - i7);
        int i8 = bkbVar.T + b;
        if (bkbVar.W) {
            i5 = bkbVar.U;
        } else {
            int i9 = bkbVar.c0;
            int i10 = bkbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (bkbVar.K) {
                float f = bkbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = bkbVar.U;
                }
            }
            if (i11 - i6 >= am.M(40.0f)) {
                i6 = i11;
            }
            i5 = bkbVar.U;
        }
        bkbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        bkbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ljb ljbVar = bkbVar.E2;
        if (ljbVar != null) {
            ljbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        rx4 rx4Var = bkbVar.N0;
        if (rx4Var != null) {
            rx4Var.layout((measuredWidth - rx4Var.getMeasuredWidth()) / 2, 0, (bkbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null && (emojiView = rjbVar.f.getEmojiView()) != null) {
            emojiView.layout(bkbVar.Z, (measuredHeight - bkbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - bkbVar.b0, measuredHeight - bkbVar.c0);
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            y44 y44Var = fjbVar.T1;
            if (y44Var != null) {
                y44Var.layout(bkbVar.Z, (measuredHeight - bkbVar.c0) - y44Var.getMeasuredHeight(), measuredWidth - bkbVar.b0, measuredHeight - bkbVar.c0);
            }
            ec9 ec9Var = bkbVar.w1.z1;
            if (ec9Var != null) {
                int i12 = bkbVar.Z;
                ec9Var.layout(i12, bkbVar.a0, ec9Var.getMeasuredWidth() + i12, bkbVar.w1.z1.getMeasuredHeight() + bkbVar.a0);
                if (bkbVar.w1.z1.getReactionsWindow() != null) {
                    f6aVar = bkbVar.w1.z1.getReactionsWindow().c;
                } else {
                    f6aVar = null;
                }
                if (f6aVar != null) {
                    int i13 = bkbVar.Z;
                    f6aVar.layout(i13, bkbVar.a0, f6aVar.getMeasuredWidth() + i13, f6aVar.getMeasuredHeight() + bkbVar.a0);
                }
            }
        }
        mjb mjbVar = bkbVar.s1;
        if (mjbVar != null) {
            mjbVar.e.setPadding(0, bkbVar.a0, 0, bkbVar.c0);
            bkbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            bkbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        njb njbVar = bkbVar.t1;
        if (njbVar != null) {
            njbVar.f.setPadding(0, bkbVar.a0, 0, bkbVar.c0);
            bkbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            bkbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ns3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof u21) {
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
        bkb bkbVar = this.e0;
        int i6 = (size - bkbVar.Z) - bkbVar.b0;
        int i7 = bkbVar.a0;
        int i8 = bkbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = am.M(48.0f);
        bkbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            bkbVar.T = i6;
            bkbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            bkbVar.W = z;
        } else {
            bkbVar.W = false;
            bkbVar.U = ah4.f(size2, M, i8, i7);
            bkbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - bkbVar.U;
        if (bkbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        bkbVar.V = Utilities.j(i11 - i3, am.M(68.0f), am.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (bkbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        bkbVar.r.measure(View.MeasureSpec.makeMeasureSpec(bkbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(bkbVar.U + bkbVar.V, 1073741824));
        bkbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ljb ljbVar = bkbVar.E2;
        if (ljbVar != null) {
            ljbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        rx4 rx4Var = bkbVar.N0;
        if (rx4Var != null) {
            rx4Var.measure(View.MeasureSpec.makeMeasureSpec(bkbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null) {
            y44 emojiView = rjbVar.f.getEmojiView();
            J();
            am.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            y44 y44Var = fjbVar.T1;
            if (y44Var != null) {
                y44Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(bkbVar.w1.T1.getLayoutParams().height, 1073741824));
            }
            ec9 ec9Var = bkbVar.w1.z1;
            if (ec9Var != null) {
                measureChild(ec9Var, i, i2);
                if (bkbVar.w1.z1.getReactionsWindow() != null) {
                    measureChild(bkbVar.w1.z1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof ns3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof u21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = am.M(340.0f);
                if (bkbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        mjb mjbVar = bkbVar.s1;
        if (mjbVar != null) {
            mjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            bkbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        njb njbVar = bkbVar.t1;
        if (njbVar != null) {
            njbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            bkbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
