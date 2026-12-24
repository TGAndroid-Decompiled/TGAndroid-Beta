package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class po8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final gy c;
    public final mf0 d;
    private Path e;
    public final qo8 f;

    public po8(qo8 qo8Var, Context context) {
        super(context);
        this.f = qo8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new sj((byte) 10));
        frameLayout.setClipToOutline(true);
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        frameLayout.addView(mf0Var);
        frameLayout.setWillNotDraw(false);
        gy gyVar = new gy(context);
        this.c = gyVar;
        gyVar.setBackgroundColor(0);
        frameLayout.addView(gyVar, o6f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        gyVar.addView(textureView, o6f.c(-1.0f, -1));
        addView(frameLayout, o6f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        qo8 qo8Var = this.f;
        float[] fArr = qo8Var.m;
        d1b d1bVar = qo8Var.j;
        if (qo8Var.n && qo8Var.e != null && qo8Var.a != null) {
            qo8Var.i();
            float left = qo8Var.o - getLeft();
            float top = qo8Var.p - getTop();
            canvas.save();
            float f3 = qo8Var.O;
            float f4 = qo8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, qo8Var.s + left, qo8Var.t + top);
            float f6 = qo8Var.J;
            float f7 = qo8Var.A;
            canvas.translate((f6 * f7) + left, (qo8Var.K * f7) + top);
            ImageReceiver imageReceiver = qo8Var.g;
            if (imageReceiver != null && imageReceiver.D()) {
                float f8 = qo8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    qo8Var.B = f9;
                    if (f9 > 1.0f) {
                        qo8Var.B = 1.0f;
                    } else {
                        qo8Var.f();
                    }
                }
                qo8Var.g.setAlpha(qo8Var.B);
            }
            float f10 = qo8Var.u;
            float f11 = qo8Var.v;
            float f12 = qo8Var.w;
            float f13 = qo8Var.y;
            if (f12 == f13 && qo8Var.x == qo8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = qo8Var.z;
                f2 = 1.0f;
                float f15 = qo8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = qo8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.g0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!qo8Var.R) {
                ImageReceiver imageReceiver3 = qo8Var.f;
                if (imageReceiver3 != null) {
                    if (qo8Var.B != f2) {
                        if (imageReceiver3.x() != null || qo8Var.f.l() != null || qo8Var.g.x() != null || qo8Var.g.l() != null) {
                            invalidate();
                        }
                        qo8Var.f.g(canvas);
                        ImageReceiver imageReceiver4 = qo8Var.g;
                        ImageReceiver imageReceiver5 = qo8Var.f;
                        imageReceiver4.g0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        qo8Var.g.g(canvas);
                    } else {
                        qo8Var.g.g0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        qo8Var.g.g(canvas);
                        if (qo8Var.g.x() != null || qo8Var.g.l() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = qo8Var.s - qo8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(qo8Var.t - qo8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((qo8Var.J * f5 * qo8Var.A) + f10 + left);
                frameLayout.setTranslationY((qo8Var.K * f5 * qo8Var.A) + f11 + top);
            }
            if (qo8Var.i) {
                qo8Var.h.setAlpha(qo8Var.f.getAlpha());
                qo8Var.h.q0(qo8Var.f.y());
                ImageReceiver imageReceiver6 = qo8Var.h;
                ImageReceiver imageReceiver7 = qo8Var.f;
                imageReceiver6.g0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                qo8Var.h.g(canvas);
                int[] y = qo8Var.f.y();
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
                RectF rectF = bm.P;
                ImageReceiver imageReceiver8 = qo8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.v(), qo8Var.f.w());
                path = qo8Var.l;
                path.rewind();
                path2 = qo8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = qo8Var.l;
                canvas.clipPath(path3);
                if (qo8Var.k != null) {
                    ImageReceiver imageReceiver9 = qo8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    c1b c1bVar = qo8Var.k;
                    po8 po8Var = qo8Var.d;
                    ImageReceiver imageReceiver10 = qo8Var.f;
                    c1bVar.c(canvas, po8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    d1bVar.h(fp2.p(-1, (int) (qo8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = qo8Var.f;
                    d1bVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.v(), (int) qo8Var.f.w());
                    d1bVar.draw(canvas);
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
        oo8 oo8Var;
        qo8 qo8Var = this.f;
        float[] fArr = qo8Var.Q;
        if (qo8Var.C == null) {
            float f3 = qo8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                qo8Var.P = f4;
                if (f4 > 1.0f) {
                    qo8Var.P = 1.0f;
                } else {
                    qo8Var.f();
                }
            }
        }
        float interpolation = a73.f.getInterpolation(qo8Var.P) * qo8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (oo8Var = qo8Var.F) != null) {
            oo8Var.b(fArr);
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
        qo8Var.d(canvas, 1.0f - interpolation, qo8Var.o - getLeft(), qo8Var.p - getTop(), f, f2);
    }
}
