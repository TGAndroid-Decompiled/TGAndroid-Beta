package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class nc1 implements Runnable {
    public final byte a;
    public final vc1 b;

    public nc1(vc1 vc1Var, byte b) {
        this.a = b;
        this.b = vc1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        vc1 vc1Var = this.b;
        switch (b) {
            case 0:
                vc1Var.t();
                return;
            default:
                boolean z = vc1Var.m0;
                FrameLayout frameLayout = vc1Var.K;
                sc1 sc1Var = vc1Var.r;
                pc1 pc1Var = vc1Var.f;
                if (vc1Var.p0 != z) {
                    vc1Var.p0 = z;
                    ValueAnimator valueAnimator = vc1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        vc1Var.q0 = null;
                    }
                    mkc mkcVar = vc1Var.k0;
                    if (mkcVar != null) {
                        mkcVar.a(Boolean.valueOf(z));
                    }
                    vc1Var.d(z);
                    if (z) {
                        rc1 rc1Var = vc1Var.N;
                        if (rc1Var != null) {
                            rc1Var.setVisibility(0);
                        }
                        sc1Var.setVisibility(0);
                    } else {
                        pc1Var.getEditText().scrollBy(0, -pc1Var.getEditText().getScrollY());
                    }
                    float f2 = vc1Var.o0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    vc1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(vc1Var, (byte) 26));
                    if (!z) {
                        pc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    vc1Var.q0.addListener(new a8((byte) 11, vc1Var, z));
                    ValueAnimator valueAnimator2 = vc1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(jb.w);
                        vc1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new bb4((byte) 1));
                        vc1Var.q0.setDuration(420L);
                    }
                    vc1Var.q0.start();
                    fw3 editText = pc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = vc1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = pc1Var.a.length();
                        } else {
                            i = 0;
                        }
                        pc1Var.setSelection(i);
                        pc1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        vc1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        vc1Var.g0.setInterpolator(n63.h);
                        vc1Var.g0.start();
                    }
                    pc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        pc1Var.getEditText().j(false, true);
                        return;
                    } else if (fma.o() >= 1 && !wc6.f()) {
                        Bitmap bitmap = vc1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            vc1Var.r0 = bitmap;
                        }
                        vc1Var.y0 = true;
                        vc1Var.i(bitmap);
                        vc1Var.y0 = false;
                        Bitmap bitmap2 = vc1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = vc1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            vc1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = vc1Var.t0;
                            if (matrix == null) {
                                vc1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            vc1Var.s0.setLocalMatrix(vc1Var.t0);
                            if (vc1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                vc1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            vc1Var.u0.setShader(vc1Var.s0);
                            return;
                        }
                        vc1Var.r0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
