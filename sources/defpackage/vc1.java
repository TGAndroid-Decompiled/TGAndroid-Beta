package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class vc1 implements Runnable {
    public final byte a;
    public final dd1 b;

    public vc1(dd1 dd1Var, byte b) {
        this.a = b;
        this.b = dd1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        dd1 dd1Var = this.b;
        switch (b) {
            case 0:
                dd1Var.t();
                return;
            default:
                boolean z = dd1Var.m0;
                FrameLayout frameLayout = dd1Var.K;
                ad1 ad1Var = dd1Var.r;
                xc1 xc1Var = dd1Var.f;
                if (dd1Var.p0 != z) {
                    dd1Var.p0 = z;
                    ValueAnimator valueAnimator = dd1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        dd1Var.q0 = null;
                    }
                    xmc xmcVar = dd1Var.k0;
                    if (xmcVar != null) {
                        xmcVar.a(Boolean.valueOf(z));
                    }
                    dd1Var.d(z);
                    if (z) {
                        zc1 zc1Var = dd1Var.N;
                        if (zc1Var != null) {
                            zc1Var.setVisibility(0);
                        }
                        ad1Var.setVisibility(0);
                    } else {
                        xc1Var.getEditText().scrollBy(0, -xc1Var.getEditText().getScrollY());
                    }
                    float f2 = dd1Var.o0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    dd1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(dd1Var, (byte) 26));
                    if (!z) {
                        xc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    dd1Var.q0.addListener(new a8((byte) 11, dd1Var, z));
                    ValueAnimator valueAnimator2 = dd1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        dd1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new ub4((byte) 1));
                        dd1Var.q0.setDuration(420L);
                    }
                    dd1Var.q0.start();
                    xw3 editText = xc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = dd1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = xc1Var.a.length();
                        } else {
                            i = 0;
                        }
                        xc1Var.setSelection(i);
                        xc1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        dd1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        dd1Var.g0.setInterpolator(f73.h);
                        dd1Var.g0.start();
                    }
                    xc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        xc1Var.getEditText().j(false, true);
                        return;
                    } else if (goa.o() >= 1 && !ye6.f()) {
                        Bitmap bitmap = dd1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            dd1Var.r0 = bitmap;
                        }
                        dd1Var.y0 = true;
                        dd1Var.i(bitmap);
                        dd1Var.y0 = false;
                        Bitmap bitmap2 = dd1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = dd1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            dd1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = dd1Var.t0;
                            if (matrix == null) {
                                dd1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            dd1Var.s0.setLocalMatrix(dd1Var.t0);
                            if (dd1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                dd1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            dd1Var.u0.setShader(dd1Var.s0);
                            return;
                        }
                        dd1Var.r0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
