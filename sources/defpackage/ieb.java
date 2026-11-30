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
public final class ieb extends jpa {
    public final ui4 g0;
    public final ScaleGestureDetector h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public float n0;
    public final jeb o0;

    public ieb(jeb jebVar, Activity activity) {
        super(activity, null);
        this.o0 = jebVar;
        this.k0 = false;
        this.g0 = new ui4(activity, new geb(this));
        this.h0 = new ScaleGestureDetector(activity, new heb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        jeb jebVar = this.o0;
        float width = bitmap.getWidth() / jebVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = jebVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = jebVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(jebVar.i0.getX() + jebVar.r.getX(), jebVar.i0.getY() + jebVar.r.getY());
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
        canvas.translate(jebVar.r.getX(), jebVar.r.getY());
        for (int i = 0; i < jebVar.r.getChildCount(); i++) {
            View childAt = jebVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == jebVar.i0) {
                    for (int i2 = 0; i2 < jebVar.i0.getChildCount(); i2++) {
                        View childAt2 = jebVar.i0.getChildAt(i2);
                        if (childAt2 != jebVar.Y0 && childAt2 != jebVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ieb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.o0.L();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.i0 = false;
        jeb jebVar = this.o0;
        nl2 nl2Var = jebVar.J0;
        boolean z2 = true;
        if (nl2Var != null && nl2Var.e) {
            float y = jebVar.J0.getY() + jebVar.j0.getY() + jebVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + jebVar.J0.getHeight()) || this.j0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.j0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            jebVar.J0.a(false, true);
            jebVar.m0(true);
        }
        if (this.j0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.j0 = false;
        }
        this.h0.onTouchEvent(motionEvent);
        this.g0.E(motionEvent);
        if (motionEvent.getAction() == 1 && !this.i0) {
            if (jebVar.r.getTranslationY() > 0.0f) {
                if (jebVar.L > 0.4f) {
                    jebVar.p(true);
                } else {
                    jebVar.c();
                }
            } else {
                wu4 wu4Var = jebVar.N0;
                if (wu4Var != null && wu4Var.getTranslationY() > 0.0f && !jebVar.M0) {
                    if (jebVar.R1 || jebVar.N0.getTranslationY() >= jebVar.N0.getPadding()) {
                        z2 = false;
                    }
                    jebVar.d(z2);
                }
            }
            jebVar.M0 = false;
            jebVar.X = false;
            jebVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        jeb jebVar = this.o0;
        return (height - jebVar.r.getBottom()) + jebVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.o0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        jeb jebVar = this.o0;
        return (height - jebVar.c0) - jebVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        st stVar;
        x24 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        jeb jebVar = this.o0;
        int i6 = jebVar.a0;
        int measuredHeight2 = jebVar.n0.getMeasuredHeight();
        if (jebVar.W) {
            i6 = 0;
        }
        int i7 = jebVar.T;
        int b = bwe.b((measuredWidth - i7) / 2, jebVar.Z, (measuredWidth - jebVar.b0) - i7);
        int i8 = jebVar.T + b;
        if (jebVar.W) {
            i5 = jebVar.U;
        } else {
            int i9 = jebVar.c0;
            int i10 = jebVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (jebVar.K) {
                float f = jebVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = jebVar.U;
                }
            }
            if (i11 - i6 >= gl.M(40.0f)) {
                i6 = i11;
            }
            i5 = jebVar.U;
        }
        jebVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        jebVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        tdb tdbVar = jebVar.D2;
        if (tdbVar != null) {
            tdbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        wu4 wu4Var = jebVar.N0;
        if (wu4Var != null) {
            wu4Var.layout((measuredWidth - wu4Var.getMeasuredWidth()) / 2, 0, (jebVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        zdb zdbVar = jebVar.d1;
        if (zdbVar != null && (emojiView = zdbVar.f.getEmojiView()) != null) {
            emojiView.layout(jebVar.Z, (measuredHeight - jebVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - jebVar.b0, measuredHeight - jebVar.c0);
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            x24 x24Var = ndbVar.d2;
            if (x24Var != null) {
                x24Var.layout(jebVar.Z, (measuredHeight - jebVar.c0) - x24Var.getMeasuredHeight(), measuredWidth - jebVar.b0, measuredHeight - jebVar.c0);
            }
            q69 q69Var = jebVar.w1.J1;
            if (q69Var != null) {
                int i12 = jebVar.Z;
                q69Var.layout(i12, jebVar.a0, q69Var.getMeasuredWidth() + i12, jebVar.w1.J1.getMeasuredHeight() + jebVar.a0);
                if (jebVar.w1.J1.getReactionsWindow() != null) {
                    stVar = jebVar.w1.J1.getReactionsWindow().c;
                } else {
                    stVar = null;
                }
                if (stVar != null) {
                    int i13 = jebVar.Z;
                    stVar.layout(i13, jebVar.a0, stVar.getMeasuredWidth() + i13, stVar.getMeasuredHeight() + jebVar.a0);
                }
            }
        }
        udb udbVar = jebVar.s1;
        if (udbVar != null) {
            udbVar.e.setPadding(0, jebVar.a0, 0, jebVar.c0);
            jebVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            jebVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        vdb vdbVar = jebVar.t1;
        if (vdbVar != null) {
            vdbVar.f.setPadding(0, jebVar.a0, 0, jebVar.c0);
            jebVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            jebVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof oq3) {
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
        jeb jebVar = this.o0;
        int i6 = (size - jebVar.Z) - jebVar.b0;
        int i7 = jebVar.a0;
        int i8 = jebVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = gl.M(48.0f);
        jebVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            jebVar.T = i6;
            jebVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            jebVar.W = z;
        } else {
            jebVar.W = false;
            jebVar.U = me4.f(size2, M, i8, i7);
            jebVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - jebVar.U;
        if (jebVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        jebVar.V = Utilities.j(i11 - i3, gl.M(68.0f), gl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (jebVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        jebVar.r.measure(View.MeasureSpec.makeMeasureSpec(jebVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(jebVar.U + jebVar.V, 1073741824));
        jebVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        tdb tdbVar = jebVar.D2;
        if (tdbVar != null) {
            tdbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        wu4 wu4Var = jebVar.N0;
        if (wu4Var != null) {
            wu4Var.measure(View.MeasureSpec.makeMeasureSpec(jebVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        zdb zdbVar = jebVar.d1;
        if (zdbVar != null) {
            x24 emojiView = zdbVar.f.getEmojiView();
            Q();
            gl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            x24 x24Var = ndbVar.d2;
            if (x24Var != null) {
                x24Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(jebVar.w1.d2.getLayoutParams().height, 1073741824));
            }
            q69 q69Var = jebVar.w1.J1;
            if (q69Var != null) {
                measureChild(q69Var, i, i2);
                if (jebVar.w1.J1.getReactionsWindow() != null) {
                    measureChild(jebVar.w1.J1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof oq3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof m11) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = gl.M(340.0f);
                if (jebVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        udb udbVar = jebVar.s1;
        if (udbVar != null) {
            udbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            jebVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        vdb vdbVar = jebVar.t1;
        if (vdbVar != null) {
            vdbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            jebVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
