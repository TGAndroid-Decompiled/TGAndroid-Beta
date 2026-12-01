package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ri8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final hx c;
    public final ne0 d;
    private Path e;
    public final si8 f;

    public ri8(si8 si8Var, Context context) {
        super(context);
        this.f = si8Var;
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
        frameLayout.addView(hxVar, vxe.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        hxVar.addView(textureView, vxe.c(-1.0f, -1));
        addView(frameLayout, vxe.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        si8 si8Var = this.f;
        float[] fArr = si8Var.m;
        mua muaVar = si8Var.j;
        if (si8Var.n && si8Var.e != null && si8Var.a != null) {
            si8Var.i();
            float left = si8Var.o - getLeft();
            float top = si8Var.p - getTop();
            canvas.save();
            float f3 = si8Var.O;
            float f4 = si8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, si8Var.s + left, si8Var.t + top);
            float f6 = si8Var.J;
            float f7 = si8Var.A;
            canvas.translate((f6 * f7) + left, (si8Var.K * f7) + top);
            ImageReceiver imageReceiver = si8Var.g;
            if (imageReceiver != null && imageReceiver.E()) {
                float f8 = si8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    si8Var.B = f9;
                    if (f9 > 1.0f) {
                        si8Var.B = 1.0f;
                    } else {
                        si8Var.f();
                    }
                }
                si8Var.g.setAlpha(si8Var.B);
            }
            float f10 = si8Var.u;
            float f11 = si8Var.v;
            float f12 = si8Var.w;
            float f13 = si8Var.y;
            if (f12 == f13 && si8Var.x == si8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = si8Var.z;
                f2 = 1.0f;
                float f15 = si8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = si8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.i0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!si8Var.R) {
                ImageReceiver imageReceiver3 = si8Var.f;
                if (imageReceiver3 != null) {
                    if (si8Var.B != f2) {
                        if (imageReceiver3.y() != null || si8Var.f.m() != null || si8Var.g.y() != null || si8Var.g.m() != null) {
                            invalidate();
                        }
                        si8Var.f.h(canvas, null);
                        ImageReceiver imageReceiver4 = si8Var.g;
                        ImageReceiver imageReceiver5 = si8Var.f;
                        imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                        si8Var.g.h(canvas, null);
                    } else {
                        si8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                        si8Var.g.h(canvas, null);
                        if (si8Var.g.y() != null || si8Var.g.m() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = si8Var.s - si8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(si8Var.t - si8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((si8Var.J * f5 * si8Var.A) + f10 + left);
                frameLayout.setTranslationY((si8Var.K * f5 * si8Var.A) + f11 + top);
            }
            if (si8Var.i) {
                si8Var.h.setAlpha(si8Var.f.getAlpha());
                si8Var.h.s0(si8Var.f.z());
                ImageReceiver imageReceiver6 = si8Var.h;
                ImageReceiver imageReceiver7 = si8Var.f;
                imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
                si8Var.h.h(canvas, null);
                int[] z = si8Var.f.z();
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
                ImageReceiver imageReceiver8 = si8Var.f;
                rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), si8Var.f.x());
                path = si8Var.l;
                path.rewind();
                path2 = si8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = si8Var.l;
                canvas.clipPath(path3);
                if (si8Var.k != null) {
                    ImageReceiver imageReceiver9 = si8Var.f;
                    canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                    lua luaVar = si8Var.k;
                    ri8 ri8Var = si8Var.d;
                    ImageReceiver imageReceiver10 = si8Var.f;
                    luaVar.c(canvas, ri8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
                } else {
                    muaVar.i(yn2.o(-1, (int) (si8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = si8Var.f;
                    muaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) si8Var.f.x());
                    muaVar.draw(canvas);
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
        qi8 qi8Var;
        si8 si8Var = this.f;
        float[] fArr = si8Var.Q;
        if (si8Var.C == null) {
            float f3 = si8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                si8Var.P = f4;
                if (f4 > 1.0f) {
                    si8Var.P = 1.0f;
                } else {
                    si8Var.f();
                }
            }
        }
        float interpolation = q53.f.getInterpolation(si8Var.P) * si8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (qi8Var = si8Var.F) != null) {
            qi8Var.a(fArr);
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
        si8Var.d(canvas, 1.0f - interpolation, si8Var.o - getLeft(), si8Var.p - getTop(), f, f2);
    }
}
