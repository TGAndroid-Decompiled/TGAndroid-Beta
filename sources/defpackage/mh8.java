package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class mh8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final ix c;
    public final de0 d;
    private Path e;
    public final nh8 f;

    public mh8(nh8 nh8Var, Context context) {
        super(context);
        this.f = nh8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new yi((byte) 10));
        frameLayout.setClipToOutline(true);
        de0 de0Var = new de0(context);
        this.d = de0Var;
        frameLayout.addView(de0Var);
        frameLayout.setWillNotDraw(false);
        ix ixVar = new ix(context);
        this.c = ixVar;
        ixVar.setBackgroundColor(0);
        frameLayout.addView(ixVar, rwe.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        ixVar.addView(textureView, rwe.c(-1.0f, -1));
        addView(frameLayout, rwe.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        nh8 nh8Var = this.f;
        float[] fArr = nh8Var.m;
        hta htaVar = nh8Var.j;
        if (nh8Var.n && nh8Var.e != null && nh8Var.a != null) {
            nh8Var.i();
            float left = nh8Var.o - getLeft();
            float top = nh8Var.p - getTop();
            canvas.save();
            float f3 = nh8Var.O;
            float f4 = nh8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, nh8Var.s + left, nh8Var.t + top);
            float f6 = nh8Var.J;
            float f7 = nh8Var.A;
            canvas.translate((f6 * f7) + left, (nh8Var.K * f7) + top);
            ImageReceiver imageReceiver = nh8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = nh8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    nh8Var.B = f9;
                    if (f9 > 1.0f) {
                        nh8Var.B = 1.0f;
                    } else {
                        nh8Var.f();
                    }
                }
                nh8Var.g.setAlpha(nh8Var.B);
            }
            float f10 = nh8Var.u;
            float f11 = nh8Var.v;
            float f12 = nh8Var.w;
            float f13 = nh8Var.y;
            if (f12 == f13 && nh8Var.x == nh8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = nh8Var.z;
                f2 = 1.0f;
                float f15 = nh8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = nh8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!nh8Var.R) {
                ImageReceiver imageReceiver3 = nh8Var.f;
                if (imageReceiver3 != null) {
                    if (nh8Var.B != f2) {
                        if (imageReceiver3.y() != null || nh8Var.f.m() != null || nh8Var.g.y() != null || nh8Var.g.m() != null) {
                            invalidate();
                        }
                        nh8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = nh8Var.g;
                        ImageReceiver imageReceiver5 = nh8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        nh8Var.g.h(canvas, null);
                    } else {
                        nh8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        nh8Var.g.h(canvas, null);
                        if (nh8Var.g.y() != null || nh8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = nh8Var.s - nh8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(nh8Var.t - nh8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((nh8Var.J * f5 * nh8Var.A) + f10 + left);
                frameLayout.setTranslationY((nh8Var.K * f5 * nh8Var.A) + f11 + top);
            }
            if (nh8Var.i) {
                nh8Var.h.setAlpha(nh8Var.f.getAlpha());
                nh8Var.h.s0(nh8Var.f.z());
                ImageReceiver imageReceiver6 = nh8Var.h;
                ImageReceiver imageReceiver7 = nh8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                nh8Var.h.h(canvas, null);
                int[] z = nh8Var.f.z();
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
                RectF rectF = hl.P;
                ImageReceiver imageReceiver8 = nh8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), nh8Var.f.x());
                path = nh8Var.l;
                path.rewind();
                path2 = nh8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = nh8Var.l;
                canvas.clipPath(path3);
                if (nh8Var.k != null) {
                    ImageReceiver imageReceiver9 = nh8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    gta gtaVar = nh8Var.k;
                    mh8 mh8Var = nh8Var.d;
                    ImageReceiver imageReceiver10 = nh8Var.f;
                    gtaVar.c(canvas, mh8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    htaVar.i(fn2.o(-1, (int) (nh8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = nh8Var.f;
                    htaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) nh8Var.f.x());
                    htaVar.draw(canvas);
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
        lh8 lh8Var;
        nh8 nh8Var = this.f;
        float[] fArr = nh8Var.Q;
        if (nh8Var.C == null) {
            float f3 = nh8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                nh8Var.P = f4;
                if (f4 > 1.0f) {
                    nh8Var.P = 1.0f;
                } else {
                    nh8Var.f();
                }
            }
        }
        float interpolation = v43.f.getInterpolation(nh8Var.P) * nh8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (lh8Var = nh8Var.F) != null) {
            lh8Var.a(fArr);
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
        nh8Var.d(canvas, 1.0f - interpolation, nh8Var.o - getLeft(), nh8Var.p - getTop(), f, f2);
    }
}
