package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class sc1 implements Runnable {
    public final byte a;
    public final ad1 b;

    public sc1(ad1 ad1Var, byte b) {
        this.a = b;
        this.b = ad1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        ad1 ad1Var = this.b;
        switch (b) {
            case 0:
                ad1Var.t();
                return;
            default:
                boolean z = ad1Var.m0;
                FrameLayout frameLayout = ad1Var.K;
                xc1 xc1Var = ad1Var.r;
                uc1 uc1Var = ad1Var.f;
                if (ad1Var.p0 != z) {
                    ad1Var.p0 = z;
                    ValueAnimator valueAnimator = ad1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ad1Var.q0 = null;
                    }
                    glc glcVar = ad1Var.k0;
                    if (glcVar != null) {
                        glcVar.a(Boolean.valueOf(z));
                    }
                    ad1Var.d(z);
                    if (z) {
                        wc1 wc1Var = ad1Var.N;
                        if (wc1Var != null) {
                            wc1Var.setVisibility(0);
                        }
                        xc1Var.setVisibility(0);
                    } else {
                        uc1Var.getEditText().scrollBy(0, -uc1Var.getEditText().getScrollY());
                    }
                    float f2 = ad1Var.o0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    ad1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(ad1Var, (byte) 27));
                    if (!z) {
                        uc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    ad1Var.q0.addListener(new a8((byte) 11, ad1Var, z));
                    ValueAnimator valueAnimator2 = ad1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        ad1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new fb4((byte) 1));
                        ad1Var.q0.setDuration(420L);
                    }
                    ad1Var.q0.start();
                    jw3 editText = uc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = ad1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = uc1Var.a.length();
                        } else {
                            i = 0;
                        }
                        uc1Var.setSelection(i);
                        uc1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        ad1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        ad1Var.g0.setInterpolator(t63.h);
                        ad1Var.g0.start();
                    }
                    uc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        uc1Var.getEditText().j(false, true);
                        return;
                    } else if (bna.o() >= 1 && !be6.f()) {
                        Bitmap bitmap = ad1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            ad1Var.r0 = bitmap;
                        }
                        ad1Var.y0 = true;
                        ad1Var.i(bitmap);
                        ad1Var.y0 = false;
                        Bitmap bitmap2 = ad1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = ad1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            ad1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = ad1Var.t0;
                            if (matrix == null) {
                                ad1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            ad1Var.s0.setLocalMatrix(ad1Var.t0);
                            if (ad1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                ad1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            ad1Var.u0.setShader(ad1Var.s0);
                            return;
                        }
                        ad1Var.r0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
