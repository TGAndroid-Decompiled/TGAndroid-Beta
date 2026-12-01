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
public final class o97 extends FrameLayout {
    public final byte a;
    public final z97 b;

    public o97(z97 z97Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = z97Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                p97 p97Var = z97Var.a0;
                p97Var.e(canvas);
                ArrayList arrayList = p97Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    cx3 cx3Var = (cx3) m00.g(1, arrayList);
                    ImageReceiver imageReceiver = cx3Var.r;
                    iq5 iq5Var = imageReceiver.g0;
                    if (iq5Var == null) {
                        iq5Var = imageReceiver.P;
                    }
                    if (iq5Var == null) {
                        iq5Var = imageReceiver.X;
                    }
                    if (iq5Var != null) {
                        String str = cx3Var.s;
                        if (str == null) {
                            TLRPC.Document document = iq5Var.i;
                            if (document != null) {
                                str = ud4.s("tgs", document);
                                cx3Var.s = str;
                            } else {
                                str = ud4.s("tgs", iq5Var.f);
                                cx3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = hq5.z().s(cx3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    z97Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!p97Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (z97Var.E > 0.0f && z97Var.h != null) {
                    z97Var.n.reset();
                    float width = getWidth() / z97Var.e.getWidth();
                    z97Var.n.postScale(width, width);
                    z97Var.f.setLocalMatrix(z97Var.n);
                    z97Var.h.setAlpha((int) (z97Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), z97Var.h);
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
        q97 q97Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                z97 z97Var = this.b;
                if (!z97Var.g0 || z97Var.h0) {
                    ArrayList arrayList = z97Var.N;
                    v97 v97Var = z97Var.K;
                    if (z97Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        z97Var.b(iArr);
                        z97Var.X.setScaleX(z97Var.W.getScaleX());
                        z97Var.X.setScaleY(z97Var.W.getScaleY());
                        int[] iArr2 = z97Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = v97Var.getMeasuredHeight() - z97Var.X.getHeight();
                        if (z97Var.e0 != null) {
                            i5 = gl.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = gl.M(8.0f) + z97Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = gl.M(f);
                        ViewGroup viewGroup = z97Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (z97Var.G.getMeasuredHeight() - gl.M(8.0f)) - z97Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (z97Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - z97Var.W.getHeight();
                        }
                        z97Var.X.setX(gl.M(6.0f) + (iArr[0] - (q97Var.getWidth() - z97Var.X.l())));
                        z97Var.X.setY(iArr[1]);
                        if (z97Var.p0) {
                            iArr[0] = iArr[0] - (z97Var.Y - z97Var.W.l());
                        }
                        v97Var.setX((gl.M(7.0f) + iArr[0]) - v97Var.getMeasuredWidth());
                        if (z97Var.g0) {
                            vo8.t(v97Var.animate().translationY(((z97Var.X.getHeight() + iArr[1]) - v97Var.getMeasuredHeight()) - v97Var.getTop()), cc2.V, 250L);
                        } else {
                            v97Var.setY((z97Var.X.getHeight() + iArr[1]) - v97Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = z97Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((gl.M(7.0f) + iArr[0]) - z97Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = z97Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -gl.M(6.0f);
                            } else {
                                height = z97Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = z97Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(m00.d(6.0f, (z97Var.X.l() + iArr[0]) - z97Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = z97Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = z97Var.d0;
                                float max = Math.max(z97Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                z97Var.c0 = max;
                                frameLayout2.setY(max);
                                r97 r97Var = z97Var.e0;
                                if (r97Var != null) {
                                    r97Var.setY(Math.max(z97Var.d.b, (z97Var.l0.top - gl.M(24.0f)) - z97Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (z97Var.X.getHeight() + iArr[1]) - v97Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = z97Var.d0;
                                float max2 = Math.max(z97Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + gl.M(24.0f);
                                z97Var.c0 = max2;
                                frameLayout3.setY(max2);
                                r97 r97Var2 = z97Var.e0;
                                if (r97Var2 != null) {
                                    r97Var2.setY(Math.max(0.0f, (height2 - r97Var2.getMeasuredHeight()) - z97Var.c0));
                                }
                            }
                        }
                    }
                    z97Var.g0 = true;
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
                z97 z97Var = this.b;
                fl0.d(z97Var.j0, z97Var.F);
                ViewGroup viewGroup = z97Var.Z;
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
