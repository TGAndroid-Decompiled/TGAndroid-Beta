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
public final class p97 extends FrameLayout {
    public final byte a;
    public final aa7 b;

    public p97(aa7 aa7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = aa7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                q97 q97Var = aa7Var.a0;
                q97Var.e(canvas);
                ArrayList arrayList = q97Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    cx3 cx3Var = (cx3) m00.g(1, arrayList);
                    ImageReceiver imageReceiver = cx3Var.r;
                    jq5 jq5Var = imageReceiver.g0;
                    if (jq5Var == null) {
                        jq5Var = imageReceiver.P;
                    }
                    if (jq5Var == null) {
                        jq5Var = imageReceiver.X;
                    }
                    if (jq5Var != null) {
                        String str = cx3Var.s;
                        if (str == null) {
                            TLRPC.Document document = jq5Var.i;
                            if (document != null) {
                                str = vd4.s("tgs", document);
                                cx3Var.s = str;
                            } else {
                                str = vd4.s("tgs", jq5Var.f);
                                cx3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = iq5.z().s(cx3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    aa7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!q97Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (aa7Var.E > 0.0f && aa7Var.h != null) {
                    aa7Var.n.reset();
                    float width = getWidth() / aa7Var.e.getWidth();
                    aa7Var.n.postScale(width, width);
                    aa7Var.f.setLocalMatrix(aa7Var.n);
                    aa7Var.h.setAlpha((int) (aa7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), aa7Var.h);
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
        r97 r97Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                aa7 aa7Var = this.b;
                if (!aa7Var.g0 || aa7Var.h0) {
                    ArrayList arrayList = aa7Var.N;
                    w97 w97Var = aa7Var.K;
                    if (aa7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        aa7Var.b(iArr);
                        aa7Var.X.setScaleX(aa7Var.W.getScaleX());
                        aa7Var.X.setScaleY(aa7Var.W.getScaleY());
                        int[] iArr2 = aa7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = w97Var.getMeasuredHeight() - aa7Var.X.getHeight();
                        if (aa7Var.e0 != null) {
                            i5 = gl.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = gl.M(8.0f) + aa7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = gl.M(f);
                        ViewGroup viewGroup = aa7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (aa7Var.G.getMeasuredHeight() - gl.M(8.0f)) - aa7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (aa7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - aa7Var.W.getHeight();
                        }
                        aa7Var.X.setX(gl.M(6.0f) + (iArr[0] - (r97Var.getWidth() - aa7Var.X.l())));
                        aa7Var.X.setY(iArr[1]);
                        if (aa7Var.p0) {
                            iArr[0] = iArr[0] - (aa7Var.Y - aa7Var.W.l());
                        }
                        w97Var.setX((gl.M(7.0f) + iArr[0]) - w97Var.getMeasuredWidth());
                        if (aa7Var.g0) {
                            yo8.t(w97Var.animate().translationY(((aa7Var.X.getHeight() + iArr[1]) - w97Var.getMeasuredHeight()) - w97Var.getTop()), cc2.V, 250L);
                        } else {
                            w97Var.setY((aa7Var.X.getHeight() + iArr[1]) - w97Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = aa7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((gl.M(7.0f) + iArr[0]) - aa7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = aa7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -gl.M(6.0f);
                            } else {
                                height = aa7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = aa7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(m00.d(6.0f, (aa7Var.X.l() + iArr[0]) - aa7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = aa7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = aa7Var.d0;
                                float max = Math.max(aa7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                aa7Var.c0 = max;
                                frameLayout2.setY(max);
                                s97 s97Var = aa7Var.e0;
                                if (s97Var != null) {
                                    s97Var.setY(Math.max(aa7Var.d.b, (aa7Var.l0.top - gl.M(24.0f)) - aa7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (aa7Var.X.getHeight() + iArr[1]) - w97Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = aa7Var.d0;
                                float max2 = Math.max(aa7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + gl.M(24.0f);
                                aa7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                s97 s97Var2 = aa7Var.e0;
                                if (s97Var2 != null) {
                                    s97Var2.setY(Math.max(0.0f, (height2 - s97Var2.getMeasuredHeight()) - aa7Var.c0));
                                }
                            }
                        }
                    }
                    aa7Var.g0 = true;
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
                aa7 aa7Var = this.b;
                fl0.d(aa7Var.j0, aa7Var.F);
                ViewGroup viewGroup = aa7Var.Z;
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
