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
public final class qc7 extends FrameLayout {
    public final byte a;
    public final bd7 b;

    public qc7(bd7 bd7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bd7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                rc7 rc7Var = bd7Var.a0;
                rc7Var.e(canvas);
                ArrayList arrayList = rc7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    ty3 ty3Var = (ty3) o40.h(1, arrayList);
                    ImageReceiver imageReceiver = ty3Var.r;
                    st5 st5Var = imageReceiver.g0;
                    if (st5Var == null) {
                        st5Var = imageReceiver.P;
                    }
                    if (st5Var == null) {
                        st5Var = imageReceiver.X;
                    }
                    if (st5Var != null) {
                        String str = ty3Var.s;
                        if (str == null) {
                            TLRPC.Document document = st5Var.i;
                            if (document != null) {
                                str = wf4.s("tgs", document);
                                ty3Var.s = str;
                            } else {
                                str = wf4.s("tgs", st5Var.f);
                                ty3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = rt5.z().s(ty3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    bd7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!rc7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (bd7Var.E > 0.0f && bd7Var.h != null) {
                    bd7Var.n.reset();
                    float width = getWidth() / bd7Var.e.getWidth();
                    bd7Var.n.postScale(width, width);
                    bd7Var.f.setLocalMatrix(bd7Var.n);
                    bd7Var.h.setAlpha((int) (bd7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), bd7Var.h);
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
        sc7 sc7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                bd7 bd7Var = this.b;
                if (!bd7Var.g0 || bd7Var.h0) {
                    ArrayList arrayList = bd7Var.N;
                    xc7 xc7Var = bd7Var.K;
                    if (bd7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        bd7Var.b(iArr);
                        bd7Var.X.setScaleX(bd7Var.W.getScaleX());
                        bd7Var.X.setScaleY(bd7Var.W.getScaleY());
                        int[] iArr2 = bd7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = xc7Var.getMeasuredHeight() - bd7Var.X.getHeight();
                        if (bd7Var.e0 != null) {
                            i5 = bm.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = bm.M(8.0f) + bd7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = bm.M(f);
                        ViewGroup viewGroup = bd7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (bd7Var.G.getMeasuredHeight() - bm.M(8.0f)) - bd7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (bd7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - bd7Var.W.getHeight();
                        }
                        bd7Var.X.setX(bm.M(6.0f) + (iArr[0] - (sc7Var.getWidth() - bd7Var.X.l())));
                        bd7Var.X.setY(iArr[1]);
                        if (bd7Var.p0) {
                            iArr[0] = iArr[0] - (bd7Var.Y - bd7Var.W.l());
                        }
                        xc7Var.setX((bm.M(7.0f) + iArr[0]) - xc7Var.getMeasuredWidth());
                        if (bd7Var.g0) {
                            ct8.u(xc7Var.animate().translationY(((bd7Var.X.getHeight() + iArr[1]) - xc7Var.getMeasuredHeight()) - xc7Var.getTop()), cd2.V, 250L);
                        } else {
                            xc7Var.setY((bd7Var.X.getHeight() + iArr[1]) - xc7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = bd7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((bm.M(7.0f) + iArr[0]) - bd7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = bd7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -bm.M(6.0f);
                            } else {
                                height = bd7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = bd7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(o40.d(6.0f, (bd7Var.X.l() + iArr[0]) - bd7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = bd7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = bd7Var.d0;
                                float max = Math.max(bd7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                bd7Var.c0 = max;
                                frameLayout2.setY(max);
                                tc7 tc7Var = bd7Var.e0;
                                if (tc7Var != null) {
                                    tc7Var.setY(Math.max(bd7Var.d.b, (bd7Var.l0.top - bm.M(24.0f)) - bd7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (bd7Var.X.getHeight() + iArr[1]) - xc7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = bd7Var.d0;
                                float max2 = Math.max(bd7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + bm.M(24.0f);
                                bd7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                tc7 tc7Var2 = bd7Var.e0;
                                if (tc7Var2 != null) {
                                    tc7Var2.setY(Math.max(0.0f, (height2 - tc7Var2.getMeasuredHeight()) - bd7Var.c0));
                                }
                            }
                        }
                    }
                    bd7Var.g0 = true;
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
                bd7 bd7Var = this.b;
                em0.d(bd7Var.j0, bd7Var.F);
                ViewGroup viewGroup = bd7Var.Z;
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
