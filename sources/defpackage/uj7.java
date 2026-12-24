package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uj7 extends FrameLayout {
    public final byte a;
    public final fk7 b;

    public uj7(fk7 fk7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = fk7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        fk7 fk7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                vj7 vj7Var = fk7Var.d0;
                vj7Var.e(canvas);
                ArrayList arrayList = vj7Var.J;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    x24 x24Var = (x24) y50.g(1, arrayList);
                    ImageReceiver imageReceiver = x24Var.r;
                    xz5 xz5Var = imageReceiver.j0;
                    if (xz5Var == null) {
                        xz5Var = imageReceiver.S;
                    }
                    if (xz5Var == null) {
                        xz5Var = imageReceiver.a0;
                    }
                    if (xz5Var != null) {
                        String str = x24Var.s;
                        if (str == null) {
                            TLRPC.Document document = xz5Var.i;
                            if (document != null) {
                                str = ok4.t("tgs", document);
                                x24Var.s = str;
                            } else {
                                str = ok4.t("tgs", xz5Var.f);
                                x24Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = wz5.z().s(x24Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    fk7Var.a0.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!vj7Var.J.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (fk7Var.H > 0.0f && fk7Var.h != null) {
                    fk7Var.n.reset();
                    float width = getWidth() / fk7Var.e.getWidth();
                    fk7Var.n.postScale(width, width);
                    fk7Var.f.setLocalMatrix(fk7Var.n);
                    fk7Var.h.setAlpha((int) (fk7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fk7Var.h);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas2);
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 1:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    this.b.onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        int measuredHeight;
        wj7 wj7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                fk7 fk7Var = this.b;
                if (!fk7Var.j0 || fk7Var.k0) {
                    ArrayList arrayList = fk7Var.Q;
                    bk7 bk7Var = fk7Var.N;
                    if (fk7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        fk7Var.b(iArr);
                        fk7Var.a0.setScaleX(fk7Var.Z.getScaleX());
                        fk7Var.a0.setScaleY(fk7Var.Z.getScaleY());
                        int[] iArr2 = fk7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = bk7Var.getMeasuredHeight() - fk7Var.a0.getHeight();
                        if (fk7Var.h0 != null) {
                            i5 = cn.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = cn.M(8.0f) + fk7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = cn.M(f);
                        ViewGroup viewGroup = fk7Var.c0;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (fk7Var.J.getMeasuredHeight() - cn.M(8.0f)) - fk7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (fk7Var.Z.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - fk7Var.Z.getHeight();
                        }
                        fk7Var.a0.setX(cn.M(6.0f) + (iArr[0] - (wj7Var.getWidth() - fk7Var.a0.l())));
                        fk7Var.a0.setY(iArr[1]);
                        if (fk7Var.s0) {
                            iArr[0] = iArr[0] - (fk7Var.b0 - fk7Var.Z.l());
                        }
                        bk7Var.setX((cn.M(7.0f) + iArr[0]) - bk7Var.getMeasuredWidth());
                        if (fk7Var.j0) {
                            j19.u(bk7Var.animate().translationY(((fk7Var.a0.getHeight() + iArr[1]) - bk7Var.getMeasuredHeight()) - bk7Var.getTop()), gf2.V, 250L);
                        } else {
                            bk7Var.setY((fk7Var.a0.getHeight() + iArr[1]) - bk7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = fk7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((cn.M(7.0f) + iArr[0]) - fk7Var.c0.getMeasuredWidth());
                            ViewGroup viewGroup3 = fk7Var.c0;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -cn.M(6.0f);
                            } else {
                                height = fk7Var.a0.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = fk7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(y50.d(6.0f, (fk7Var.a0.l() + iArr[0]) - fk7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = fk7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = fk7Var.g0;
                                float max = Math.max(fk7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                fk7Var.f0 = max;
                                frameLayout2.setY(max);
                                xj7 xj7Var = fk7Var.h0;
                                if (xj7Var != null) {
                                    xj7Var.setY(Math.max(fk7Var.d.b, (fk7Var.o0.top - cn.M(24.0f)) - fk7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (fk7Var.a0.getHeight() + iArr[1]) - bk7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = fk7Var.g0;
                                float max2 = Math.max(fk7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + cn.M(24.0f);
                                fk7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                xj7 xj7Var2 = fk7Var.h0;
                                if (xj7Var2 != null) {
                                    xj7Var2.setY(Math.max(0.0f, (height2 - xj7Var2.getMeasuredHeight()) - fk7Var.f0));
                                }
                            }
                        }
                    }
                    fk7Var.j0 = true;
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onSizeChanged(i, i2, i3, i4);
                fk7 fk7Var = this.b;
                vn0.d(fk7Var.m0, fk7Var.I);
                ViewGroup viewGroup = fk7Var.c0;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
