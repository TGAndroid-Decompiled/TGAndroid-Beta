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
public final class ta7 extends FrameLayout {
    public final byte a;
    public final eb7 b;

    public ta7(eb7 eb7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = eb7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ua7 ua7Var = eb7Var.a0;
                ua7Var.e(canvas);
                ArrayList arrayList = ua7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    xx3 xx3Var = (xx3) a10.g(1, arrayList);
                    ImageReceiver imageReceiver = xx3Var.r;
                    lr5 lr5Var = imageReceiver.g0;
                    if (lr5Var == null) {
                        lr5Var = imageReceiver.P;
                    }
                    if (lr5Var == null) {
                        lr5Var = imageReceiver.X;
                    }
                    if (lr5Var != null) {
                        String str = xx3Var.s;
                        if (str == null) {
                            TLRPC.Document document = lr5Var.i;
                            if (document != null) {
                                str = ze4.s("tgs", document);
                                xx3Var.s = str;
                            } else {
                                str = ze4.s("tgs", lr5Var.f);
                                xx3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = kr5.z().s(xx3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    eb7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!ua7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (eb7Var.E > 0.0f && eb7Var.h != null) {
                    eb7Var.n.reset();
                    float width = getWidth() / eb7Var.e.getWidth();
                    eb7Var.n.postScale(width, width);
                    eb7Var.f.setLocalMatrix(eb7Var.n);
                    eb7Var.h.setAlpha((int) (eb7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), eb7Var.h);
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
        va7 va7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                eb7 eb7Var = this.b;
                if (!eb7Var.g0 || eb7Var.h0) {
                    ArrayList arrayList = eb7Var.N;
                    ab7 ab7Var = eb7Var.K;
                    if (eb7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        eb7Var.b(iArr);
                        eb7Var.X.setScaleX(eb7Var.W.getScaleX());
                        eb7Var.X.setScaleY(eb7Var.W.getScaleY());
                        int[] iArr2 = eb7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = ab7Var.getMeasuredHeight() - eb7Var.X.getHeight();
                        if (eb7Var.e0 != null) {
                            i5 = pl.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = pl.M(8.0f) + eb7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = pl.M(f);
                        ViewGroup viewGroup = eb7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (eb7Var.G.getMeasuredHeight() - pl.M(8.0f)) - eb7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (eb7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - eb7Var.W.getHeight();
                        }
                        eb7Var.X.setX(pl.M(6.0f) + (iArr[0] - (va7Var.getWidth() - eb7Var.X.l())));
                        eb7Var.X.setY(iArr[1]);
                        if (eb7Var.p0) {
                            iArr[0] = iArr[0] - (eb7Var.Y - eb7Var.W.l());
                        }
                        ab7Var.setX((pl.M(7.0f) + iArr[0]) - ab7Var.getMeasuredWidth());
                        if (eb7Var.g0) {
                            xq8.t(ab7Var.animate().translationY(((eb7Var.X.getHeight() + iArr[1]) - ab7Var.getMeasuredHeight()) - ab7Var.getTop()), pc2.V, 250L);
                        } else {
                            ab7Var.setY((eb7Var.X.getHeight() + iArr[1]) - ab7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = eb7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((pl.M(7.0f) + iArr[0]) - eb7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = eb7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -pl.M(6.0f);
                            } else {
                                height = eb7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = eb7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(a10.d(6.0f, (eb7Var.X.l() + iArr[0]) - eb7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = eb7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = eb7Var.d0;
                                float max = Math.max(eb7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                eb7Var.c0 = max;
                                frameLayout2.setY(max);
                                wa7 wa7Var = eb7Var.e0;
                                if (wa7Var != null) {
                                    wa7Var.setY(Math.max(eb7Var.d.b, (eb7Var.l0.top - pl.M(24.0f)) - eb7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (eb7Var.X.getHeight() + iArr[1]) - ab7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = eb7Var.d0;
                                float max2 = Math.max(eb7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + pl.M(24.0f);
                                eb7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                wa7 wa7Var2 = eb7Var.e0;
                                if (wa7Var2 != null) {
                                    wa7Var2.setY(Math.max(0.0f, (height2 - wa7Var2.getMeasuredHeight()) - eb7Var.c0));
                                }
                            }
                        }
                    }
                    eb7Var.g0 = true;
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
                eb7 eb7Var = this.b;
                sl0.d(eb7Var.j0, eb7Var.F);
                ViewGroup viewGroup = eb7Var.Z;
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
