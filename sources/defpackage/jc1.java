package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class jc1 implements Runnable {
    public final byte a;
    public final rc1 b;

    public jc1(rc1 rc1Var, byte b) {
        this.a = b;
        this.b = rc1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        rc1 rc1Var = this.b;
        switch (b) {
            case 0:
                rc1Var.t();
                return;
            default:
                boolean z = rc1Var.m0;
                FrameLayout frameLayout = rc1Var.K;
                oc1 oc1Var = rc1Var.r;
                lc1 lc1Var = rc1Var.f;
                if (rc1Var.p0 != z) {
                    rc1Var.p0 = z;
                    ValueAnimator valueAnimator = rc1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        rc1Var.q0 = null;
                    }
                    rfc rfcVar = rc1Var.k0;
                    if (rfcVar != null) {
                        rfcVar.a(Boolean.valueOf(z));
                    }
                    rc1Var.d(z);
                    if (z) {
                        nc1 nc1Var = rc1Var.N;
                        if (nc1Var != null) {
                            nc1Var.setVisibility(0);
                        }
                        oc1Var.setVisibility(0);
                    } else {
                        lc1Var.getEditText().scrollBy(0, -lc1Var.getEditText().getScrollY());
                    }
                    float f2 = rc1Var.o0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    rc1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(rc1Var, (byte) 26));
                    if (!z) {
                        lc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    rc1Var.q0.addListener(new y7((byte) 11, rc1Var, z));
                    ValueAnimator valueAnimator2 = rc1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(hb.w);
                        rc1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new aa4());
                        rc1Var.q0.setDuration(420L);
                    }
                    rc1Var.q0.start();
                    gv3 editText = lc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = rc1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = lc1Var.a.length();
                        } else {
                            i = 0;
                        }
                        lc1Var.setSelection(i);
                        lc1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        rc1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        rc1Var.g0.setInterpolator(r53.h);
                        rc1Var.g0.start();
                    }
                    lc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        lc1Var.getEditText().j(false, true);
                        return;
                    } else if (rha.o() >= 1 && !ga6.f()) {
                        Bitmap bitmap = rc1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            rc1Var.r0 = bitmap;
                        }
                        rc1Var.y0 = true;
                        rc1Var.i(bitmap);
                        rc1Var.y0 = false;
                        Bitmap bitmap2 = rc1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = rc1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            rc1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = rc1Var.t0;
                            if (matrix == null) {
                                rc1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            rc1Var.s0.setLocalMatrix(rc1Var.t0);
                            if (rc1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                rc1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            rc1Var.u0.setShader(rc1Var.s0);
                            return;
                        }
                        rc1Var.r0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
