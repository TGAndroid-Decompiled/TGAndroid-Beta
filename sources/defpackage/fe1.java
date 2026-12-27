package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class fe1 implements Runnable {
    public final byte a;
    public final ne1 b;

    public fe1(ne1 ne1Var, byte b) {
        this.a = b;
        this.b = ne1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        ne1 ne1Var = this.b;
        switch (b) {
            case 0:
                ne1Var.t();
                return;
            default:
                boolean z = ne1Var.p0;
                FrameLayout frameLayout = ne1Var.N;
                ke1 ke1Var = ne1Var.r;
                he1 he1Var = ne1Var.f;
                if (ne1Var.s0 != z) {
                    ne1Var.s0 = z;
                    ValueAnimator valueAnimator = ne1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ne1Var.t0 = null;
                    }
                    qhe qheVar = ne1Var.n0;
                    if (qheVar != null) {
                        qheVar.a(Boolean.valueOf(z));
                    }
                    ne1Var.d(z);
                    if (z) {
                        je1 je1Var = ne1Var.Q;
                        if (je1Var != null) {
                            je1Var.setVisibility(0);
                        }
                        ke1Var.setVisibility(0);
                    } else {
                        he1Var.getEditText().scrollBy(0, -he1Var.getEditText().getScrollY());
                    }
                    float f2 = ne1Var.r0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    ne1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(ne1Var, (byte) 27));
                    if (!z) {
                        he1Var.getEditText().setAllowDrawCursor(false);
                    }
                    ne1Var.t0.addListener(new a8((byte) 10, ne1Var, z));
                    ValueAnimator valueAnimator2 = ne1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        ne1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new fg4((byte) 1));
                        ne1Var.t0.setDuration(420L);
                    }
                    ne1Var.t0.start();
                    o04 editText = he1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = ne1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = he1Var.a.length();
                        } else {
                            i = 0;
                        }
                        he1Var.setSelection(i);
                        he1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        ne1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        ne1Var.j0.setInterpolator(d93.h);
                        ne1Var.j0.start();
                    }
                    he1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        he1Var.getEditText().j(false, true);
                        return;
                    } else if (pxa.o() >= 1 && !il6.f()) {
                        Bitmap bitmap = ne1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            ne1Var.u0 = bitmap;
                        }
                        ne1Var.B0 = true;
                        ne1Var.i(bitmap);
                        ne1Var.B0 = false;
                        Bitmap bitmap2 = ne1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = ne1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            ne1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = ne1Var.w0;
                            if (matrix == null) {
                                ne1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            ne1Var.v0.setLocalMatrix(ne1Var.w0);
                            if (ne1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                ne1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            ne1Var.x0.setShader(ne1Var.v0);
                            return;
                        }
                        ne1Var.u0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
