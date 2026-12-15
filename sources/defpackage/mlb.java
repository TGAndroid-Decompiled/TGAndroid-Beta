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
public final class mlb extends jwa {
    public final vl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final nlb f0;

    public mlb(nlb nlbVar, Activity activity) {
        super(activity, null);
        this.f0 = nlbVar;
        this.b0 = false;
        this.U = new vl4(activity, new klb(this));
        this.V = new ScaleGestureDetector(activity, new llb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        nlb nlbVar = this.f0;
        float width = bitmap.getWidth() / nlbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = nlbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = nlbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(nlbVar.i0.getX() + nlbVar.r.getX(), nlbVar.i0.getY() + nlbVar.r.getY());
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
        canvas.translate(nlbVar.r.getX(), nlbVar.r.getY());
        for (int i = 0; i < nlbVar.r.getChildCount(); i++) {
            View childAt = nlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == nlbVar.i0) {
                    for (int i2 = 0; i2 < nlbVar.i0.getChildCount(); i2++) {
                        View childAt2 = nlbVar.i0.getChildAt(i2);
                        if (childAt2 != nlbVar.Y0 && childAt2 != nlbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlb.dispatchDraw(android.graphics.Canvas):void");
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
        nlb nlbVar = this.f0;
        qn2 qn2Var = nlbVar.J0;
        boolean z2 = true;
        if (qn2Var != null && qn2Var.e) {
            float y = nlbVar.J0.getY() + nlbVar.j0.getY() + nlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + nlbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            nlbVar.J0.a(false, true);
            nlbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (nlbVar.r.getTranslationY() > 0.0f) {
                if (nlbVar.L > 0.4f) {
                    nlbVar.p(true);
                } else {
                    nlbVar.c();
                }
            } else {
                fy4 fy4Var = nlbVar.N0;
                if (fy4Var != null && fy4Var.getTranslationY() > 0.0f && !nlbVar.M0) {
                    if (nlbVar.R1 || nlbVar.N0.getTranslationY() >= nlbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    nlbVar.d(z2);
                }
            }
            nlbVar.M0 = false;
            nlbVar.X = false;
            nlbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        nlb nlbVar = this.f0;
        return (height - nlbVar.r.getBottom()) + nlbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        nlb nlbVar = this.f0;
        return (height - nlbVar.c0) - nlbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        j7a j7aVar;
        m54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nlb nlbVar = this.f0;
        int i6 = nlbVar.a0;
        int measuredHeight2 = nlbVar.n0.getMeasuredHeight();
        if (nlbVar.W) {
            i6 = 0;
        }
        int i7 = nlbVar.T;
        int b = c4f.b((measuredWidth - i7) / 2, nlbVar.Z, (measuredWidth - nlbVar.b0) - i7);
        int i8 = nlbVar.T + b;
        if (nlbVar.W) {
            i5 = nlbVar.U;
        } else {
            int i9 = nlbVar.c0;
            int i10 = nlbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (nlbVar.K) {
                float f = nlbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = nlbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = nlbVar.U;
        }
        nlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        nlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        xkb xkbVar = nlbVar.E2;
        if (xkbVar != null) {
            xkbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        fy4 fy4Var = nlbVar.N0;
        if (fy4Var != null) {
            fy4Var.layout((measuredWidth - fy4Var.getMeasuredWidth()) / 2, 0, (nlbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null && (emojiView = dlbVar.f.getEmojiView()) != null) {
            emojiView.layout(nlbVar.Z, (measuredHeight - nlbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - nlbVar.b0, measuredHeight - nlbVar.c0);
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            m54 m54Var = rkbVar.U1;
            if (m54Var != null) {
                m54Var.layout(nlbVar.Z, (measuredHeight - nlbVar.c0) - m54Var.getMeasuredHeight(), measuredWidth - nlbVar.b0, measuredHeight - nlbVar.c0);
            }
            gd9 gd9Var = nlbVar.w1.A1;
            if (gd9Var != null) {
                int i12 = nlbVar.Z;
                gd9Var.layout(i12, nlbVar.a0, gd9Var.getMeasuredWidth() + i12, nlbVar.w1.A1.getMeasuredHeight() + nlbVar.a0);
                if (nlbVar.w1.A1.getReactionsWindow() != null) {
                    j7aVar = nlbVar.w1.A1.getReactionsWindow().c;
                } else {
                    j7aVar = null;
                }
                if (j7aVar != null) {
                    int i13 = nlbVar.Z;
                    j7aVar.layout(i13, nlbVar.a0, j7aVar.getMeasuredWidth() + i13, j7aVar.getMeasuredHeight() + nlbVar.a0);
                }
            }
        }
        ykb ykbVar = nlbVar.s1;
        if (ykbVar != null) {
            ykbVar.e.setPadding(0, nlbVar.a0, 0, nlbVar.c0);
            nlbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            nlbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        zkb zkbVar = nlbVar.t1;
        if (zkbVar != null) {
            zkbVar.f.setPadding(0, nlbVar.a0, 0, nlbVar.c0);
            nlbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            nlbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof bt3) {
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
        nlb nlbVar = this.f0;
        int i7 = (size - nlbVar.Z) - nlbVar.b0;
        int i8 = nlbVar.a0;
        int i9 = nlbVar.c0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        nlbVar.V = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            nlbVar.T = i7;
            nlbVar.U = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            nlbVar.W = z;
        } else {
            nlbVar.W = false;
            nlbVar.U = ((size2 - M) - i9) - i8;
            nlbVar.T = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - nlbVar.U;
        if (nlbVar.W) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        nlbVar.V = Utilities.j(i12 - i4, bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (nlbVar.W) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        nlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(nlbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(nlbVar.U + nlbVar.V, 1073741824));
        nlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        xkb xkbVar = nlbVar.E2;
        if (xkbVar != null) {
            xkbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        fy4 fy4Var = nlbVar.N0;
        if (fy4Var != null) {
            fy4Var.measure(View.MeasureSpec.makeMeasureSpec(nlbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null) {
            m54 emojiView = dlbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            m54 m54Var = rkbVar.U1;
            if (m54Var != null) {
                m54Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(nlbVar.w1.U1.getLayoutParams().height, 1073741824));
            }
            gd9 gd9Var = nlbVar.w1.A1;
            if (gd9Var != null) {
                measureChild(gd9Var, i, i2);
                if (nlbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(nlbVar.w1.A1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof bt3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof u21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = bm.M(340.0f);
                if (nlbVar.W) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        ykb ykbVar = nlbVar.s1;
        if (ykbVar != null) {
            ykbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            nlbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        zkb zkbVar = nlbVar.t1;
        if (zkbVar != null) {
            zkbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            nlbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
