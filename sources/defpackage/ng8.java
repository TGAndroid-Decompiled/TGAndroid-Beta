package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ng8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final jy c;
    public final df0 d;
    private Path e;
    public final og8 f;

    public ng8(og8 og8Var, Context context) {
        super(context);
        this.f = og8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new yj((byte) 10));
        frameLayout.setClipToOutline(true);
        df0 df0Var = new df0(context);
        this.d = df0Var;
        frameLayout.addView(df0Var);
        frameLayout.setWillNotDraw(false);
        jy jyVar = new jy(context);
        this.c = jyVar;
        jyVar.setBackgroundColor(0);
        frameLayout.addView(jyVar, dve.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        jyVar.addView(textureView, dve.c(-1.0f, -1));
        addView(frameLayout, dve.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        og8 og8Var = this.f;
        float[] fArr = og8Var.m;
        isa isaVar = og8Var.j;
        if (og8Var.n && og8Var.e != null && og8Var.a != null) {
            og8Var.i();
            float left = og8Var.o - getLeft();
            float top = og8Var.p - getTop();
            canvas.save();
            float f3 = og8Var.O;
            float f4 = og8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, og8Var.s + left, og8Var.t + top);
            float f6 = og8Var.J;
            float f7 = og8Var.A;
            canvas.translate((f6 * f7) + left, (og8Var.K * f7) + top);
            ImageReceiver imageReceiver = og8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = og8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    og8Var.B = f9;
                    if (f9 > 1.0f) {
                        og8Var.B = 1.0f;
                    } else {
                        og8Var.f();
                    }
                }
                og8Var.g.setAlpha(og8Var.B);
            }
            float f10 = og8Var.u;
            float f11 = og8Var.v;
            float f12 = og8Var.w;
            float f13 = og8Var.y;
            if (f12 == f13 && og8Var.x == og8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = og8Var.z;
                f2 = 1.0f;
                float f15 = og8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = og8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!og8Var.R) {
                ImageReceiver imageReceiver3 = og8Var.f;
                if (imageReceiver3 != null) {
                    if (og8Var.B != f2) {
                        if (imageReceiver3.y() != null || og8Var.f.m() != null || og8Var.g.y() != null || og8Var.g.m() != null) {
                            invalidate();
                        }
                        og8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = og8Var.g;
                        ImageReceiver imageReceiver5 = og8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        og8Var.g.h(canvas, null);
                    } else {
                        og8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        og8Var.g.h(canvas, null);
                        if (og8Var.g.y() != null || og8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = og8Var.s - og8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(og8Var.t - og8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((og8Var.J * f5 * og8Var.A) + f10 + left);
                frameLayout.setTranslationY((og8Var.K * f5 * og8Var.A) + f11 + top);
            }
            if (og8Var.i) {
                og8Var.h.setAlpha(og8Var.f.getAlpha());
                og8Var.h.s0(og8Var.f.z());
                ImageReceiver imageReceiver6 = og8Var.h;
                ImageReceiver imageReceiver7 = og8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                og8Var.h.h(canvas, null);
                int[] z = og8Var.f.z();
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
                RectF rectF = hm.P;
                ImageReceiver imageReceiver8 = og8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), og8Var.f.x());
                path = og8Var.l;
                path.rewind();
                path2 = og8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = og8Var.l;
                canvas.clipPath(path3);
                if (og8Var.k != null) {
                    ImageReceiver imageReceiver9 = og8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    hsa hsaVar = og8Var.k;
                    ng8 ng8Var = og8Var.d;
                    ImageReceiver imageReceiver10 = og8Var.f;
                    hsaVar.c(canvas, ng8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    isaVar.h(co2.p(-1, (int) (og8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = og8Var.f;
                    isaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) og8Var.f.x());
                    isaVar.draw(canvas);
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
        mg8 mg8Var;
        og8 og8Var = this.f;
        float[] fArr = og8Var.Q;
        if (og8Var.C == null) {
            float f3 = og8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                og8Var.P = f4;
                if (f4 > 1.0f) {
                    og8Var.P = 1.0f;
                } else {
                    og8Var.f();
                }
            }
        }
        float interpolation = r53.f.getInterpolation(og8Var.P) * og8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (mg8Var = og8Var.F) != null) {
            mg8Var.a(fArr);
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
        og8Var.d(canvas, 1.0f - interpolation, og8Var.o - getLeft(), og8Var.p - getTop(), f, f2);
    }
}
