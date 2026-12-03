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
public final class ha7 extends FrameLayout {
    public final byte a;
    public final sa7 b;

    public ha7(sa7 sa7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sa7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ia7 ia7Var = sa7Var.a0;
                ia7Var.e(canvas);
                ArrayList arrayList = ia7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    vx3 vx3Var = (vx3) z00.g(1, arrayList);
                    ImageReceiver imageReceiver = vx3Var.r;
                    cr5 cr5Var = imageReceiver.g0;
                    if (cr5Var == null) {
                        cr5Var = imageReceiver.P;
                    }
                    if (cr5Var == null) {
                        cr5Var = imageReceiver.X;
                    }
                    if (cr5Var != null) {
                        String str = vx3Var.s;
                        if (str == null) {
                            TLRPC.Document document = cr5Var.i;
                            if (document != null) {
                                str = pe4.s("tgs", document);
                                vx3Var.s = str;
                            } else {
                                str = pe4.s("tgs", cr5Var.f);
                                vx3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = br5.z().s(vx3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    sa7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!ia7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (sa7Var.E > 0.0f && sa7Var.h != null) {
                    sa7Var.n.reset();
                    float width = getWidth() / sa7Var.e.getWidth();
                    sa7Var.n.postScale(width, width);
                    sa7Var.f.setLocalMatrix(sa7Var.n);
                    sa7Var.h.setAlpha((int) (sa7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), sa7Var.h);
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
        ja7 ja7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                sa7 sa7Var = this.b;
                if (!sa7Var.g0 || sa7Var.h0) {
                    ArrayList arrayList = sa7Var.N;
                    oa7 oa7Var = sa7Var.K;
                    if (sa7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        sa7Var.b(iArr);
                        sa7Var.X.setScaleX(sa7Var.W.getScaleX());
                        sa7Var.X.setScaleY(sa7Var.W.getScaleY());
                        int[] iArr2 = sa7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = oa7Var.getMeasuredHeight() - sa7Var.X.getHeight();
                        if (sa7Var.e0 != null) {
                            i5 = ol.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = ol.M(8.0f) + sa7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = ol.M(f);
                        ViewGroup viewGroup = sa7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (sa7Var.G.getMeasuredHeight() - ol.M(8.0f)) - sa7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (sa7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - sa7Var.W.getHeight();
                        }
                        sa7Var.X.setX(ol.M(6.0f) + (iArr[0] - (ja7Var.getWidth() - sa7Var.X.l())));
                        sa7Var.X.setY(iArr[1]);
                        if (sa7Var.p0) {
                            iArr[0] = iArr[0] - (sa7Var.Y - sa7Var.W.l());
                        }
                        oa7Var.setX((ol.M(7.0f) + iArr[0]) - oa7Var.getMeasuredWidth());
                        if (sa7Var.g0) {
                            np8.t(oa7Var.animate().translationY(((sa7Var.X.getHeight() + iArr[1]) - oa7Var.getMeasuredHeight()) - oa7Var.getTop()), pc2.V, 250L);
                        } else {
                            oa7Var.setY((sa7Var.X.getHeight() + iArr[1]) - oa7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = sa7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((ol.M(7.0f) + iArr[0]) - sa7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = sa7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -ol.M(6.0f);
                            } else {
                                height = sa7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = sa7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(z00.d(6.0f, (sa7Var.X.l() + iArr[0]) - sa7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = sa7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = sa7Var.d0;
                                float max = Math.max(sa7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                sa7Var.c0 = max;
                                frameLayout2.setY(max);
                                ka7 ka7Var = sa7Var.e0;
                                if (ka7Var != null) {
                                    ka7Var.setY(Math.max(sa7Var.d.b, (sa7Var.l0.top - ol.M(24.0f)) - sa7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (sa7Var.X.getHeight() + iArr[1]) - oa7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = sa7Var.d0;
                                float max2 = Math.max(sa7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + ol.M(24.0f);
                                sa7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                ka7 ka7Var2 = sa7Var.e0;
                                if (ka7Var2 != null) {
                                    ka7Var2.setY(Math.max(0.0f, (height2 - ka7Var2.getMeasuredHeight()) - sa7Var.c0));
                                }
                            }
                        }
                    }
                    sa7Var.g0 = true;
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
                sa7 sa7Var = this.b;
                rl0.d(sa7Var.j0, sa7Var.F);
                ViewGroup viewGroup = sa7Var.Z;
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
