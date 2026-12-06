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
public final class jjb extends kua {
    public final kt4 T;
    public final ScaleGestureDetector U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public float b0;
    public float c0;
    public float d0;
    public final kjb e0;

    public jjb(kjb kjbVar, Activity activity) {
        super(activity, null);
        this.e0 = kjbVar;
        this.a0 = false;
        this.T = new kt4(activity, new hjb(this));
        this.U = new ScaleGestureDetector(activity, new ijb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        kjb kjbVar = this.e0;
        float width = bitmap.getWidth() / kjbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = kjbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = kjbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(kjbVar.i0.getX() + kjbVar.r.getX(), kjbVar.i0.getY() + kjbVar.r.getY());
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
        canvas.translate(kjbVar.r.getX(), kjbVar.r.getY());
        for (int i = 0; i < kjbVar.r.getChildCount(); i++) {
            View childAt = kjbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == kjbVar.i0) {
                    for (int i2 = 0; i2 < kjbVar.i0.getChildCount(); i2++) {
                        View childAt2 = kjbVar.i0.getChildAt(i2);
                        if (childAt2 != kjbVar.Y0 && childAt2 != kjbVar.C0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jjb.dispatchDraw(android.graphics.Canvas):void");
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
        kjb kjbVar = this.e0;
        zm2 zm2Var = kjbVar.J0;
        boolean z2 = true;
        if (zm2Var != null && zm2Var.e) {
            float y = kjbVar.J0.getY() + kjbVar.j0.getY() + kjbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + kjbVar.J0.getHeight()) || this.W) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.W = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            kjbVar.J0.a(false, true);
            kjbVar.m0(true);
        }
        if (this.W && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.W = false;
        }
        this.U.onTouchEvent(motionEvent);
        this.T.G(motionEvent);
        if (motionEvent.getAction() == 1 && !this.V) {
            if (kjbVar.r.getTranslationY() > 0.0f) {
                if (kjbVar.L > 0.4f) {
                    kjbVar.p(true);
                } else {
                    kjbVar.c();
                }
            } else {
                px4 px4Var = kjbVar.N0;
                if (px4Var != null && px4Var.getTranslationY() > 0.0f && !kjbVar.M0) {
                    if (kjbVar.R1 || kjbVar.N0.getTranslationY() >= kjbVar.N0.getPadding()) {
                        z2 = false;
                    }
                    kjbVar.d(z2);
                }
            }
            kjbVar.M0 = false;
            kjbVar.X = false;
            kjbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        kjb kjbVar = this.e0;
        return (height - kjbVar.r.getBottom()) + kjbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.e0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        kjb kjbVar = this.e0;
        return (height - kjbVar.c0) - kjbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ku kuVar;
        w44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        kjb kjbVar = this.e0;
        int i6 = kjbVar.a0;
        int measuredHeight2 = kjbVar.n0.getMeasuredHeight();
        if (kjbVar.W) {
            i6 = 0;
        }
        int i7 = kjbVar.T;
        int b = t1f.b((measuredWidth - i7) / 2, kjbVar.Z, (measuredWidth - kjbVar.b0) - i7);
        int i8 = kjbVar.T + b;
        if (kjbVar.W) {
            i5 = kjbVar.U;
        } else {
            int i9 = kjbVar.c0;
            int i10 = kjbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (kjbVar.K) {
                float f = kjbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = kjbVar.U;
                }
            }
            if (i11 - i6 >= ul.M(40.0f)) {
                i6 = i11;
            }
            i5 = kjbVar.U;
        }
        kjbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        kjbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        uib uibVar = kjbVar.E2;
        if (uibVar != null) {
            uibVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        px4 px4Var = kjbVar.N0;
        if (px4Var != null) {
            px4Var.layout((measuredWidth - px4Var.getMeasuredWidth()) / 2, 0, (kjbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null && (emojiView = ajbVar.f.getEmojiView()) != null) {
            emojiView.layout(kjbVar.Z, (measuredHeight - kjbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - kjbVar.b0, measuredHeight - kjbVar.c0);
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            w44 w44Var = oibVar.T1;
            if (w44Var != null) {
                w44Var.layout(kjbVar.Z, (measuredHeight - kjbVar.c0) - w44Var.getMeasuredHeight(), measuredWidth - kjbVar.b0, measuredHeight - kjbVar.c0);
            }
            ib9 ib9Var = kjbVar.w1.z1;
            if (ib9Var != null) {
                int i12 = kjbVar.Z;
                ib9Var.layout(i12, kjbVar.a0, ib9Var.getMeasuredWidth() + i12, kjbVar.w1.z1.getMeasuredHeight() + kjbVar.a0);
                if (kjbVar.w1.z1.getReactionsWindow() != null) {
                    kuVar = kjbVar.w1.z1.getReactionsWindow().c;
                } else {
                    kuVar = null;
                }
                if (kuVar != null) {
                    int i13 = kjbVar.Z;
                    kuVar.layout(i13, kjbVar.a0, kuVar.getMeasuredWidth() + i13, kuVar.getMeasuredHeight() + kjbVar.a0);
                }
            }
        }
        vib vibVar = kjbVar.s1;
        if (vibVar != null) {
            vibVar.e.setPadding(0, kjbVar.a0, 0, kjbVar.c0);
            kjbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            kjbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        wib wibVar = kjbVar.t1;
        if (wibVar != null) {
            wibVar.f.setPadding(0, kjbVar.a0, 0, kjbVar.c0);
            kjbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            kjbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ls3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof p21) {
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
        kjb kjbVar = this.e0;
        int i6 = (size - kjbVar.Z) - kjbVar.b0;
        int i7 = kjbVar.a0;
        int i8 = kjbVar.c0;
        int ceil = (int) Math.ceil((i6 / 9.0f) * 16.0f);
        int M = ul.M(48.0f);
        kjbVar.V = M;
        int i9 = ceil + M;
        int i10 = size2 - i8;
        if (i9 <= i10) {
            kjbVar.T = i6;
            kjbVar.U = ceil;
            if (i9 > i10 - i7) {
                z = true;
            } else {
                z = false;
            }
            kjbVar.W = z;
        } else {
            kjbVar.W = false;
            kjbVar.U = xg4.f(size2, M, i8, i7);
            kjbVar.T = (int) Math.ceil((f * 9.0f) / 16.0f);
        }
        int i11 = size2 - kjbVar.U;
        if (kjbVar.W) {
            i3 = 0;
        } else {
            i3 = i7;
        }
        kjbVar.V = Utilities.j(i11 - i3, ul.M(68.0f), ul.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (kjbVar.W) {
            i4 = systemUiVisibility | 4;
        } else {
            i4 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i4);
        kjbVar.r.measure(View.MeasureSpec.makeMeasureSpec(kjbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(kjbVar.U + kjbVar.V, 1073741824));
        kjbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        uib uibVar = kjbVar.E2;
        if (uibVar != null) {
            uibVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        px4 px4Var = kjbVar.N0;
        if (px4Var != null) {
            px4Var.measure(View.MeasureSpec.makeMeasureSpec(kjbVar.T, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null) {
            w44 emojiView = ajbVar.f.getEmojiView();
            J();
            ul.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            w44 w44Var = oibVar.T1;
            if (w44Var != null) {
                w44Var.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(kjbVar.w1.T1.getLayoutParams().height, 1073741824));
            }
            ib9 ib9Var = kjbVar.w1.z1;
            if (ib9Var != null) {
                measureChild(ib9Var, i, i2);
                if (kjbVar.w1.z1.getReactionsWindow() != null) {
                    measureChild(kjbVar.w1.z1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof ls3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof p21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int M2 = ul.M(340.0f);
                if (kjbVar.W) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i5), 1073741824));
            }
        }
        vib vibVar = kjbVar.s1;
        if (vibVar != null) {
            vibVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            kjbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        wib wibVar = kjbVar.t1;
        if (wibVar != null) {
            wibVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            kjbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
