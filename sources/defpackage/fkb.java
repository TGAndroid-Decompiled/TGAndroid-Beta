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
public final class fkb extends hva {
    public final so4 T;
    public final ScaleGestureDetector U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public float b0;
    public float c0;
    public float d0;
    public final gkb e0;

    public fkb(gkb gkbVar, Activity activity) {
        super(activity, null);
        this.e0 = gkbVar;
        this.a0 = false;
        this.T = new so4(activity, new dkb(this));
        this.U = new ScaleGestureDetector(activity, new ekb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        gkb gkbVar = this.e0;
        float width = bitmap.getWidth() / gkbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = gkbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = gkbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(gkbVar.i0.getX() + gkbVar.r.getX(), gkbVar.i0.getY() + gkbVar.r.getY());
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
        canvas.translate(gkbVar.r.getX(), gkbVar.r.getY());
        for (int i = 0; i < gkbVar.r.getChildCount(); i++) {
            View childAt = gkbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == gkbVar.i0) {
                    for (int i2 = 0; i2 < gkbVar.i0.getChildCount(); i2++) {
                        View childAt2 = gkbVar.i0.getChildAt(i2);
                        if (childAt2 != gkbVar.Y0 && childAt2 != gkbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fkb.dispatchDraw(android.graphics.Canvas):void");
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
        gkb gkbVar = this.e0;
        en2 en2Var = gkbVar.J0;
        boolean z2 = true;
        if (en2Var != null && en2Var.e) {
            float y = gkbVar.J0.getY() + gkbVar.j0.getY() + gkbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + gkbVar.J0.getHeight()) || this.W) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.W = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            gkbVar.J0.a(false, true);
            gkbVar.m0(true);
        }
        if (this.W && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.W = false;
        }
        this.U.onTouchEvent(motionEvent);
        this.T.I(motionEvent);
        if (motionEvent.getAction() == 1 && !this.V) {
            if (gkbVar.r.getTranslationY() > 0.0f) {
                if (gkbVar.L > 0.4f) {
                    gkbVar.p(true);
                } else {
                    gkbVar.c();
                }
            } else {
                tx4 tx4Var = gkbVar.N0;
                if (tx4Var != null && tx4Var.getTranslationY() > 0.0f && !gkbVar.M0) {
                    if (gkbVar.R1 || gkbVar.N0.getTranslationY() >= gkbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    gkbVar.d(z2);
                }
            }
            gkbVar.M0 = false;
            gkbVar.X = false;
            gkbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        gkb gkbVar = this.e0;
        return (height - gkbVar.r.getBottom()) + gkbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.e0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        gkb gkbVar = this.e0;
        return (height - gkbVar.c0) - gkbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        pu puVar;
        a54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        gkb gkbVar = this.e0;
        int i6 = gkbVar.a0;
        int measuredHeight2 = gkbVar.n0.getMeasuredHeight();
        if (gkbVar.W) {
            i6 = 0;
        }
        int i7 = gkbVar.T;
        int b = r2f.b((measuredWidth - i7) / 2, gkbVar.Z, (measuredWidth - gkbVar.b0) - i7);
        int i8 = gkbVar.T + b;
        if (gkbVar.W) {
            i5 = gkbVar.U;
        } else {
            int i9 = gkbVar.c0;
            int i10 = gkbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (gkbVar.K) {
                float f = gkbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = gkbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = gkbVar.U;
        }
        gkbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        gkbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        qjb qjbVar = gkbVar.E2;
        if (qjbVar != null) {
            qjbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        tx4 tx4Var = gkbVar.N0;
        if (tx4Var != null) {
            tx4Var.layout((measuredWidth - tx4Var.getMeasuredWidth()) / 2, 0, (gkbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        wjb wjbVar = gkbVar.d1;
        if (wjbVar != null && (emojiView = wjbVar.f.getEmojiView()) != null) {
            emojiView.layout(gkbVar.Z, (measuredHeight - gkbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - gkbVar.b0, measuredHeight - gkbVar.c0);
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            a54 a54Var = kjbVar.T1;
            if (a54Var != null) {
                a54Var.layout(gkbVar.Z, (measuredHeight - gkbVar.c0) - a54Var.getMeasuredHeight(), measuredWidth - gkbVar.b0, measuredHeight - gkbVar.c0);
            }
            nc9 nc9Var = gkbVar.w1.z1;
            if (nc9Var != null) {
                int i12 = gkbVar.Z;
                nc9Var.layout(i12, gkbVar.a0, nc9Var.getMeasuredWidth() + i12, gkbVar.w1.z1.getMeasuredHeight() + gkbVar.a0);
                if (gkbVar.w1.z1.getReactionsWindow() != null) {
                    puVar = gkbVar.w1.z1.getReactionsWindow().c;
                } else {
                    puVar = null;
                }
                if (puVar != null) {
                    int i13 = gkbVar.Z;
                    puVar.layout(i13, gkbVar.a0, puVar.getMeasuredWidth() + i13, puVar.getMeasuredHeight() + gkbVar.a0);
                }
            }
        }
        rjb rjbVar = gkbVar.s1;
        if (rjbVar != null) {
            rjbVar.e.setPadding(0, gkbVar.a0, 0, gkbVar.c0);
            gkbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            gkbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        sjb sjbVar = gkbVar.t1;
        if (sjbVar != null) {
            sjbVar.f.setPadding(0, gkbVar.a0, 0, gkbVar.c0);
            gkbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            gkbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ps3) {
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
        gkb gkbVar = this.e0;
        int i6 = (size - gkbVar.Z) - gkbVar.b0;
        int i7 = gkbVar.a0;
        int i8 = gkbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        gkbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            gkbVar.T = i6;
            gkbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            gkbVar.W = z;
        } else {
            gkbVar.W = false;
            gkbVar.U = bh4.f(size2, M, i8, i7);
            gkbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - gkbVar.U;
        if (gkbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        gkbVar.V = Utilities.j(i11 - i3, bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (gkbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        gkbVar.r.measure(View.MeasureSpec.makeMeasureSpec(gkbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(gkbVar.U + gkbVar.V, 1073741824));
        gkbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        qjb qjbVar = gkbVar.E2;
        if (qjbVar != null) {
            qjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        tx4 tx4Var = gkbVar.N0;
        if (tx4Var != null) {
            tx4Var.measure(View.MeasureSpec.makeMeasureSpec(gkbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        wjb wjbVar = gkbVar.d1;
        if (wjbVar != null) {
            a54 emojiView = wjbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            a54 a54Var = kjbVar.T1;
            if (a54Var != null) {
                a54Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(gkbVar.w1.T1.getLayoutParams().height, 1073741824));
            }
            nc9 nc9Var = gkbVar.w1.z1;
            if (nc9Var != null) {
                measureChild(nc9Var, i, i2);
                if (gkbVar.w1.z1.getReactionsWindow() != null) {
                    measureChild(gkbVar.w1.z1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof ps3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof u21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = bm.M(340.0f);
                if (gkbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        rjb rjbVar = gkbVar.s1;
        if (rjbVar != null) {
            rjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            gkbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        sjb sjbVar = gkbVar.t1;
        if (sjbVar != null) {
            sjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            gkbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
