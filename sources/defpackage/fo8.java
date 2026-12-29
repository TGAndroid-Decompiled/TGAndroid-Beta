package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class fo8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final ry c;
    public final cg0 d;
    private Path e;
    public final go8 f;

    public fo8(go8 go8Var, Context context) {
        super(context);
        this.f = go8Var;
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
        frameLayout.addView(ryVar, euh.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        ryVar.addView(textureView, euh.c(-1.0f, -1));
        addView(frameLayout, euh.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        go8 go8Var = this.f;
        float[] fArr = go8Var.m;
        kza kzaVar = go8Var.j;
        if (go8Var.n && go8Var.e != null && go8Var.a != null) {
            go8Var.i();
            float left = go8Var.o - getLeft();
            float top = go8Var.p - getTop();
            canvas.save();
            float f3 = go8Var.O;
            float f4 = go8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, go8Var.s + left, go8Var.t + top);
            float f6 = go8Var.J;
            float f7 = go8Var.A;
            canvas.translate((f6 * f7) + left, (go8Var.K * f7) + top);
            ImageReceiver imageReceiver = go8Var.g;
            if (imageReceiver != null && imageReceiver.D()) {
                float f8 = go8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    go8Var.B = f9;
                    if (f9 > 1.0f) {
                        go8Var.B = 1.0f;
                    } else {
                        go8Var.f();
                    }
                }
                go8Var.g.setAlpha(go8Var.B);
            }
            float f10 = go8Var.u;
            float f11 = go8Var.v;
            float f12 = go8Var.w;
            float f13 = go8Var.y;
            if (f12 == f13 && go8Var.x == go8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = go8Var.z;
                f2 = 1.0f;
                float f15 = go8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = go8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.g0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!go8Var.R) {
                ImageReceiver imageReceiver3 = go8Var.f;
                if (imageReceiver3 != null) {
                    if (go8Var.B != f2) {
                        if (imageReceiver3.x() != null || go8Var.f.l() != null || go8Var.g.x() != null || go8Var.g.l() != null) {
                            invalidate();
                        }
                        go8Var.f.g(canvas);
                        ImageReceiver imageReceiver4 = go8Var.g;
                        ImageReceiver imageReceiver5 = go8Var.f;
                        imageReceiver4.g0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                        go8Var.g.g(canvas);
                    } else {
                        go8Var.g.g0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                        go8Var.g.g(canvas);
                        if (go8Var.g.x() != null || go8Var.g.l() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = go8Var.s - go8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(go8Var.t - go8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((go8Var.J * f5 * go8Var.A) + f10 + left);
                frameLayout.setTranslationY((go8Var.K * f5 * go8Var.A) + f11 + top);
            }
            if (go8Var.i) {
                go8Var.h.setAlpha(go8Var.f.getAlpha());
                go8Var.h.q0(go8Var.f.y());
                ImageReceiver imageReceiver6 = go8Var.h;
                ImageReceiver imageReceiver7 = go8Var.f;
                imageReceiver6.g0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
                go8Var.h.g(canvas);
                int[] y = go8Var.f.y();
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
                ImageReceiver imageReceiver8 = go8Var.f;
                rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), go8Var.f.w());
                path = go8Var.l;
                path.rewind();
                path2 = go8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = go8Var.l;
                canvas.clipPath(path3);
                if (go8Var.k != null) {
                    ImageReceiver imageReceiver9 = go8Var.f;
                    canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                    jza jzaVar = go8Var.k;
                    fo8 fo8Var = go8Var.d;
                    ImageReceiver imageReceiver10 = go8Var.f;
                    jzaVar.c(canvas, fo8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
                } else {
                    kzaVar.h(so2.p(-1, (int) (go8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = go8Var.f;
                    kzaVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) go8Var.f.w());
                    kzaVar.draw(canvas);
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
        eo8 eo8Var;
        go8 go8Var = this.f;
        float[] fArr = go8Var.Q;
        if (go8Var.C == null) {
            float f3 = go8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                go8Var.P = f4;
                if (f4 > 1.0f) {
                    go8Var.P = 1.0f;
                } else {
                    go8Var.f();
                }
            }
        }
        float interpolation = i63.f.getInterpolation(go8Var.P) * go8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (eo8Var = go8Var.F) != null) {
            eo8Var.b(fArr);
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
        go8Var.d(canvas, 1.0f - interpolation, go8Var.o - getLeft(), go8Var.p - getTop(), f, f2);
    }
}
