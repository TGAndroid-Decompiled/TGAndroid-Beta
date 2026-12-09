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
public final class ec7 extends FrameLayout {
    public final byte a;
    public final pc7 b;

    public ec7(pc7 pc7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pc7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        pc7 pc7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                fc7 fc7Var = pc7Var.a0;
                fc7Var.e(canvas);
                ArrayList arrayList = fc7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    gy3 gy3Var = (gy3) k10.g(1, arrayList);
                    ImageReceiver imageReceiver = gy3Var.r;
                    ws5 ws5Var = imageReceiver.g0;
                    if (ws5Var == null) {
                        ws5Var = imageReceiver.P;
                    }
                    if (ws5Var == null) {
                        ws5Var = imageReceiver.X;
                    }
                    if (ws5Var != null) {
                        String str = gy3Var.s;
                        if (str == null) {
                            TLRPC.Document document = ws5Var.i;
                            if (document != null) {
                                str = hf4.s("tgs", document);
                                gy3Var.s = str;
                            } else {
                                str = hf4.s("tgs", ws5Var.f);
                                gy3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = vs5.z().s(gy3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    pc7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!fc7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (pc7Var.E > 0.0f && pc7Var.h != null) {
                    pc7Var.n.reset();
                    float width = getWidth() / pc7Var.e.getWidth();
                    pc7Var.n.postScale(width, width);
                    pc7Var.f.setLocalMatrix(pc7Var.n);
                    pc7Var.h.setAlpha((int) (pc7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pc7Var.h);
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
        gc7 gc7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                pc7 pc7Var = this.b;
                if (!pc7Var.g0 || pc7Var.h0) {
                    ArrayList arrayList = pc7Var.N;
                    lc7 lc7Var = pc7Var.K;
                    if (pc7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        pc7Var.b(iArr);
                        pc7Var.X.setScaleX(pc7Var.W.getScaleX());
                        pc7Var.X.setScaleY(pc7Var.W.getScaleY());
                        int[] iArr2 = pc7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = lc7Var.getMeasuredHeight() - pc7Var.X.getHeight();
                        if (pc7Var.e0 != null) {
                            i5 = bm.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = bm.M(8.0f) + pc7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = bm.M(f);
                        ViewGroup viewGroup = pc7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (pc7Var.G.getMeasuredHeight() - bm.M(8.0f)) - pc7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (pc7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - pc7Var.W.getHeight();
                        }
                        pc7Var.X.setX(bm.M(6.0f) + (iArr[0] - (gc7Var.getWidth() - pc7Var.X.l())));
                        pc7Var.X.setY(iArr[1]);
                        if (pc7Var.p0) {
                            iArr[0] = iArr[0] - (pc7Var.Y - pc7Var.W.l());
                        }
                        lc7Var.setX((bm.M(7.0f) + iArr[0]) - lc7Var.getMeasuredWidth());
                        if (pc7Var.g0) {
                            js8.t(lc7Var.animate().translationY(((pc7Var.X.getHeight() + iArr[1]) - lc7Var.getMeasuredHeight()) - lc7Var.getTop()), zc2.V, 250L);
                        } else {
                            lc7Var.setY((pc7Var.X.getHeight() + iArr[1]) - lc7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = pc7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((bm.M(7.0f) + iArr[0]) - pc7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = pc7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -bm.M(6.0f);
                            } else {
                                height = pc7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = pc7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(k10.d(6.0f, (pc7Var.X.l() + iArr[0]) - pc7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = pc7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = pc7Var.d0;
                                float max = Math.max(pc7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                pc7Var.c0 = max;
                                frameLayout2.setY(max);
                                hc7 hc7Var = pc7Var.e0;
                                if (hc7Var != null) {
                                    hc7Var.setY(Math.max(pc7Var.d.b, (pc7Var.l0.top - bm.M(24.0f)) - pc7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (pc7Var.X.getHeight() + iArr[1]) - lc7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = pc7Var.d0;
                                float max2 = Math.max(pc7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + bm.M(24.0f);
                                pc7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                hc7 hc7Var2 = pc7Var.e0;
                                if (hc7Var2 != null) {
                                    hc7Var2.setY(Math.max(0.0f, (height2 - hc7Var2.getMeasuredHeight()) - pc7Var.c0));
                                }
                            }
                        }
                    }
                    pc7Var.g0 = true;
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
                pc7 pc7Var = this.b;
                dm0.d(pc7Var.j0, pc7Var.F);
                ViewGroup viewGroup = pc7Var.Z;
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
