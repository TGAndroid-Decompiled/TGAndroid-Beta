package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class vb1 implements Runnable {
    public final byte a;
    public final dc1 b;

    public vb1(dc1 dc1Var, byte b) {
        this.a = b;
        this.b = dc1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        dc1 dc1Var = this.b;
        switch (b) {
            case 0:
                dc1Var.t();
                return;
            default:
                boolean z = dc1Var.m0;
                FrameLayout frameLayout = dc1Var.K;
                ac1 ac1Var = dc1Var.r;
                xb1 xb1Var = dc1Var.f;
                if (dc1Var.p0 != z) {
                    dc1Var.p0 = z;
                    ValueAnimator valueAnimator = dc1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        dc1Var.q0 = null;
                    }
                    shc shcVar = dc1Var.k0;
                    if (shcVar != null) {
                        shcVar.a(Boolean.valueOf(z));
                    }
                    dc1Var.d(z);
                    if (z) {
                        zb1 zb1Var = dc1Var.N;
                        if (zb1Var != null) {
                            zb1Var.setVisibility(0);
                        }
                        ac1Var.setVisibility(0);
                    } else {
                        xb1Var.getEditText().scrollBy(0, -xb1Var.getEditText().getScrollY());
                    }
                    float f2 = dc1Var.o0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    dc1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(dc1Var, (byte) 26));
                    if (!z) {
                        xb1Var.getEditText().setAllowDrawCursor(false);
                    }
                    dc1Var.q0.addListener(new y7((byte) 11, dc1Var, z));
                    ValueAnimator valueAnimator2 = dc1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(gb.w);
                        dc1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new ea4((byte) 1));
                        dc1Var.q0.setDuration(420L);
                    }
                    dc1Var.q0.start();
                    gv3 editText = xb1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = dc1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = xb1Var.a.length();
                        } else {
                            i = 0;
                        }
                        xb1Var.setSelection(i);
                        xb1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        dc1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        dc1Var.g0.setInterpolator(q53.h);
                        dc1Var.g0.start();
                    }
                    xb1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        xb1Var.getEditText().j(false, true);
                        return;
                    } else if (vja.o() >= 1 && !mb6.f()) {
                        Bitmap bitmap = dc1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            dc1Var.r0 = bitmap;
                        }
                        dc1Var.y0 = true;
                        dc1Var.i(bitmap);
                        dc1Var.y0 = false;
                        Bitmap bitmap2 = dc1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = dc1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            dc1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = dc1Var.t0;
                            if (matrix == null) {
                                dc1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            dc1Var.s0.setLocalMatrix(dc1Var.t0);
                            if (dc1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                dc1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            dc1Var.u0.setShader(dc1Var.s0);
                            return;
                        }
                        dc1Var.r0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
