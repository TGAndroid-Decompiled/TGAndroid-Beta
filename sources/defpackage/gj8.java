package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class gj8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final ux c;
    public final af0 d;
    private Path e;
    public final hj8 f;

    public gj8(hj8 hj8Var, Context context) {
        super(context);
        this.f = hj8Var;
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
        frameLayout.addView(uxVar, sye.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        uxVar.addView(textureView, sye.c(-1.0f, -1));
        addView(frameLayout, sye.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        hj8 hj8Var = this.f;
        float[] fArr = hj8Var.m;
        eva evaVar = hj8Var.j;
        if (hj8Var.n && hj8Var.e != null && hj8Var.a != null) {
            hj8Var.i();
            float left = hj8Var.o - getLeft();
            float top = hj8Var.p - getTop();
            canvas.save();
            float f3 = hj8Var.O;
            float f4 = hj8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, hj8Var.s + left, hj8Var.t + top);
            float f6 = hj8Var.J;
            float f7 = hj8Var.A;
            canvas.translate((f6 * f7) + left, (hj8Var.K * f7) + top);
            ImageReceiver imageReceiver = hj8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = hj8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    hj8Var.B = f9;
                    if (f9 > 1.0f) {
                        hj8Var.B = 1.0f;
                    } else {
                        hj8Var.f();
                    }
                }
                hj8Var.g.setAlpha(hj8Var.B);
            }
            float f10 = hj8Var.u;
            float f11 = hj8Var.v;
            float f12 = hj8Var.w;
            float f13 = hj8Var.y;
            if (f12 == f13 && hj8Var.x == hj8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = hj8Var.z;
                f2 = 1.0f;
                float f15 = hj8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = hj8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!hj8Var.R) {
                ImageReceiver imageReceiver3 = hj8Var.f;
                if (imageReceiver3 != null) {
                    if (hj8Var.B != f2) {
                        if (imageReceiver3.y() != null || hj8Var.f.m() != null || hj8Var.g.y() != null || hj8Var.g.m() != null) {
                            invalidate();
                        }
                        hj8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = hj8Var.g;
                        ImageReceiver imageReceiver5 = hj8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        hj8Var.g.h(canvas, null);
                    } else {
                        hj8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        hj8Var.g.h(canvas, null);
                        if (hj8Var.g.y() != null || hj8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = hj8Var.s - hj8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(hj8Var.t - hj8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((hj8Var.J * f5 * hj8Var.A) + f10 + left);
                frameLayout.setTranslationY((hj8Var.K * f5 * hj8Var.A) + f11 + top);
            }
            if (hj8Var.i) {
                hj8Var.h.setAlpha(hj8Var.f.getAlpha());
                hj8Var.h.s0(hj8Var.f.z());
                ImageReceiver imageReceiver6 = hj8Var.h;
                ImageReceiver imageReceiver7 = hj8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                hj8Var.h.h(canvas, null);
                int[] z = hj8Var.f.z();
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
                ImageReceiver imageReceiver8 = hj8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), hj8Var.f.x());
                path = hj8Var.l;
                path.rewind();
                path2 = hj8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = hj8Var.l;
                canvas.clipPath(path3);
                if (hj8Var.k != null) {
                    ImageReceiver imageReceiver9 = hj8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    dva dvaVar = hj8Var.k;
                    gj8 gj8Var = hj8Var.d;
                    ImageReceiver imageReceiver10 = hj8Var.f;
                    dvaVar.c(canvas, gj8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    evaVar.i(lo2.o(-1, (int) (hj8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = hj8Var.f;
                    evaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) hj8Var.f.x());
                    evaVar.draw(canvas);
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
        fj8 fj8Var;
        hj8 hj8Var = this.f;
        float[] fArr = hj8Var.Q;
        if (hj8Var.C == null) {
            float f3 = hj8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                hj8Var.P = f4;
                if (f4 > 1.0f) {
                    hj8Var.P = 1.0f;
                } else {
                    hj8Var.f();
                }
            }
        }
        float interpolation = j63.f.getInterpolation(hj8Var.P) * hj8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (fj8Var = hj8Var.F) != null) {
            fj8Var.a(fArr);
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
        hj8Var.d(canvas, 1.0f - interpolation, hj8Var.o - getLeft(), hj8Var.p - getTop(), f, f2);
    }
}
