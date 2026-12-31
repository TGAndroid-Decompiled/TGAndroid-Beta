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
public final class meb extends cqa {
    public final b93 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final neb i0;

    public meb(neb nebVar, Activity activity) {
        super(activity, null);
        this.i0 = nebVar;
        this.e0 = false;
        this.a0 = new b93(activity, new leb(this));
        this.b0 = new ScaleGestureDetector(activity, new cx7(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        neb nebVar = this.i0;
        float width = bitmap.getWidth() / nebVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = nebVar.b1.getTextureView();
        if (textureView == null) {
            textureView = nebVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(nebVar.l0.getX() + nebVar.r.getX(), nebVar.l0.getY() + nebVar.r.getY());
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
        canvas.translate(nebVar.r.getX(), nebVar.r.getY());
        for (int i = 0; i < nebVar.r.getChildCount(); i++) {
            View childAt = nebVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == nebVar.l0) {
                    for (int i2 = 0; i2 < nebVar.l0.getChildCount(); i2++) {
                        View childAt2 = nebVar.l0.getChildAt(i2);
                        if (childAt2 != nebVar.b1 && childAt2 != nebVar.F0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.meb.dispatchDraw(android.graphics.Canvas):void");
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
        neb nebVar = this.i0;
        ml2 ml2Var = nebVar.M0;
        boolean z2 = true;
        if (ml2Var != null && ml2Var.e) {
            float y = nebVar.M0.getY() + nebVar.m0.getY() + nebVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + nebVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            nebVar.M0.a(false, true);
            nebVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.B(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (nebVar.r.getTranslationY() > 0.0f) {
                if (nebVar.O > 0.4f) {
                    nebVar.p(true);
                } else {
                    nebVar.c();
                }
            } else {
                uw4 uw4Var = nebVar.Q0;
                if (uw4Var != null && uw4Var.getTranslationY() > 0.0f && !nebVar.P0) {
                    if (nebVar.U1 || nebVar.Q0.getTranslationY() >= nebVar.Q0.getPadding()) {
                        z2 = false;
                    }
                    nebVar.d(z2);
                }
            }
            nebVar.P0 = false;
            nebVar.a0 = false;
            nebVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        neb nebVar = this.i0;
        return (height - nebVar.r.getBottom()) + nebVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        neb nebVar = this.i0;
        return (height - nebVar.f0) - nebVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        o2a o2aVar;
        w34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        neb nebVar = this.i0;
        int i6 = nebVar.d0;
        int measuredHeight2 = nebVar.q0.getMeasuredHeight();
        if (nebVar.Z) {
            i6 = 0;
        }
        int i7 = nebVar.W;
        int b = o3i.b((measuredWidth - i7) / 2, nebVar.c0, (measuredWidth - nebVar.e0) - i7);
        int i8 = nebVar.W + b;
        if (nebVar.Z) {
            i5 = nebVar.X;
        } else {
            int i9 = nebVar.f0;
            int i10 = nebVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (nebVar.N) {
                float f = nebVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = nebVar.X;
                }
            }
            if (i11 - i6 >= pm.M(40.0f)) {
                i6 = i11;
            }
            i5 = nebVar.X;
        }
        nebVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        nebVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ydb ydbVar = nebVar.H2;
        if (ydbVar != null) {
            ydbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        uw4 uw4Var = nebVar.Q0;
        if (uw4Var != null) {
            uw4Var.layout((measuredWidth - uw4Var.getMeasuredWidth()) / 2, 0, (nebVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        eeb eebVar = nebVar.g1;
        if (eebVar != null && (emojiView = eebVar.f.getEmojiView()) != null) {
            emojiView.layout(nebVar.c0, (measuredHeight - nebVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - nebVar.e0, measuredHeight - nebVar.f0);
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            w34 w34Var = sdbVar.Z1;
            if (w34Var != null) {
                w34Var.layout(nebVar.c0, (measuredHeight - nebVar.f0) - w34Var.getMeasuredHeight(), measuredWidth - nebVar.e0, measuredHeight - nebVar.f0);
            }
            c99 c99Var = nebVar.z1.F1;
            if (c99Var != null) {
                int i12 = nebVar.c0;
                c99Var.layout(i12, nebVar.d0, c99Var.getMeasuredWidth() + i12, nebVar.z1.F1.getMeasuredHeight() + nebVar.d0);
                if (nebVar.z1.F1.getReactionsWindow() != null) {
                    o2aVar = nebVar.z1.F1.getReactionsWindow().c;
                } else {
                    o2aVar = null;
                }
                if (o2aVar != null) {
                    int i13 = nebVar.c0;
                    o2aVar.layout(i13, nebVar.d0, o2aVar.getMeasuredWidth() + i13, o2aVar.getMeasuredHeight() + nebVar.d0);
                }
            }
        }
        zdb zdbVar = nebVar.v1;
        if (zdbVar != null) {
            zdbVar.e.setPadding(0, nebVar.d0, 0, nebVar.f0);
            nebVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            nebVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        aeb aebVar = nebVar.w1;
        if (aebVar != null) {
            aebVar.f.setPadding(0, nebVar.d0, 0, nebVar.f0);
            nebVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            nebVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof es3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof t21) {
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
        neb nebVar = this.i0;
        int i7 = (size - nebVar.c0) - nebVar.e0;
        int i8 = nebVar.d0;
        int i9 = nebVar.f0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = pm.M(48.0f);
        nebVar.Y = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            nebVar.W = i7;
            nebVar.X = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            nebVar.Z = z;
        } else {
            nebVar.Z = false;
            nebVar.X = ((size2 - M) - i9) - i8;
            nebVar.W = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - nebVar.X;
        if (nebVar.Z) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        nebVar.Y = Utilities.j(i12 - i4, pm.M(68.0f), pm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (nebVar.Z) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        nebVar.r.measure(View.MeasureSpec.makeMeasureSpec(nebVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(nebVar.X + nebVar.Y, 1073741824));
        nebVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ydb ydbVar = nebVar.H2;
        if (ydbVar != null) {
            ydbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        uw4 uw4Var = nebVar.Q0;
        if (uw4Var != null) {
            uw4Var.measure(View.MeasureSpec.makeMeasureSpec(nebVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        eeb eebVar = nebVar.g1;
        if (eebVar != null) {
            w34 emojiView = eebVar.f.getEmojiView();
            J();
            pm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            w34 w34Var = sdbVar.Z1;
            if (w34Var != null) {
                w34Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(nebVar.z1.Z1.getLayoutParams().height, 1073741824));
            }
            c99 c99Var = nebVar.z1.F1;
            if (c99Var != null) {
                measureChild(c99Var, i, i2);
                if (nebVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(nebVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof es3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof t21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = pm.M(340.0f);
                if (nebVar.Z) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        zdb zdbVar = nebVar.v1;
        if (zdbVar != null) {
            zdbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            nebVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        aeb aebVar = nebVar.w1;
        if (aebVar != null) {
            aebVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            nebVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
