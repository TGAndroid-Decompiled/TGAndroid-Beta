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
public final class g87 extends FrameLayout {
    public final byte a;
    public final r87 b;

    public g87(r87 r87Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = r87Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                h87 h87Var = r87Var.a0;
                h87Var.e(canvas);
                ArrayList arrayList = h87Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    xw3 xw3Var = (xw3) b10.g(1, arrayList);
                    ImageReceiver imageReceiver = xw3Var.r;
                    ep5 ep5Var = imageReceiver.g0;
                    if (ep5Var == null) {
                        ep5Var = imageReceiver.P;
                    }
                    if (ep5Var == null) {
                        ep5Var = imageReceiver.X;
                    }
                    if (ep5Var != null) {
                        String str = xw3Var.s;
                        if (str == null) {
                            TLRPC.Document document = ep5Var.i;
                            if (document != null) {
                                str = ad4.r("tgs", document);
                                xw3Var.s = str;
                            } else {
                                str = ad4.r("tgs", ep5Var.f);
                                xw3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = dp5.z().s(xw3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    r87Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!h87Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (r87Var.E > 0.0f && r87Var.h != null) {
                    r87Var.n.reset();
                    float width = getWidth() / r87Var.e.getWidth();
                    r87Var.n.postScale(width, width);
                    r87Var.f.setLocalMatrix(r87Var.n);
                    r87Var.h.setAlpha((int) (r87Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), r87Var.h);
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
        i87 i87Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                r87 r87Var = this.b;
                if (!r87Var.g0 || r87Var.h0) {
                    ArrayList arrayList = r87Var.N;
                    n87 n87Var = r87Var.K;
                    if (r87Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        r87Var.b(iArr);
                        r87Var.X.setScaleX(r87Var.W.getScaleX());
                        r87Var.X.setScaleY(r87Var.W.getScaleY());
                        int[] iArr2 = r87Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = n87Var.getMeasuredHeight() - r87Var.X.getHeight();
                        if (r87Var.e0 != null) {
                            i5 = hm.L(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int L = hm.L(8.0f) + r87Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int L2 = hm.L(f);
                        ViewGroup viewGroup = r87Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = L2 + measuredHeight;
                        int measuredHeight3 = (r87Var.G.getMeasuredHeight() - hm.L(8.0f)) - r87Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < L) {
                            iArr[1] = L + i6;
                        }
                        if (r87Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - r87Var.W.getHeight();
                        }
                        r87Var.X.setX(hm.L(6.0f) + (iArr[0] - (i87Var.getWidth() - r87Var.X.l())));
                        r87Var.X.setY(iArr[1]);
                        if (r87Var.p0) {
                            iArr[0] = iArr[0] - (r87Var.Y - r87Var.W.l());
                        }
                        n87Var.setX((hm.L(7.0f) + iArr[0]) - n87Var.getMeasuredWidth());
                        if (r87Var.g0) {
                            um8.t(n87Var.animate().translationY(((r87Var.X.getHeight() + iArr[1]) - n87Var.getMeasuredHeight()) - n87Var.getTop()), fc2.V, 250L);
                        } else {
                            n87Var.setY((r87Var.X.getHeight() + iArr[1]) - n87Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = r87Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((hm.L(7.0f) + iArr[0]) - r87Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = r87Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -hm.L(6.0f);
                            } else {
                                height = r87Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = r87Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(b10.d(6.0f, (r87Var.X.l() + iArr[0]) - r87Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = r87Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = r87Var.d0;
                                float max = Math.max(r87Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                r87Var.c0 = max;
                                frameLayout2.setY(max);
                                j87 j87Var = r87Var.e0;
                                if (j87Var != null) {
                                    j87Var.setY(Math.max(r87Var.d.b, (r87Var.l0.top - hm.L(24.0f)) - r87Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (r87Var.X.getHeight() + iArr[1]) - n87Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = r87Var.d0;
                                float max2 = Math.max(r87Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + hm.L(24.0f);
                                r87Var.c0 = max2;
                                frameLayout3.setY(max2);
                                j87 j87Var2 = r87Var.e0;
                                if (j87Var2 != null) {
                                    j87Var2.setY(Math.max(0.0f, (height2 - j87Var2.getMeasuredHeight()) - r87Var.c0));
                                }
                            }
                        }
                    }
                    r87Var.g0 = true;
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
                r87 r87Var = this.b;
                ul0.c(r87Var.j0, r87Var.F);
                ViewGroup viewGroup = r87Var.Z;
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
