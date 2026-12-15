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
public final class rc7 extends FrameLayout {
    public final byte a;
    public final cd7 b;

    public rc7(cd7 cd7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = cd7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                sc7 sc7Var = cd7Var.a0;
                sc7Var.e(canvas);
                ArrayList arrayList = sc7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    uy3 uy3Var = (uy3) o40.h(1, arrayList);
                    ImageReceiver imageReceiver = uy3Var.r;
                    tt5 tt5Var = imageReceiver.g0;
                    if (tt5Var == null) {
                        tt5Var = imageReceiver.P;
                    }
                    if (tt5Var == null) {
                        tt5Var = imageReceiver.X;
                    }
                    if (tt5Var != null) {
                        String str = uy3Var.s;
                        if (str == null) {
                            TLRPC.Document document = tt5Var.i;
                            if (document != null) {
                                str = xf4.s("tgs", document);
                                uy3Var.s = str;
                            } else {
                                str = xf4.s("tgs", tt5Var.f);
                                uy3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = st5.z().s(uy3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    cd7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!sc7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (cd7Var.E > 0.0f && cd7Var.h != null) {
                    cd7Var.n.reset();
                    float width = getWidth() / cd7Var.e.getWidth();
                    cd7Var.n.postScale(width, width);
                    cd7Var.f.setLocalMatrix(cd7Var.n);
                    cd7Var.h.setAlpha((int) (cd7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), cd7Var.h);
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
        tc7 tc7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                cd7 cd7Var = this.b;
                if (!cd7Var.g0 || cd7Var.h0) {
                    ArrayList arrayList = cd7Var.N;
                    yc7 yc7Var = cd7Var.K;
                    if (cd7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        cd7Var.b(iArr);
                        cd7Var.X.setScaleX(cd7Var.W.getScaleX());
                        cd7Var.X.setScaleY(cd7Var.W.getScaleY());
                        int[] iArr2 = cd7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = yc7Var.getMeasuredHeight() - cd7Var.X.getHeight();
                        if (cd7Var.e0 != null) {
                            i5 = bm.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = bm.M(8.0f) + cd7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = bm.M(f);
                        ViewGroup viewGroup = cd7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (cd7Var.G.getMeasuredHeight() - bm.M(8.0f)) - cd7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (cd7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - cd7Var.W.getHeight();
                        }
                        cd7Var.X.setX(bm.M(6.0f) + (iArr[0] - (tc7Var.getWidth() - cd7Var.X.l())));
                        cd7Var.X.setY(iArr[1]);
                        if (cd7Var.p0) {
                            iArr[0] = iArr[0] - (cd7Var.Y - cd7Var.W.l());
                        }
                        yc7Var.setX((bm.M(7.0f) + iArr[0]) - yc7Var.getMeasuredWidth());
                        if (cd7Var.g0) {
                            dt8.u(yc7Var.animate().translationY(((cd7Var.X.getHeight() + iArr[1]) - yc7Var.getMeasuredHeight()) - yc7Var.getTop()), cd2.V, 250L);
                        } else {
                            yc7Var.setY((cd7Var.X.getHeight() + iArr[1]) - yc7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = cd7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((bm.M(7.0f) + iArr[0]) - cd7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = cd7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -bm.M(6.0f);
                            } else {
                                height = cd7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = cd7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(o40.d(6.0f, (cd7Var.X.l() + iArr[0]) - cd7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = cd7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = cd7Var.d0;
                                float max = Math.max(cd7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                cd7Var.c0 = max;
                                frameLayout2.setY(max);
                                uc7 uc7Var = cd7Var.e0;
                                if (uc7Var != null) {
                                    uc7Var.setY(Math.max(cd7Var.d.b, (cd7Var.l0.top - bm.M(24.0f)) - cd7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (cd7Var.X.getHeight() + iArr[1]) - yc7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = cd7Var.d0;
                                float max2 = Math.max(cd7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + bm.M(24.0f);
                                cd7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                uc7 uc7Var2 = cd7Var.e0;
                                if (uc7Var2 != null) {
                                    uc7Var2.setY(Math.max(0.0f, (height2 - uc7Var2.getMeasuredHeight()) - cd7Var.c0));
                                }
                            }
                        }
                    }
                    cd7Var.g0 = true;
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
                cd7 cd7Var = this.b;
                em0.d(cd7Var.j0, cd7Var.F);
                ViewGroup viewGroup = cd7Var.Z;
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
