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
public final class kvb extends b6b {
    public final bl3 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final lvb i0;

    public kvb(lvb lvbVar, Activity activity) {
        super(activity, null);
        this.i0 = lvbVar;
        this.e0 = false;
        this.a0 = new bl3(activity, new jvb(this));
        this.b0 = new ScaleGestureDetector(activity, new j78(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        lvb lvbVar = this.i0;
        float width = bitmap.getWidth() / lvbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = lvbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = lvbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(lvbVar.l0.getX() + lvbVar.r.getX(), lvbVar.l0.getY() + lvbVar.r.getY());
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
        canvas.translate(lvbVar.r.getX(), lvbVar.r.getY());
        for (int i = 0; i < lvbVar.r.getChildCount(); i++) {
            View childAt = lvbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == lvbVar.l0) {
                    for (int i2 = 0; i2 < lvbVar.l0.getChildCount(); i2++) {
                        View childAt2 = lvbVar.l0.getChildAt(i2);
                        if (childAt2 != lvbVar.b1 && childAt2 != lvbVar.F0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kvb.dispatchDraw(android.graphics.Canvas):void");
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
        lvb lvbVar = this.i0;
        np2 np2Var = lvbVar.M0;
        boolean z2 = true;
        if (np2Var != null && np2Var.e) {
            float y = lvbVar.M0.getY() + lvbVar.m0.getY() + lvbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + lvbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            lvbVar.M0.a(false, true);
            lvbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.P(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (lvbVar.r.getTranslationY() > 0.0f) {
                if (lvbVar.O > 0.4f) {
                    lvbVar.p(true);
                } else {
                    lvbVar.c();
                }
            } else {
                k35 k35Var = lvbVar.Q0;
                if (k35Var != null && k35Var.getTranslationY() > 0.0f && !lvbVar.P0) {
                    if (lvbVar.U1 || lvbVar.Q0.getTranslationY() >= lvbVar.Q0.getPadding()) {
                        z2 = false;
                    }
                    lvbVar.d(z2);
                }
            }
            lvbVar.P0 = false;
            lvbVar.a0 = false;
            lvbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        lvb lvbVar = this.i0;
        return (height - lvbVar.r.getBottom()) + lvbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        lvb lvbVar = this.i0;
        return (height - lvbVar.f0) - lvbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        pga pgaVar;
        j94 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        lvb lvbVar = this.i0;
        int i6 = lvbVar.d0;
        int measuredHeight2 = lvbVar.q0.getMeasuredHeight();
        if (lvbVar.Z) {
            i6 = 0;
        }
        int i7 = lvbVar.W;
        int b = x0h.b((measuredWidth - i7) / 2, lvbVar.c0, (measuredWidth - lvbVar.e0) - i7);
        int i8 = lvbVar.W + b;
        if (lvbVar.Z) {
            i5 = lvbVar.X;
        } else {
            int i9 = lvbVar.f0;
            int i10 = lvbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (lvbVar.N) {
                float f = lvbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = lvbVar.X;
                }
            }
            if (i11 - i6 >= an.M(40.0f)) {
                i6 = i11;
            }
            i5 = lvbVar.X;
        }
        lvbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        lvbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        wub wubVar = lvbVar.H2;
        if (wubVar != null) {
            wubVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        k35 k35Var = lvbVar.Q0;
        if (k35Var != null) {
            k35Var.layout((measuredWidth - k35Var.getMeasuredWidth()) / 2, 0, (lvbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null && (emojiView = cvbVar.f.getEmojiView()) != null) {
            emojiView.layout(lvbVar.c0, (measuredHeight - lvbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - lvbVar.e0, measuredHeight - lvbVar.f0);
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            j94 j94Var = qubVar.Z1;
            if (j94Var != null) {
                j94Var.layout(lvbVar.c0, (measuredHeight - lvbVar.f0) - j94Var.getMeasuredHeight(), measuredWidth - lvbVar.e0, measuredHeight - lvbVar.f0);
            }
            vl9 vl9Var = lvbVar.z1.F1;
            if (vl9Var != null) {
                int i12 = lvbVar.c0;
                vl9Var.layout(i12, lvbVar.d0, vl9Var.getMeasuredWidth() + i12, lvbVar.z1.F1.getMeasuredHeight() + lvbVar.d0);
                if (lvbVar.z1.F1.getReactionsWindow() != null) {
                    pgaVar = lvbVar.z1.F1.getReactionsWindow().c;
                } else {
                    pgaVar = null;
                }
                if (pgaVar != null) {
                    int i13 = lvbVar.c0;
                    pgaVar.layout(i13, lvbVar.d0, pgaVar.getMeasuredWidth() + i13, pgaVar.getMeasuredHeight() + lvbVar.d0);
                }
            }
        }
        xub xubVar = lvbVar.v1;
        if (xubVar != null) {
            xubVar.e.setPadding(0, lvbVar.d0, 0, lvbVar.f0);
            lvbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            lvbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        yub yubVar = lvbVar.w1;
        if (yubVar != null) {
            yubVar.f.setPadding(0, lvbVar.d0, 0, lvbVar.f0);
            lvbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            lvbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof vw3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof g41) {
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
        lvb lvbVar = this.i0;
        int i7 = (size - lvbVar.c0) - lvbVar.e0;
        int i8 = lvbVar.d0;
        int i9 = lvbVar.f0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = an.M(48.0f);
        lvbVar.Y = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            lvbVar.W = i7;
            lvbVar.X = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            lvbVar.Z = z;
        } else {
            lvbVar.Z = false;
            lvbVar.X = ((size2 - M) - i9) - i8;
            lvbVar.W = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - lvbVar.X;
        if (lvbVar.Z) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        lvbVar.Y = Utilities.j(i12 - i4, an.M(68.0f), an.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (lvbVar.Z) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        lvbVar.r.measure(View.MeasureSpec.makeMeasureSpec(lvbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(lvbVar.X + lvbVar.Y, 1073741824));
        lvbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        wub wubVar = lvbVar.H2;
        if (wubVar != null) {
            wubVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        k35 k35Var = lvbVar.Q0;
        if (k35Var != null) {
            k35Var.measure(View.MeasureSpec.makeMeasureSpec(lvbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null) {
            j94 emojiView = cvbVar.f.getEmojiView();
            J();
            an.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            j94 j94Var = qubVar.Z1;
            if (j94Var != null) {
                j94Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(lvbVar.z1.Z1.getLayoutParams().height, 1073741824));
            }
            vl9 vl9Var = lvbVar.z1.F1;
            if (vl9Var != null) {
                measureChild(vl9Var, i, i2);
                if (lvbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(lvbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof vw3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof g41) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = an.M(340.0f);
                if (lvbVar.Z) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        xub xubVar = lvbVar.v1;
        if (xubVar != null) {
            xubVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            lvbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        yub yubVar = lvbVar.w1;
        if (yubVar != null) {
            yubVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            lvbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
