package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class jb1 implements Runnable {
    public final byte a;
    public final sb1 b;

    public jb1(sb1 sb1Var, byte b) {
        this.a = b;
        this.b = sb1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        sb1 sb1Var = this.b;
        switch (b) {
            case 0:
                sb1Var.t();
                return;
            default:
                boolean z = sb1Var.m0;
                FrameLayout frameLayout = sb1Var.K;
                pb1 pb1Var = sb1Var.r;
                mb1 mb1Var = sb1Var.f;
                if (sb1Var.p0 != z) {
                    sb1Var.p0 = z;
                    ValueAnimator valueAnimator = sb1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        sb1Var.q0 = null;
                    }
                    gfc gfcVar = sb1Var.k0;
                    if (gfcVar != null) {
                        gfcVar.a(Boolean.valueOf(z));
                    }
                    sb1Var.d(z);
                    if (z) {
                        ob1 ob1Var = sb1Var.N;
                        if (ob1Var != null) {
                            ob1Var.setVisibility(0);
                        }
                        pb1Var.setVisibility(0);
                    } else {
                        mb1Var.getEditText().scrollBy(0, -mb1Var.getEditText().getScrollY());
                    }
                    float f2 = sb1Var.o0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    sb1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(sb1Var, (byte) 25));
                    if (!z) {
                        mb1Var.getEditText().setAllowDrawCursor(false);
                    }
                    sb1Var.q0.addListener(new y7((byte) 11, sb1Var, z));
                    ValueAnimator valueAnimator2 = sb1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(gb.w);
                        sb1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new g94());
                        sb1Var.q0.setDuration(420L);
                    }
                    sb1Var.q0.start();
                    hu3 editText = mb1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = sb1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = mb1Var.a.length();
                        } else {
                            i = 0;
                        }
                        mb1Var.setSelection(i);
                        mb1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        sb1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        sb1Var.g0.setInterpolator(t43.h);
                        sb1Var.g0.start();
                    }
                    mb1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        mb1Var.getEditText().j(false, true);
                        return;
                    } else if (kha.o() >= 1 && !l96.f()) {
                        Bitmap bitmap = sb1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            sb1Var.r0 = bitmap;
                        }
                        sb1Var.y0 = true;
                        sb1Var.i(bitmap);
                        sb1Var.y0 = false;
                        Bitmap bitmap2 = sb1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = sb1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            sb1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = sb1Var.t0;
                            if (matrix == null) {
                                sb1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            sb1Var.s0.setLocalMatrix(sb1Var.t0);
                            if (sb1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                sb1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            sb1Var.u0.setShader(sb1Var.s0);
                            return;
                        }
                        sb1Var.r0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
