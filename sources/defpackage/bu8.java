package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class bu8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final iz c;
    public final yg0 d;
    private Path e;
    public final cu8 f;

    public bu8(cu8 cu8Var, Context context) {
        super(context);
        this.f = cu8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new tk((byte) 8));
        frameLayout.setClipToOutline(true);
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        frameLayout.addView(yg0Var);
        frameLayout.setWillNotDraw(false);
        iz izVar = new iz(context);
        this.c = izVar;
        izVar.setBackgroundColor(0);
        frameLayout.addView(izVar, eff.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        izVar.addView(textureView, eff.c(-1.0f, -1));
        addView(frameLayout, eff.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        cu8 cu8Var = this.f;
        float[] fArr = cu8Var.m;
        z7b z7bVar = cu8Var.j;
        if (cu8Var.n && cu8Var.e != null && cu8Var.a != null) {
            cu8Var.i();
            float left = cu8Var.o - getLeft();
            float top = cu8Var.p - getTop();
            canvas.save();
            float f3 = cu8Var.O;
            float f4 = cu8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, cu8Var.s + left, cu8Var.t + top);
            float f6 = cu8Var.J;
            float f7 = cu8Var.A;
            canvas.translate((f6 * f7) + left, (cu8Var.K * f7) + top);
            ImageReceiver imageReceiver = cu8Var.g;
            if (imageReceiver != null && imageReceiver.D()) {
                float f8 = cu8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    cu8Var.B = f9;
                    if (f9 > 1.0f) {
                        cu8Var.B = 1.0f;
                    } else {
                        cu8Var.f();
                    }
                }
                cu8Var.g.setAlpha(cu8Var.B);
            }
            float f10 = cu8Var.u;
            float f11 = cu8Var.v;
            float f12 = cu8Var.w;
            float f13 = cu8Var.y;
            if (f12 == f13 && cu8Var.x == cu8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = cu8Var.z;
                f2 = 1.0f;
                float f15 = cu8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = cu8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.h0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!cu8Var.R) {
                ImageReceiver imageReceiver3 = cu8Var.f;
                if (imageReceiver3 != null) {
                    if (cu8Var.B != f2) {
                        if (imageReceiver3.x() != null || cu8Var.f.l() != null || cu8Var.g.x() != null || cu8Var.g.l() != null) {
                            invalidate();
                        }
                        cu8Var.f.g(canvas);
                        ImageReceiver imageReceiver4 = cu8Var.g;
                        ImageReceiver imageReceiver5 = cu8Var.f;
                        imageReceiver4.h0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                        cu8Var.g.g(canvas);
                    } else {
                        cu8Var.g.h0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                        cu8Var.g.g(canvas);
                        if (cu8Var.g.x() != null || cu8Var.g.l() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = cu8Var.s - cu8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(cu8Var.t - cu8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((cu8Var.J * f5 * cu8Var.A) + f10 + left);
                frameLayout.setTranslationY((cu8Var.K * f5 * cu8Var.A) + f11 + top);
            }
            if (cu8Var.i) {
                cu8Var.h.setAlpha(cu8Var.f.getAlpha());
                cu8Var.h.r0(cu8Var.f.y());
                ImageReceiver imageReceiver6 = cu8Var.h;
                ImageReceiver imageReceiver7 = cu8Var.f;
                imageReceiver6.h0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
                cu8Var.h.g(canvas);
                int[] y = cu8Var.f.y();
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
                RectF rectF = cn.P;
                ImageReceiver imageReceiver8 = cu8Var.f;
                rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), cu8Var.f.w());
                path = cu8Var.l;
                path.rewind();
                path2 = cu8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = cu8Var.l;
                canvas.clipPath(path3);
                if (cu8Var.k != null) {
                    ImageReceiver imageReceiver9 = cu8Var.f;
                    canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                    y7b y7bVar = cu8Var.k;
                    bu8 bu8Var = cu8Var.d;
                    ImageReceiver imageReceiver10 = cu8Var.f;
                    y7bVar.c(canvas, bu8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
                } else {
                    z7bVar.h(mr2.p(-1, (int) (cu8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = cu8Var.f;
                    z7bVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) cu8Var.f.w());
                    z7bVar.draw(canvas);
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
        au8 au8Var;
        cu8 cu8Var = this.f;
        float[] fArr = cu8Var.Q;
        if (cu8Var.C == null) {
            float f3 = cu8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                cu8Var.P = f4;
                if (f4 > 1.0f) {
                    cu8Var.P = 1.0f;
                } else {
                    cu8Var.f();
                }
            }
        }
        float interpolation = k93.f.getInterpolation(cu8Var.P) * cu8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (au8Var = cu8Var.F) != null) {
            au8Var.b(fArr);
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
        cu8Var.d(canvas, 1.0f - interpolation, cu8Var.o - getLeft(), cu8Var.p - getTop(), f, f2);
    }
}
