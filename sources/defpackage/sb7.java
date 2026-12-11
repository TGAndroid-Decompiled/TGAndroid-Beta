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
public final class sb7 extends FrameLayout {
    public final byte a;
    public final dc7 b;

    public sb7(dc7 dc7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = dc7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                tb7 tb7Var = dc7Var.a0;
                tb7Var.e(canvas);
                ArrayList arrayList = tb7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    dy3 dy3Var = (dy3) j10.g(1, arrayList);
                    ImageReceiver imageReceiver = dy3Var.r;
                    vs5 vs5Var = imageReceiver.g0;
                    if (vs5Var == null) {
                        vs5Var = imageReceiver.P;
                    }
                    if (vs5Var == null) {
                        vs5Var = imageReceiver.X;
                    }
                    if (vs5Var != null) {
                        String str = dy3Var.s;
                        if (str == null) {
                            TLRPC.Document document = vs5Var.i;
                            if (document != null) {
                                str = gf4.s("tgs", document);
                                dy3Var.s = str;
                            } else {
                                str = gf4.s("tgs", vs5Var.f);
                                dy3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = us5.z().s(dy3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    dc7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!tb7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (dc7Var.E > 0.0f && dc7Var.h != null) {
                    dc7Var.n.reset();
                    float width = getWidth() / dc7Var.e.getWidth();
                    dc7Var.n.postScale(width, width);
                    dc7Var.f.setLocalMatrix(dc7Var.n);
                    dc7Var.h.setAlpha((int) (dc7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), dc7Var.h);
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
        ub7 ub7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                dc7 dc7Var = this.b;
                if (!dc7Var.g0 || dc7Var.h0) {
                    ArrayList arrayList = dc7Var.N;
                    zb7 zb7Var = dc7Var.K;
                    if (dc7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        dc7Var.b(iArr);
                        dc7Var.X.setScaleX(dc7Var.W.getScaleX());
                        dc7Var.X.setScaleY(dc7Var.W.getScaleY());
                        int[] iArr2 = dc7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = zb7Var.getMeasuredHeight() - dc7Var.X.getHeight();
                        if (dc7Var.e0 != null) {
                            i5 = am.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = am.M(8.0f) + dc7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = am.M(f);
                        ViewGroup viewGroup = dc7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (dc7Var.G.getMeasuredHeight() - am.M(8.0f)) - dc7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (dc7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - dc7Var.W.getHeight();
                        }
                        dc7Var.X.setX(am.M(6.0f) + (iArr[0] - (ub7Var.getWidth() - dc7Var.X.l())));
                        dc7Var.X.setY(iArr[1]);
                        if (dc7Var.p0) {
                            iArr[0] = iArr[0] - (dc7Var.Y - dc7Var.W.l());
                        }
                        zb7Var.setX((am.M(7.0f) + iArr[0]) - zb7Var.getMeasuredWidth());
                        if (dc7Var.g0) {
                            zr8.t(zb7Var.animate().translationY(((dc7Var.X.getHeight() + iArr[1]) - zb7Var.getMeasuredHeight()) - zb7Var.getTop()), xc2.V, 250L);
                        } else {
                            zb7Var.setY((dc7Var.X.getHeight() + iArr[1]) - zb7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = dc7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((am.M(7.0f) + iArr[0]) - dc7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = dc7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -am.M(6.0f);
                            } else {
                                height = dc7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = dc7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(j10.d(6.0f, (dc7Var.X.l() + iArr[0]) - dc7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = dc7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = dc7Var.d0;
                                float max = Math.max(dc7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                dc7Var.c0 = max;
                                frameLayout2.setY(max);
                                vb7 vb7Var = dc7Var.e0;
                                if (vb7Var != null) {
                                    vb7Var.setY(Math.max(dc7Var.d.b, (dc7Var.l0.top - am.M(24.0f)) - dc7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (dc7Var.X.getHeight() + iArr[1]) - zb7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = dc7Var.d0;
                                float max2 = Math.max(dc7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + am.M(24.0f);
                                dc7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                vb7 vb7Var2 = dc7Var.e0;
                                if (vb7Var2 != null) {
                                    vb7Var2.setY(Math.max(0.0f, (height2 - vb7Var2.getMeasuredHeight()) - dc7Var.c0));
                                }
                            }
                        }
                    }
                    dc7Var.g0 = true;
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
                dc7 dc7Var = this.b;
                em0.d(dc7Var.j0, dc7Var.F);
                ViewGroup viewGroup = dc7Var.Z;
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
