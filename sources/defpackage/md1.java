package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class md1 implements Runnable {
    public final byte a;
    public final ud1 b;

    public md1(ud1 ud1Var, byte b) {
        this.a = b;
        this.b = ud1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        ud1 ud1Var = this.b;
        switch (b) {
            case 0:
                ud1Var.t();
                return;
            default:
                boolean z = ud1Var.p0;
                FrameLayout frameLayout = ud1Var.N;
                rd1 rd1Var = ud1Var.r;
                od1 od1Var = ud1Var.f;
                if (ud1Var.s0 != z) {
                    ud1Var.s0 = z;
                    ValueAnimator valueAnimator = ud1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ud1Var.t0 = null;
                    }
                    yvc yvcVar = ud1Var.n0;
                    if (yvcVar != null) {
                        yvcVar.a(Boolean.valueOf(z));
                    }
                    ud1Var.d(z);
                    if (z) {
                        qd1 qd1Var = ud1Var.Q;
                        if (qd1Var != null) {
                            qd1Var.setVisibility(0);
                        }
                        rd1Var.setVisibility(0);
                    } else {
                        od1Var.getEditText().scrollBy(0, -od1Var.getEditText().getScrollY());
                    }
                    float f2 = ud1Var.r0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    ud1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(ud1Var, (byte) 26));
                    if (!z) {
                        od1Var.getEditText().setAllowDrawCursor(false);
                    }
                    ud1Var.t0.addListener(new a8((byte) 10, ud1Var, z));
                    ValueAnimator valueAnimator2 = ud1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        ud1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new if4((byte) 1));
                        ud1Var.t0.setDuration(420L);
                    }
                    ud1Var.t0.start();
                    lz3 editText = od1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = ud1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = od1Var.a.length();
                        } else {
                            i = 0;
                        }
                        od1Var.setSelection(i);
                        od1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        ud1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        ud1Var.j0.setInterpolator(i83.h);
                        ud1Var.j0.start();
                    }
                    od1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        od1Var.getEditText().j(false, true);
                        return;
                    } else if (hwa.o() >= 1 && !fk6.f()) {
                        Bitmap bitmap = ud1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            ud1Var.u0 = bitmap;
                        }
                        ud1Var.B0 = true;
                        ud1Var.i(bitmap);
                        ud1Var.B0 = false;
                        Bitmap bitmap2 = ud1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = ud1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            ud1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = ud1Var.w0;
                            if (matrix == null) {
                                ud1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            ud1Var.v0.setLocalMatrix(ud1Var.w0);
                            if (ud1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                ud1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            ud1Var.x0.setShader(ud1Var.v0);
                            return;
                        }
                        ud1Var.u0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
