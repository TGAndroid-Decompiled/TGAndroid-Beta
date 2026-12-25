package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class je1 implements Runnable {
    public final byte a;
    public final re1 b;

    public je1(re1 re1Var, byte b) {
        this.a = b;
        this.b = re1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        re1 re1Var = this.b;
        switch (b) {
            case 0:
                re1Var.t();
                return;
            default:
                boolean z = re1Var.p0;
                FrameLayout frameLayout = re1Var.N;
                oe1 oe1Var = re1Var.r;
                le1 le1Var = re1Var.f;
                if (re1Var.s0 != z) {
                    re1Var.s0 = z;
                    ValueAnimator valueAnimator = re1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        re1Var.t0 = null;
                    }
                    cxc cxcVar = re1Var.n0;
                    if (cxcVar != null) {
                        cxcVar.a(Boolean.valueOf(z));
                    }
                    re1Var.d(z);
                    if (z) {
                        ne1 ne1Var = re1Var.Q;
                        if (ne1Var != null) {
                            ne1Var.setVisibility(0);
                        }
                        oe1Var.setVisibility(0);
                    } else {
                        le1Var.getEditText().scrollBy(0, -le1Var.getEditText().getScrollY());
                    }
                    float f2 = re1Var.r0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    re1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(re1Var, (byte) 27));
                    if (!z) {
                        le1Var.getEditText().setAllowDrawCursor(false);
                    }
                    re1Var.t0.addListener(new a8((byte) 10, re1Var, z));
                    ValueAnimator valueAnimator2 = re1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        re1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new kg4((byte) 1));
                        re1Var.t0.setDuration(420L);
                    }
                    re1Var.t0.start();
                    r04 editText = le1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = re1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = le1Var.a.length();
                        } else {
                            i = 0;
                        }
                        le1Var.setSelection(i);
                        le1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        re1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        re1Var.j0.setInterpolator(k93.h);
                        re1Var.j0.start();
                    }
                    le1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        le1Var.getEditText().j(false, true);
                        return;
                    } else if (xwa.o() >= 1 && !ml6.f()) {
                        Bitmap bitmap = re1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            re1Var.u0 = bitmap;
                        }
                        re1Var.B0 = true;
                        re1Var.i(bitmap);
                        re1Var.B0 = false;
                        Bitmap bitmap2 = re1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = re1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            re1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = re1Var.w0;
                            if (matrix == null) {
                                re1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            re1Var.v0.setLocalMatrix(re1Var.w0);
                            if (re1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                re1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            re1Var.x0.setShader(re1Var.v0);
                            return;
                        }
                        re1Var.u0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
