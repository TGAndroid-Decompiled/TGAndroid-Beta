package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class dm8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final gy c;
    public final lf0 d;
    private Path e;
    public final em8 f;

    public dm8(em8 em8Var, Context context) {
        super(context);
        this.f = em8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new sj((byte) 10));
        frameLayout.setClipToOutline(true);
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        frameLayout.addView(lf0Var);
        frameLayout.setWillNotDraw(false);
        gy gyVar = new gy(context);
        this.c = gyVar;
        gyVar.setBackgroundColor(0);
        frameLayout.addView(gyVar, k1f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        gyVar.addView(textureView, k1f.c(-1.0f, -1));
        addView(frameLayout, k1f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        em8 em8Var = this.f;
        float[] fArr = em8Var.m;
        wxa wxaVar = em8Var.j;
        if (em8Var.n && em8Var.e != null && em8Var.a != null) {
            em8Var.i();
            float left = em8Var.o - getLeft();
            float top = em8Var.p - getTop();
            canvas.save();
            float f3 = em8Var.O;
            float f4 = em8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, em8Var.s + left, em8Var.t + top);
            float f6 = em8Var.J;
            float f7 = em8Var.A;
            canvas.translate((f6 * f7) + left, (em8Var.K * f7) + top);
            ImageReceiver imageReceiver = em8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = em8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    em8Var.B = f9;
                    if (f9 > 1.0f) {
                        em8Var.B = 1.0f;
                    } else {
                        em8Var.f();
                    }
                }
                em8Var.g.setAlpha(em8Var.B);
            }
            float f10 = em8Var.u;
            float f11 = em8Var.v;
            float f12 = em8Var.w;
            float f13 = em8Var.y;
            if (f12 == f13 && em8Var.x == em8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = em8Var.z;
                f2 = 1.0f;
                float f15 = em8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = em8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!em8Var.R) {
                ImageReceiver imageReceiver3 = em8Var.f;
                if (imageReceiver3 != null) {
                    if (em8Var.B != f2) {
                        if (imageReceiver3.y() != null || em8Var.f.m() != null || em8Var.g.y() != null || em8Var.g.m() != null) {
                            invalidate();
                        }
                        em8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = em8Var.g;
                        ImageReceiver imageReceiver5 = em8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        em8Var.g.h(canvas, null);
                    } else {
                        em8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        em8Var.g.h(canvas, null);
                        if (em8Var.g.y() != null || em8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = em8Var.s - em8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(em8Var.t - em8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((em8Var.J * f5 * em8Var.A) + f10 + left);
                frameLayout.setTranslationY((em8Var.K * f5 * em8Var.A) + f11 + top);
            }
            if (em8Var.i) {
                em8Var.h.setAlpha(em8Var.f.getAlpha());
                em8Var.h.s0(em8Var.f.z());
                ImageReceiver imageReceiver6 = em8Var.h;
                ImageReceiver imageReceiver7 = em8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                em8Var.h.h(canvas, null);
                int[] z = em8Var.f.z();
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
                RectF rectF = bm.P;
                ImageReceiver imageReceiver8 = em8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), em8Var.f.x());
                path = em8Var.l;
                path.rewind();
                path2 = em8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = em8Var.l;
                canvas.clipPath(path3);
                if (em8Var.k != null) {
                    ImageReceiver imageReceiver9 = em8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    vxa vxaVar = em8Var.k;
                    dm8 dm8Var = em8Var.d;
                    ImageReceiver imageReceiver10 = em8Var.f;
                    vxaVar.c(canvas, dm8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    wxaVar.h(vo2.o(-1, (int) (em8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = em8Var.f;
                    wxaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) em8Var.f.x());
                    wxaVar.draw(canvas);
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
        cm8 cm8Var;
        em8 em8Var = this.f;
        float[] fArr = em8Var.Q;
        if (em8Var.C == null) {
            float f3 = em8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                em8Var.P = f4;
                if (f4 > 1.0f) {
                    em8Var.P = 1.0f;
                } else {
                    em8Var.f();
                }
            }
        }
        float interpolation = t63.f.getInterpolation(em8Var.P) * em8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (cm8Var = em8Var.F) != null) {
            cm8Var.b(fArr);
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
        em8Var.d(canvas, 1.0f - interpolation, em8Var.o - getLeft(), em8Var.p - getTop(), f, f2);
    }
}
