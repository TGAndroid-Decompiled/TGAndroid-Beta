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
public final class ia7 extends FrameLayout {
    public final byte a;
    public final ta7 b;

    public ia7(ta7 ta7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ta7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ja7 ja7Var = ta7Var.a0;
                ja7Var.e(canvas);
                ArrayList arrayList = ja7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    vx3 vx3Var = (vx3) z00.g(1, arrayList);
                    ImageReceiver imageReceiver = vx3Var.r;
                    dr5 dr5Var = imageReceiver.g0;
                    if (dr5Var == null) {
                        dr5Var = imageReceiver.P;
                    }
                    if (dr5Var == null) {
                        dr5Var = imageReceiver.X;
                    }
                    if (dr5Var != null) {
                        String str = vx3Var.s;
                        if (str == null) {
                            TLRPC.Document document = dr5Var.i;
                            if (document != null) {
                                str = qe4.s("tgs", document);
                                vx3Var.s = str;
                            } else {
                                str = qe4.s("tgs", dr5Var.f);
                                vx3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = cr5.z().s(vx3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    ta7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!ja7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (ta7Var.E > 0.0f && ta7Var.h != null) {
                    ta7Var.n.reset();
                    float width = getWidth() / ta7Var.e.getWidth();
                    ta7Var.n.postScale(width, width);
                    ta7Var.f.setLocalMatrix(ta7Var.n);
                    ta7Var.h.setAlpha((int) (ta7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ta7Var.h);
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
        ka7 ka7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ta7 ta7Var = this.b;
                if (!ta7Var.g0 || ta7Var.h0) {
                    ArrayList arrayList = ta7Var.N;
                    pa7 pa7Var = ta7Var.K;
                    if (ta7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        ta7Var.b(iArr);
                        ta7Var.X.setScaleX(ta7Var.W.getScaleX());
                        ta7Var.X.setScaleY(ta7Var.W.getScaleY());
                        int[] iArr2 = ta7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = pa7Var.getMeasuredHeight() - ta7Var.X.getHeight();
                        if (ta7Var.e0 != null) {
                            i5 = ol.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = ol.M(8.0f) + ta7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = ol.M(f);
                        ViewGroup viewGroup = ta7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (ta7Var.G.getMeasuredHeight() - ol.M(8.0f)) - ta7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (ta7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - ta7Var.W.getHeight();
                        }
                        ta7Var.X.setX(ol.M(6.0f) + (iArr[0] - (ka7Var.getWidth() - ta7Var.X.l())));
                        ta7Var.X.setY(iArr[1]);
                        if (ta7Var.p0) {
                            iArr[0] = iArr[0] - (ta7Var.Y - ta7Var.W.l());
                        }
                        pa7Var.setX((ol.M(7.0f) + iArr[0]) - pa7Var.getMeasuredWidth());
                        if (ta7Var.g0) {
                            op8.t(pa7Var.animate().translationY(((ta7Var.X.getHeight() + iArr[1]) - pa7Var.getMeasuredHeight()) - pa7Var.getTop()), pc2.V, 250L);
                        } else {
                            pa7Var.setY((ta7Var.X.getHeight() + iArr[1]) - pa7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = ta7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((ol.M(7.0f) + iArr[0]) - ta7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = ta7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -ol.M(6.0f);
                            } else {
                                height = ta7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = ta7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(z00.d(6.0f, (ta7Var.X.l() + iArr[0]) - ta7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = ta7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = ta7Var.d0;
                                float max = Math.max(ta7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                ta7Var.c0 = max;
                                frameLayout2.setY(max);
                                la7 la7Var = ta7Var.e0;
                                if (la7Var != null) {
                                    la7Var.setY(Math.max(ta7Var.d.b, (ta7Var.l0.top - ol.M(24.0f)) - ta7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (ta7Var.X.getHeight() + iArr[1]) - pa7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = ta7Var.d0;
                                float max2 = Math.max(ta7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + ol.M(24.0f);
                                ta7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                la7 la7Var2 = ta7Var.e0;
                                if (la7Var2 != null) {
                                    la7Var2.setY(Math.max(0.0f, (height2 - la7Var2.getMeasuredHeight()) - ta7Var.c0));
                                }
                            }
                        }
                    }
                    ta7Var.g0 = true;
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
                ta7 ta7Var = this.b;
                rl0.d(ta7Var.j0, ta7Var.F);
                ViewGroup viewGroup = ta7Var.Z;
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
