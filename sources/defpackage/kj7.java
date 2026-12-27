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
public final class kj7 extends FrameLayout {
    public final byte a;
    public final vj7 b;

    public kj7(vj7 vj7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vj7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        vj7 vj7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                lj7 lj7Var = vj7Var.d0;
                lj7Var.e(canvas);
                ArrayList arrayList = lj7Var.J;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    s24 s24Var = (s24) w50.g(1, arrayList);
                    ImageReceiver imageReceiver = s24Var.r;
                    oz5 oz5Var = imageReceiver.j0;
                    if (oz5Var == null) {
                        oz5Var = imageReceiver.S;
                    }
                    if (oz5Var == null) {
                        oz5Var = imageReceiver.a0;
                    }
                    if (oz5Var != null) {
                        String str = s24Var.s;
                        if (str == null) {
                            TLRPC.Document document = oz5Var.i;
                            if (document != null) {
                                str = hk4.t("tgs", document);
                                s24Var.s = str;
                            } else {
                                str = hk4.t("tgs", oz5Var.f);
                                s24Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = nz5.z().s(s24Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    vj7Var.a0.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!lj7Var.J.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (vj7Var.H > 0.0f && vj7Var.h != null) {
                    vj7Var.n.reset();
                    float width = getWidth() / vj7Var.e.getWidth();
                    vj7Var.n.postScale(width, width);
                    vj7Var.f.setLocalMatrix(vj7Var.n);
                    vj7Var.h.setAlpha((int) (vj7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), vj7Var.h);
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
        mj7 mj7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                vj7 vj7Var = this.b;
                if (!vj7Var.j0 || vj7Var.k0) {
                    ArrayList arrayList = vj7Var.Q;
                    rj7 rj7Var = vj7Var.N;
                    if (vj7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        vj7Var.b(iArr);
                        vj7Var.a0.setScaleX(vj7Var.Z.getScaleX());
                        vj7Var.a0.setScaleY(vj7Var.Z.getScaleY());
                        int[] iArr2 = vj7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = rj7Var.getMeasuredHeight() - vj7Var.a0.getHeight();
                        if (vj7Var.h0 != null) {
                            i5 = an.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = an.M(8.0f) + vj7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = an.M(f);
                        ViewGroup viewGroup = vj7Var.c0;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (vj7Var.J.getMeasuredHeight() - an.M(8.0f)) - vj7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (vj7Var.Z.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - vj7Var.Z.getHeight();
                        }
                        vj7Var.a0.setX(an.M(6.0f) + (iArr[0] - (mj7Var.getWidth() - vj7Var.a0.l())));
                        vj7Var.a0.setY(iArr[1]);
                        if (vj7Var.s0) {
                            iArr[0] = iArr[0] - (vj7Var.b0 - vj7Var.Z.l());
                        }
                        rj7Var.setX((an.M(7.0f) + iArr[0]) - rj7Var.getMeasuredWidth());
                        if (vj7Var.j0) {
                            g19.u(rj7Var.animate().translationY(((vj7Var.a0.getHeight() + iArr[1]) - rj7Var.getMeasuredHeight()) - rj7Var.getTop()), ye2.V, 250L);
                        } else {
                            rj7Var.setY((vj7Var.a0.getHeight() + iArr[1]) - rj7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = vj7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((an.M(7.0f) + iArr[0]) - vj7Var.c0.getMeasuredWidth());
                            ViewGroup viewGroup3 = vj7Var.c0;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -an.M(6.0f);
                            } else {
                                height = vj7Var.a0.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = vj7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(w50.d(6.0f, (vj7Var.a0.l() + iArr[0]) - vj7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = vj7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = vj7Var.g0;
                                float max = Math.max(vj7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                vj7Var.f0 = max;
                                frameLayout2.setY(max);
                                nj7 nj7Var = vj7Var.h0;
                                if (nj7Var != null) {
                                    nj7Var.setY(Math.max(vj7Var.d.b, (vj7Var.o0.top - an.M(24.0f)) - vj7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (vj7Var.a0.getHeight() + iArr[1]) - rj7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = vj7Var.g0;
                                float max2 = Math.max(vj7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + an.M(24.0f);
                                vj7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                nj7 nj7Var2 = vj7Var.h0;
                                if (nj7Var2 != null) {
                                    nj7Var2.setY(Math.max(0.0f, (height2 - nj7Var2.getMeasuredHeight()) - vj7Var.f0));
                                }
                            }
                        }
                    }
                    vj7Var.j0 = true;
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
                vj7 vj7Var = this.b;
                rn0.d(vj7Var.m0, vj7Var.I);
                ViewGroup viewGroup = vj7Var.c0;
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
