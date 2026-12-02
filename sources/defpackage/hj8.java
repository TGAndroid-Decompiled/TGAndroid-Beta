package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class hj8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final ux c;
    public final af0 d;
    private Path e;
    public final ij8 f;

    public hj8(ij8 ij8Var, Context context) {
        super(context);
        this.f = ij8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new fj((byte) 10));
        frameLayout.setClipToOutline(true);
        af0 af0Var = new af0(context);
        this.d = af0Var;
        frameLayout.addView(af0Var);
        frameLayout.setWillNotDraw(false);
        ux uxVar = new ux(context);
        this.c = uxVar;
        uxVar.setBackgroundColor(0);
        frameLayout.addView(uxVar, tye.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        uxVar.addView(textureView, tye.c(-1.0f, -1));
        addView(frameLayout, tye.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        ij8 ij8Var = this.f;
        float[] fArr = ij8Var.m;
        fva fvaVar = ij8Var.j;
        if (ij8Var.n && ij8Var.e != null && ij8Var.a != null) {
            ij8Var.i();
            float left = ij8Var.o - getLeft();
            float top = ij8Var.p - getTop();
            canvas.save();
            float f3 = ij8Var.O;
            float f4 = ij8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, ij8Var.s + left, ij8Var.t + top);
            float f6 = ij8Var.J;
            float f7 = ij8Var.A;
            canvas.translate((f6 * f7) + left, (ij8Var.K * f7) + top);
            ImageReceiver imageReceiver = ij8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = ij8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    ij8Var.B = f9;
                    if (f9 > 1.0f) {
                        ij8Var.B = 1.0f;
                    } else {
                        ij8Var.f();
                    }
                }
                ij8Var.g.setAlpha(ij8Var.B);
            }
            float f10 = ij8Var.u;
            float f11 = ij8Var.v;
            float f12 = ij8Var.w;
            float f13 = ij8Var.y;
            if (f12 == f13 && ij8Var.x == ij8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = ij8Var.z;
                f2 = 1.0f;
                float f15 = ij8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = ij8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!ij8Var.R) {
                ImageReceiver imageReceiver3 = ij8Var.f;
                if (imageReceiver3 != null) {
                    if (ij8Var.B != f2) {
                        if (imageReceiver3.y() != null || ij8Var.f.m() != null || ij8Var.g.y() != null || ij8Var.g.m() != null) {
                            invalidate();
                        }
                        ij8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = ij8Var.g;
                        ImageReceiver imageReceiver5 = ij8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        ij8Var.g.h(canvas, null);
                    } else {
                        ij8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        ij8Var.g.h(canvas, null);
                        if (ij8Var.g.y() != null || ij8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = ij8Var.s - ij8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(ij8Var.t - ij8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((ij8Var.J * f5 * ij8Var.A) + f10 + left);
                frameLayout.setTranslationY((ij8Var.K * f5 * ij8Var.A) + f11 + top);
            }
            if (ij8Var.i) {
                ij8Var.h.setAlpha(ij8Var.f.getAlpha());
                ij8Var.h.s0(ij8Var.f.z());
                ImageReceiver imageReceiver6 = ij8Var.h;
                ImageReceiver imageReceiver7 = ij8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                ij8Var.h.h(canvas, null);
                int[] z = ij8Var.f.z();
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
                RectF rectF = ol.P;
                ImageReceiver imageReceiver8 = ij8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), ij8Var.f.x());
                path = ij8Var.l;
                path.rewind();
                path2 = ij8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = ij8Var.l;
                canvas.clipPath(path3);
                if (ij8Var.k != null) {
                    ImageReceiver imageReceiver9 = ij8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    eva evaVar = ij8Var.k;
                    hj8 hj8Var = ij8Var.d;
                    ImageReceiver imageReceiver10 = ij8Var.f;
                    evaVar.c(canvas, hj8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    fvaVar.i(lo2.o(-1, (int) (ij8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = ij8Var.f;
                    fvaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) ij8Var.f.x());
                    fvaVar.draw(canvas);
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
        gj8 gj8Var;
        ij8 ij8Var = this.f;
        float[] fArr = ij8Var.Q;
        if (ij8Var.C == null) {
            float f3 = ij8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                ij8Var.P = f4;
                if (f4 > 1.0f) {
                    ij8Var.P = 1.0f;
                } else {
                    ij8Var.f();
                }
            }
        }
        float interpolation = j63.f.getInterpolation(ij8Var.P) * ij8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (gj8Var = ij8Var.F) != null) {
            gj8Var.a(fArr);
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
        ij8Var.d(canvas, 1.0f - interpolation, ij8Var.o - getLeft(), ij8Var.p - getTop(), f, f2);
    }
}
