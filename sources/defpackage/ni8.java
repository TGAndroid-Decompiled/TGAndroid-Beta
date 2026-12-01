package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ni8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final hx c;
    public final ne0 d;
    private Path e;
    public final oi8 f;

    public ni8(oi8 oi8Var, Context context) {
        super(context);
        this.f = oi8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new xi((byte) 10));
        frameLayout.setClipToOutline(true);
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        frameLayout.addView(ne0Var);
        frameLayout.setWillNotDraw(false);
        hx hxVar = new hx(context);
        this.c = hxVar;
        hxVar.setBackgroundColor(0);
        frameLayout.addView(hxVar, rxe.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        hxVar.addView(textureView, rxe.c(-1.0f, -1));
        addView(frameLayout, rxe.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        oi8 oi8Var = this.f;
        float[] fArr = oi8Var.m;
        iua iuaVar = oi8Var.j;
        if (oi8Var.n && oi8Var.e != null && oi8Var.a != null) {
            oi8Var.i();
            float left = oi8Var.o - getLeft();
            float top = oi8Var.p - getTop();
            canvas.save();
            float f3 = oi8Var.O;
            float f4 = oi8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, oi8Var.s + left, oi8Var.t + top);
            float f6 = oi8Var.J;
            float f7 = oi8Var.A;
            canvas.translate((f6 * f7) + left, (oi8Var.K * f7) + top);
            ImageReceiver imageReceiver = oi8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = oi8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    oi8Var.B = f9;
                    if (f9 > 1.0f) {
                        oi8Var.B = 1.0f;
                    } else {
                        oi8Var.f();
                    }
                }
                oi8Var.g.setAlpha(oi8Var.B);
            }
            float f10 = oi8Var.u;
            float f11 = oi8Var.v;
            float f12 = oi8Var.w;
            float f13 = oi8Var.y;
            if (f12 == f13 && oi8Var.x == oi8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = oi8Var.z;
                f2 = 1.0f;
                float f15 = oi8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = oi8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!oi8Var.R) {
                ImageReceiver imageReceiver3 = oi8Var.f;
                if (imageReceiver3 != null) {
                    if (oi8Var.B != f2) {
                        if (imageReceiver3.y() != null || oi8Var.f.m() != null || oi8Var.g.y() != null || oi8Var.g.m() != null) {
                            invalidate();
                        }
                        oi8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = oi8Var.g;
                        ImageReceiver imageReceiver5 = oi8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        oi8Var.g.h(canvas, null);
                    } else {
                        oi8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        oi8Var.g.h(canvas, null);
                        if (oi8Var.g.y() != null || oi8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = oi8Var.s - oi8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(oi8Var.t - oi8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((oi8Var.J * f5 * oi8Var.A) + f10 + left);
                frameLayout.setTranslationY((oi8Var.K * f5 * oi8Var.A) + f11 + top);
            }
            if (oi8Var.i) {
                oi8Var.h.setAlpha(oi8Var.f.getAlpha());
                oi8Var.h.s0(oi8Var.f.z());
                ImageReceiver imageReceiver6 = oi8Var.h;
                ImageReceiver imageReceiver7 = oi8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                oi8Var.h.h(canvas, null);
                int[] z = oi8Var.f.z();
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
                RectF rectF = gl.P;
                ImageReceiver imageReceiver8 = oi8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), oi8Var.f.x());
                path = oi8Var.l;
                path.rewind();
                path2 = oi8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = oi8Var.l;
                canvas.clipPath(path3);
                if (oi8Var.k != null) {
                    ImageReceiver imageReceiver9 = oi8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    hua huaVar = oi8Var.k;
                    ni8 ni8Var = oi8Var.d;
                    ImageReceiver imageReceiver10 = oi8Var.f;
                    huaVar.c(canvas, ni8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    iuaVar.i(yn2.o(-1, (int) (oi8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = oi8Var.f;
                    iuaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) oi8Var.f.x());
                    iuaVar.draw(canvas);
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
        mi8 mi8Var;
        oi8 oi8Var = this.f;
        float[] fArr = oi8Var.Q;
        if (oi8Var.C == null) {
            float f3 = oi8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                oi8Var.P = f4;
                if (f4 > 1.0f) {
                    oi8Var.P = 1.0f;
                } else {
                    oi8Var.f();
                }
            }
        }
        float interpolation = q53.f.getInterpolation(oi8Var.P) * oi8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (mi8Var = oi8Var.F) != null) {
            mi8Var.a(fArr);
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
        oi8Var.d(canvas, 1.0f - interpolation, oi8Var.o - getLeft(), oi8Var.p - getTop(), f, f2);
    }
}
