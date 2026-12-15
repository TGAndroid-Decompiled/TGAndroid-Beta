package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class tm8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final gy c;
    public final mf0 d;
    private Path e;
    public final um8 f;

    public tm8(um8 um8Var, Context context) {
        super(context);
        this.f = um8Var;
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
        frameLayout.addView(gyVar, x2f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        gyVar.addView(textureView, x2f.c(-1.0f, -1));
        addView(frameLayout, x2f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        um8 um8Var = this.f;
        float[] fArr = um8Var.m;
        zya zyaVar = um8Var.j;
        if (um8Var.n && um8Var.e != null && um8Var.a != null) {
            um8Var.i();
            float left = um8Var.o - getLeft();
            float top = um8Var.p - getTop();
            canvas.save();
            float f3 = um8Var.O;
            float f4 = um8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, um8Var.s + left, um8Var.t + top);
            float f6 = um8Var.J;
            float f7 = um8Var.A;
            canvas.translate((f6 * f7) + left, (um8Var.K * f7) + top);
            ImageReceiver imageReceiver = um8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = um8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    um8Var.B = f9;
                    if (f9 > 1.0f) {
                        um8Var.B = 1.0f;
                    } else {
                        um8Var.f();
                    }
                }
                um8Var.g.setAlpha(um8Var.B);
            }
            float f10 = um8Var.u;
            float f11 = um8Var.v;
            float f12 = um8Var.w;
            float f13 = um8Var.y;
            if (f12 == f13 && um8Var.x == um8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = um8Var.z;
                f2 = 1.0f;
                float f15 = um8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = um8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!um8Var.R) {
                ImageReceiver imageReceiver3 = um8Var.f;
                if (imageReceiver3 != null) {
                    if (um8Var.B != f2) {
                        if (imageReceiver3.y() != null || um8Var.f.m() != null || um8Var.g.y() != null || um8Var.g.m() != null) {
                            invalidate();
                        }
                        um8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = um8Var.g;
                        ImageReceiver imageReceiver5 = um8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        um8Var.g.h(canvas, null);
                    } else {
                        um8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        um8Var.g.h(canvas, null);
                        if (um8Var.g.y() != null || um8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = um8Var.s - um8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(um8Var.t - um8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((um8Var.J * f5 * um8Var.A) + f10 + left);
                frameLayout.setTranslationY((um8Var.K * f5 * um8Var.A) + f11 + top);
            }
            if (um8Var.i) {
                um8Var.h.setAlpha(um8Var.f.getAlpha());
                um8Var.h.s0(um8Var.f.z());
                ImageReceiver imageReceiver6 = um8Var.h;
                ImageReceiver imageReceiver7 = um8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                um8Var.h.h(canvas, null);
                int[] z = um8Var.f.z();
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
                ImageReceiver imageReceiver8 = um8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), um8Var.f.x());
                path = um8Var.l;
                path.rewind();
                path2 = um8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = um8Var.l;
                canvas.clipPath(path3);
                if (um8Var.k != null) {
                    ImageReceiver imageReceiver9 = um8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    yya yyaVar = um8Var.k;
                    tm8 tm8Var = um8Var.d;
                    ImageReceiver imageReceiver10 = um8Var.f;
                    yyaVar.c(canvas, tm8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    zyaVar.h(hp2.o(-1, (int) (um8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = um8Var.f;
                    zyaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) um8Var.f.x());
                    zyaVar.draw(canvas);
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
        sm8 sm8Var;
        um8 um8Var = this.f;
        float[] fArr = um8Var.Q;
        if (um8Var.C == null) {
            float f3 = um8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                um8Var.P = f4;
                if (f4 > 1.0f) {
                    um8Var.P = 1.0f;
                } else {
                    um8Var.f();
                }
            }
        }
        float interpolation = f73.f.getInterpolation(um8Var.P) * um8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (sm8Var = um8Var.F) != null) {
            sm8Var.b(fArr);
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
        um8Var.d(canvas, 1.0f - interpolation, um8Var.o - getLeft(), um8Var.p - getTop(), f, f2);
    }
}
