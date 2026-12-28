package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class nm8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final ry c;
    public final cg0 d;
    private Path e;
    public final om8 f;

    public nm8(om8 om8Var, Context context) {
        super(context);
        this.f = om8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new hk((byte) 9));
        frameLayout.setClipToOutline(true);
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        frameLayout.addView(cg0Var);
        frameLayout.setWillNotDraw(false);
        ry ryVar = new ry(context);
        this.c = ryVar;
        ryVar.setBackgroundColor(0);
        frameLayout.addView(ryVar, nqh.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        ryVar.addView(textureView, nqh.c(-1.0f, -1));
        addView(frameLayout, nqh.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        om8 om8Var = this.f;
        float[] fArr = om8Var.m;
        pxa pxaVar = om8Var.j;
        if (om8Var.n && om8Var.e != null && om8Var.a != null) {
            om8Var.i();
            float left = om8Var.o - getLeft();
            float top = om8Var.p - getTop();
            canvas.save();
            float f3 = om8Var.O;
            float f4 = om8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, om8Var.s + left, om8Var.t + top);
            float f6 = om8Var.J;
            float f7 = om8Var.A;
            canvas.translate((f6 * f7) + left, (om8Var.K * f7) + top);
            ImageReceiver imageReceiver = om8Var.g;
            if (imageReceiver != null && imageReceiver.D()) {
                float f8 = om8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    om8Var.B = f9;
                    if (f9 > 1.0f) {
                        om8Var.B = 1.0f;
                    } else {
                        om8Var.f();
                    }
                }
                om8Var.g.setAlpha(om8Var.B);
            }
            float f10 = om8Var.u;
            float f11 = om8Var.v;
            float f12 = om8Var.w;
            float f13 = om8Var.y;
            if (f12 == f13 && om8Var.x == om8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = om8Var.z;
                f2 = 1.0f;
                float f15 = om8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = om8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.g0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!om8Var.R) {
                ImageReceiver imageReceiver3 = om8Var.f;
                if (imageReceiver3 != null) {
                    if (om8Var.B != f2) {
                        if (imageReceiver3.x() != null || om8Var.f.l() != null || om8Var.g.x() != null || om8Var.g.l() != null) {
                            invalidate();
                        }
                        om8Var.f.g(canvas);
                        ImageReceiver imageReceiver4 = om8Var.g;
                        ImageReceiver imageReceiver5 = om8Var.f;
                        imageReceiver4.g0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                        om8Var.g.g(canvas);
                    } else {
                        om8Var.g.g0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                        om8Var.g.g(canvas);
                        if (om8Var.g.x() != null || om8Var.g.l() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = om8Var.s - om8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(om8Var.t - om8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((om8Var.J * f5 * om8Var.A) + f10 + left);
                frameLayout.setTranslationY((om8Var.K * f5 * om8Var.A) + f11 + top);
            }
            if (om8Var.i) {
                om8Var.h.setAlpha(om8Var.f.getAlpha());
                om8Var.h.q0(om8Var.f.y());
                ImageReceiver imageReceiver6 = om8Var.h;
                ImageReceiver imageReceiver7 = om8Var.f;
                imageReceiver6.g0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
                om8Var.h.g(canvas);
                int[] y = om8Var.f.y();
                float f19 = y[0];
                fArr[1] = f19;
                fArr[0] = f19;
                float f20 = y[1];
                fArr[3] = f20;
                fArr[2] = f20;
                float f21 = y[2];
                fArr[5] = f21;
                fArr[4] = f21;
                float f22 = y[3];
                fArr[7] = f22;
                fArr[6] = f22;
                RectF rectF = nm.P;
                ImageReceiver imageReceiver8 = om8Var.f;
                rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), om8Var.f.w());
                path = om8Var.l;
                path.rewind();
                path2 = om8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = om8Var.l;
                canvas.clipPath(path3);
                if (om8Var.k != null) {
                    ImageReceiver imageReceiver9 = om8Var.f;
                    canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                    oxa oxaVar = om8Var.k;
                    nm8 nm8Var = om8Var.d;
                    ImageReceiver imageReceiver10 = om8Var.f;
                    oxaVar.c(canvas, nm8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
                } else {
                    pxaVar.h(ro2.p(-1, (int) (om8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = om8Var.f;
                    pxaVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) om8Var.f.w());
                    pxaVar.draw(canvas);
                }
                canvas.restore();
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        mm8 mm8Var;
        om8 om8Var = this.f;
        float[] fArr = om8Var.Q;
        if (om8Var.C == null) {
            float f3 = om8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                om8Var.P = f4;
                if (f4 > 1.0f) {
                    om8Var.P = 1.0f;
                } else {
                    om8Var.f();
                }
            }
        }
        float interpolation = h63.f.getInterpolation(om8Var.P) * om8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (mm8Var = om8Var.F) != null) {
            mm8Var.b(fArr);
            canvas.save();
            float f5 = 1.0f - interpolation;
            float f6 = fArr[0] * f5;
            float measuredHeight2 = (fArr[1] * f5) + (getMeasuredHeight() * interpolation);
            canvas.clipRect(0.0f, f6, getMeasuredWidth(), measuredHeight2);
            a(canvas);
            super.dispatchDraw(canvas);
            canvas.restore();
            f2 = measuredHeight2;
            f = f6;
        } else {
            a(canvas);
            super.dispatchDraw(canvas);
            f = 0.0f;
            f2 = measuredHeight;
        }
        om8Var.d(canvas, 1.0f - interpolation, om8Var.o - getLeft(), om8Var.p - getTop(), f, f2);
    }
}
