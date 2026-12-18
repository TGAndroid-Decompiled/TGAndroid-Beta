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
public final class ji7 extends FrameLayout {
    public final byte a;
    public final ui7 b;

    public ji7(ui7 ui7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ui7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        ui7 ui7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ki7 ki7Var = ui7Var.d0;
                ki7Var.e(canvas);
                ArrayList arrayList = ki7Var.J;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    p14 p14Var = (p14) y40.g(1, arrayList);
                    ImageReceiver imageReceiver = p14Var.r;
                    qy5 qy5Var = imageReceiver.j0;
                    if (qy5Var == null) {
                        qy5Var = imageReceiver.S;
                    }
                    if (qy5Var == null) {
                        qy5Var = imageReceiver.a0;
                    }
                    if (qy5Var != null) {
                        String str = p14Var.s;
                        if (str == null) {
                            TLRPC.Document document = qy5Var.i;
                            if (document != null) {
                                str = kj4.s("tgs", document);
                                p14Var.s = str;
                            } else {
                                str = kj4.s("tgs", qy5Var.f);
                                p14Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = py5.z().s(p14Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    ui7Var.a0.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!ki7Var.J.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (ui7Var.H > 0.0f && ui7Var.h != null) {
                    ui7Var.n.reset();
                    float width = getWidth() / ui7Var.e.getWidth();
                    ui7Var.n.postScale(width, width);
                    ui7Var.f.setLocalMatrix(ui7Var.n);
                    ui7Var.h.setAlpha((int) (ui7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ui7Var.h);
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
        li7 li7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ui7 ui7Var = this.b;
                if (!ui7Var.j0 || ui7Var.k0) {
                    ArrayList arrayList = ui7Var.Q;
                    qi7 qi7Var = ui7Var.N;
                    if (ui7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        ui7Var.b(iArr);
                        ui7Var.a0.setScaleX(ui7Var.Z.getScaleX());
                        ui7Var.a0.setScaleY(ui7Var.Z.getScaleY());
                        int[] iArr2 = ui7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = qi7Var.getMeasuredHeight() - ui7Var.a0.getHeight();
                        if (ui7Var.h0 != null) {
                            i5 = cm.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = cm.M(8.0f) + ui7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = cm.M(f);
                        ViewGroup viewGroup = ui7Var.c0;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (ui7Var.J.getMeasuredHeight() - cm.M(8.0f)) - ui7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (ui7Var.Z.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - ui7Var.Z.getHeight();
                        }
                        ui7Var.a0.setX(cm.M(6.0f) + (iArr[0] - (li7Var.getWidth() - ui7Var.a0.l())));
                        ui7Var.a0.setY(iArr[1]);
                        if (ui7Var.s0) {
                            iArr[0] = iArr[0] - (ui7Var.b0 - ui7Var.Z.l());
                        }
                        qi7Var.setX((cm.M(7.0f) + iArr[0]) - qi7Var.getMeasuredWidth());
                        if (ui7Var.j0) {
                            wz8.u(qi7Var.animate().translationY(((ui7Var.a0.getHeight() + iArr[1]) - qi7Var.getMeasuredHeight()) - qi7Var.getTop()), fe2.V, 250L);
                        } else {
                            qi7Var.setY((ui7Var.a0.getHeight() + iArr[1]) - qi7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = ui7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((cm.M(7.0f) + iArr[0]) - ui7Var.c0.getMeasuredWidth());
                            ViewGroup viewGroup3 = ui7Var.c0;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -cm.M(6.0f);
                            } else {
                                height = ui7Var.a0.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = ui7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(y40.d(6.0f, (ui7Var.a0.l() + iArr[0]) - ui7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = ui7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = ui7Var.g0;
                                float max = Math.max(ui7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                ui7Var.f0 = max;
                                frameLayout2.setY(max);
                                mi7 mi7Var = ui7Var.h0;
                                if (mi7Var != null) {
                                    mi7Var.setY(Math.max(ui7Var.d.b, (ui7Var.o0.top - cm.M(24.0f)) - ui7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (ui7Var.a0.getHeight() + iArr[1]) - qi7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = ui7Var.g0;
                                float max2 = Math.max(ui7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + cm.M(24.0f);
                                ui7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                mi7 mi7Var2 = ui7Var.h0;
                                if (mi7Var2 != null) {
                                    mi7Var2.setY(Math.max(0.0f, (height2 - mi7Var2.getMeasuredHeight()) - ui7Var.f0));
                                }
                            }
                        }
                    }
                    ui7Var.j0 = true;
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
                ui7 ui7Var = this.b;
                um0.d(ui7Var.m0, ui7Var.I);
                ViewGroup viewGroup = ui7Var.c0;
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
