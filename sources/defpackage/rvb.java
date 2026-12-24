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
public final class rvb extends i6b {
    public final oo4 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final svb i0;

    public rvb(svb svbVar, Activity activity) {
        super(activity, null);
        this.i0 = svbVar;
        this.e0 = false;
        this.a0 = new oo4(activity, new qvb(this));
        this.b0 = new ScaleGestureDetector(activity, new o78(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        svb svbVar = this.i0;
        float width = bitmap.getWidth() / svbVar.n.getWidth();
        canvas.scale(width, width);
        TextureView textureView = svbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = svbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(svbVar.l0.getX() + svbVar.r.getX(), svbVar.l0.getY() + svbVar.r.getY());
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
        canvas.translate(svbVar.r.getX(), svbVar.r.getY());
        for (int i = 0; i < svbVar.r.getChildCount(); i++) {
            View childAt = svbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == svbVar.l0) {
                    for (int i2 = 0; i2 < svbVar.l0.getChildCount(); i2++) {
                        View childAt2 = svbVar.l0.getChildAt(i2);
                        if (childAt2 != svbVar.b1 && childAt2 != svbVar.F0 && childAt2.getVisibility() == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rvb.dispatchDraw(android.graphics.Canvas):void");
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
        svb svbVar = this.i0;
        vp2 vp2Var = svbVar.M0;
        boolean z2 = true;
        if (vp2Var != null && vp2Var.e) {
            float y = svbVar.M0.getY() + svbVar.m0.getY() + svbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + svbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            svbVar.M0.a(false, true);
            svbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.u(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (svbVar.r.getTranslationY() > 0.0f) {
                if (svbVar.O > 0.4f) {
                    svbVar.p(true);
                } else {
                    svbVar.c();
                }
            } else {
                p35 p35Var = svbVar.Q0;
                if (p35Var != null && p35Var.getTranslationY() > 0.0f && !svbVar.P0) {
                    if (svbVar.U1 || svbVar.Q0.getTranslationY() >= svbVar.Q0.getPadding()) {
                        z2 = false;
                    }
                    svbVar.d(z2);
                }
            }
            svbVar.P0 = false;
            svbVar.a0 = false;
            svbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public int getBottomPadding() {
        int height = getHeight();
        svb svbVar = this.i0;
        return (height - svbVar.r.getBottom()) + svbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        svb svbVar = this.i0;
        return (height - svbVar.f0) - svbVar.r.getBottom();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        wga wgaVar;
        p94 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        svb svbVar = this.i0;
        int i6 = svbVar.d0;
        int measuredHeight2 = svbVar.q0.getMeasuredHeight();
        if (svbVar.Z) {
            i6 = 0;
        }
        int i7 = svbVar.W;
        int b = qhf.b((measuredWidth - i7) / 2, svbVar.c0, (measuredWidth - svbVar.e0) - i7);
        int i8 = svbVar.W + b;
        if (svbVar.Z) {
            i5 = svbVar.X;
        } else {
            int i9 = svbVar.f0;
            int i10 = svbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (svbVar.N) {
                float f = svbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = svbVar.X;
                }
            }
            if (i11 - i6 >= cn.M(40.0f)) {
                i6 = i11;
            }
            i5 = svbVar.X;
        }
        svbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        svbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        dvb dvbVar = svbVar.H2;
        if (dvbVar != null) {
            dvbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        p35 p35Var = svbVar.Q0;
        if (p35Var != null) {
            p35Var.layout((measuredWidth - p35Var.getMeasuredWidth()) / 2, 0, (svbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        jvb jvbVar = svbVar.g1;
        if (jvbVar != null && (emojiView = jvbVar.f.getEmojiView()) != null) {
            emojiView.layout(svbVar.c0, (measuredHeight - svbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - svbVar.e0, measuredHeight - svbVar.f0);
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            p94 p94Var = xubVar.Z1;
            if (p94Var != null) {
                p94Var.layout(svbVar.c0, (measuredHeight - svbVar.f0) - p94Var.getMeasuredHeight(), measuredWidth - svbVar.e0, measuredHeight - svbVar.f0);
            }
            bm9 bm9Var = svbVar.z1.F1;
            if (bm9Var != null) {
                int i12 = svbVar.c0;
                bm9Var.layout(i12, svbVar.d0, bm9Var.getMeasuredWidth() + i12, svbVar.z1.F1.getMeasuredHeight() + svbVar.d0);
                if (svbVar.z1.F1.getReactionsWindow() != null) {
                    wgaVar = svbVar.z1.F1.getReactionsWindow().c;
                } else {
                    wgaVar = null;
                }
                if (wgaVar != null) {
                    int i13 = svbVar.c0;
                    wgaVar.layout(i13, svbVar.d0, wgaVar.getMeasuredWidth() + i13, wgaVar.getMeasuredHeight() + svbVar.d0);
                }
            }
        }
        evb evbVar = svbVar.v1;
        if (evbVar != null) {
            evbVar.e.setPadding(0, svbVar.d0, 0, svbVar.f0);
            svbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            svbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        fvb fvbVar = svbVar.w1;
        if (fvbVar != null) {
            fvbVar.f.setPadding(0, svbVar.d0, 0, svbVar.f0);
            svbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            svbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof bx3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof m41) {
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
        svb svbVar = this.i0;
        int i7 = (size - svbVar.c0) - svbVar.e0;
        int i8 = svbVar.d0;
        int i9 = svbVar.f0;
        int ceil = (int) Math.ceil((i7 / 9.0f) * 16.0f);
        int M = cn.M(48.0f);
        svbVar.Y = M;
        int i10 = ceil + M;
        int i11 = size2 - i9;
        if (i10 <= i11) {
            svbVar.W = i7;
            svbVar.X = ceil;
            if (i10 > i11 - i8) {
                z = true;
            } else {
                z = false;
            }
            svbVar.Z = z;
        } else {
            svbVar.Z = false;
            svbVar.X = ((size2 - M) - i9) - i8;
            svbVar.W = (int) Math.ceil((i3 * 9.0f) / 16.0f);
        }
        int i12 = size2 - svbVar.X;
        if (svbVar.Z) {
            i4 = 0;
        } else {
            i4 = i8;
        }
        svbVar.Y = Utilities.j(i12 - i4, cn.M(68.0f), cn.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        if (svbVar.Z) {
            i5 = systemUiVisibility | 4;
        } else {
            i5 = systemUiVisibility & (-5);
        }
        setSystemUiVisibility(i5);
        svbVar.r.measure(View.MeasureSpec.makeMeasureSpec(svbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(svbVar.X + svbVar.Y, 1073741824));
        svbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        dvb dvbVar = svbVar.H2;
        if (dvbVar != null) {
            dvbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        p35 p35Var = svbVar.Q0;
        if (p35Var != null) {
            p35Var.measure(View.MeasureSpec.makeMeasureSpec(svbVar.W, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        jvb jvbVar = svbVar.g1;
        if (jvbVar != null) {
            p94 emojiView = jvbVar.f.getEmojiView();
            J();
            cn.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, 1073741824));
            }
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            p94 p94Var = xubVar.Z1;
            if (p94Var != null) {
                p94Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(svbVar.z1.Z1.getLayoutParams().height, 1073741824));
            }
            bm9 bm9Var = svbVar.z1.F1;
            if (bm9Var != null) {
                measureChild(bm9Var, i, i2);
                if (svbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(svbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof bx3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof m41) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                int M2 = cn.M(340.0f);
                if (svbVar.Z) {
                    i6 = 0;
                } else {
                    i6 = i8;
                }
                childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(M2, size2 - i6), 1073741824));
            }
        }
        evb evbVar = svbVar.v1;
        if (evbVar != null) {
            evbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            svbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        fvb fvbVar = svbVar.w1;
        if (fvbVar != null) {
            fvbVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            svbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(size, size2);
    }
}
