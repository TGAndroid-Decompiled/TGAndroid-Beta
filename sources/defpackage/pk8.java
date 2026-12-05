package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class pk8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final vx c;
    public final bf0 d;
    private Path e;
    public final qk8 f;

    public pk8(qk8 qk8Var, Context context) {
        super(context);
        this.f = qk8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new gj((byte) 10));
        frameLayout.setClipToOutline(true);
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        frameLayout.addView(bf0Var);
        frameLayout.setWillNotDraw(false);
        vx vxVar = new vx(context);
        this.c = vxVar;
        vxVar.setBackgroundColor(0);
        frameLayout.addView(vxVar, j0f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        vxVar.addView(textureView, j0f.c(-1.0f, -1));
        addView(frameLayout, j0f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        qk8 qk8Var = this.f;
        float[] fArr = qk8Var.m;
        swa swaVar = qk8Var.j;
        if (qk8Var.n && qk8Var.e != null && qk8Var.a != null) {
            qk8Var.i();
            float left = qk8Var.o - getLeft();
            float top = qk8Var.p - getTop();
            canvas.save();
            float f3 = qk8Var.O;
            float f4 = qk8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, qk8Var.s + left, qk8Var.t + top);
            float f6 = qk8Var.J;
            float f7 = qk8Var.A;
            canvas.translate((f6 * f7) + left, (qk8Var.K * f7) + top);
            ImageReceiver imageReceiver = qk8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = qk8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    qk8Var.B = f9;
                    if (f9 > 1.0f) {
                        qk8Var.B = 1.0f;
                    } else {
                        qk8Var.f();
                    }
                }
                qk8Var.g.setAlpha(qk8Var.B);
            }
            float f10 = qk8Var.u;
            float f11 = qk8Var.v;
            float f12 = qk8Var.w;
            float f13 = qk8Var.y;
            if (f12 == f13 && qk8Var.x == qk8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = qk8Var.z;
                f2 = 1.0f;
                float f15 = qk8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = qk8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!qk8Var.R) {
                ImageReceiver imageReceiver3 = qk8Var.f;
                if (imageReceiver3 != null) {
                    if (qk8Var.B != f2) {
                        if (imageReceiver3.y() != null || qk8Var.f.m() != null || qk8Var.g.y() != null || qk8Var.g.m() != null) {
                            invalidate();
                        }
                        qk8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = qk8Var.g;
                        ImageReceiver imageReceiver5 = qk8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        qk8Var.g.h(canvas, null);
                    } else {
                        qk8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        qk8Var.g.h(canvas, null);
                        if (qk8Var.g.y() != null || qk8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = qk8Var.s - qk8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(qk8Var.t - qk8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((qk8Var.J * f5 * qk8Var.A) + f10 + left);
                frameLayout.setTranslationY((qk8Var.K * f5 * qk8Var.A) + f11 + top);
            }
            if (qk8Var.i) {
                qk8Var.h.setAlpha(qk8Var.f.getAlpha());
                qk8Var.h.s0(qk8Var.f.z());
                ImageReceiver imageReceiver6 = qk8Var.h;
                ImageReceiver imageReceiver7 = qk8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                qk8Var.h.h(canvas, null);
                int[] z = qk8Var.f.z();
                float f19 = z[0];
                fArr[1] = f19;
                fArr[0] = f19;
                float f20 = z[1];
                fArr[3] = f20;
                fArr[2] = f20;
                float f21 = z[2];
                fArr[5] = f21;
                fArr[4] = f21;
                float f22 = z[3];
                fArr[7] = f22;
                fArr[6] = f22;
                RectF rectF = pl.P;
                ImageReceiver imageReceiver8 = qk8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), qk8Var.f.x());
                path = qk8Var.l;
                path.rewind();
                path2 = qk8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = qk8Var.l;
                canvas.clipPath(path3);
                if (qk8Var.k != null) {
                    ImageReceiver imageReceiver9 = qk8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    rwa rwaVar = qk8Var.k;
                    pk8 pk8Var = qk8Var.d;
                    ImageReceiver imageReceiver10 = qk8Var.f;
                    rwaVar.c(canvas, pk8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    swaVar.i(mo2.o(-1, (int) (qk8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = qk8Var.f;
                    swaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) qk8Var.f.x());
                    swaVar.draw(canvas);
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
        ok8 ok8Var;
        qk8 qk8Var = this.f;
        float[] fArr = qk8Var.Q;
        if (qk8Var.C == null) {
            float f3 = qk8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                qk8Var.P = f4;
                if (f4 > 1.0f) {
                    qk8Var.P = 1.0f;
                } else {
                    qk8Var.f();
                }
            }
        }
        float interpolation = j63.f.getInterpolation(qk8Var.P) * qk8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (ok8Var = qk8Var.F) != null) {
            ok8Var.b(fArr);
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
        qk8Var.d(canvas, 1.0f - interpolation, qk8Var.o - getLeft(), qk8Var.p - getTop(), f, f2);
    }
}
