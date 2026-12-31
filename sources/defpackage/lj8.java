package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class lj8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final ny c;
    public final wf0 d;
    private Path e;
    public final mj8 f;

    public lj8(mj8 mj8Var, Context context) {
        super(context);
        this.f = mj8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new jk((byte) 9));
        frameLayout.setClipToOutline(true);
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        frameLayout.addView(wf0Var);
        frameLayout.setWillNotDraw(false);
        ny nyVar = new ny(context);
        this.c = nyVar;
        nyVar.setBackgroundColor(0);
        frameLayout.addView(nyVar, g2i.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        nyVar.addView(textureView, g2i.c(-1.0f, -1));
        addView(frameLayout, g2i.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        mj8 mj8Var = this.f;
        float[] fArr = mj8Var.m;
        ssa ssaVar = mj8Var.j;
        if (mj8Var.n && mj8Var.e != null && mj8Var.a != null) {
            mj8Var.i();
            float left = mj8Var.o - getLeft();
            float top = mj8Var.p - getTop();
            canvas.save();
            float f3 = mj8Var.O;
            float f4 = mj8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, mj8Var.s + left, mj8Var.t + top);
            float f6 = mj8Var.J;
            float f7 = mj8Var.A;
            canvas.translate((f6 * f7) + left, (mj8Var.K * f7) + top);
            ImageReceiver imageReceiver = mj8Var.g;
            if (imageReceiver != null && imageReceiver.D()) {
                float f8 = mj8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    mj8Var.B = f9;
                    if (f9 > 1.0f) {
                        mj8Var.B = 1.0f;
                    } else {
                        mj8Var.f();
                    }
                }
                mj8Var.g.setAlpha(mj8Var.B);
            }
            float f10 = mj8Var.u;
            float f11 = mj8Var.v;
            float f12 = mj8Var.w;
            float f13 = mj8Var.y;
            if (f12 == f13 && mj8Var.x == mj8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = mj8Var.z;
                f2 = 1.0f;
                float f15 = mj8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = mj8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.g0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!mj8Var.R) {
                ImageReceiver imageReceiver3 = mj8Var.f;
                if (imageReceiver3 != null) {
                    if (mj8Var.B != f2) {
                        if (imageReceiver3.x() != null || mj8Var.f.l() != null || mj8Var.g.x() != null || mj8Var.g.l() != null) {
                            invalidate();
                        }
                        mj8Var.f.g(canvas);
                        ImageReceiver imageReceiver4 = mj8Var.g;
                        ImageReceiver imageReceiver5 = mj8Var.f;
                        imageReceiver4.g0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                        mj8Var.g.g(canvas);
                    } else {
                        mj8Var.g.g0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                        mj8Var.g.g(canvas);
                        if (mj8Var.g.x() != null || mj8Var.g.l() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = mj8Var.s - mj8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(mj8Var.t - mj8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((mj8Var.J * f5 * mj8Var.A) + f10 + left);
                frameLayout.setTranslationY((mj8Var.K * f5 * mj8Var.A) + f11 + top);
            }
            if (mj8Var.i) {
                mj8Var.h.setAlpha(mj8Var.f.getAlpha());
                mj8Var.h.q0(mj8Var.f.y());
                ImageReceiver imageReceiver6 = mj8Var.h;
                ImageReceiver imageReceiver7 = mj8Var.f;
                imageReceiver6.g0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
                mj8Var.h.g(canvas);
                int[] y = mj8Var.f.y();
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
                RectF rectF = pm.P;
                ImageReceiver imageReceiver8 = mj8Var.f;
                rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), mj8Var.f.w());
                path = mj8Var.l;
                path.rewind();
                path2 = mj8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = mj8Var.l;
                canvas.clipPath(path3);
                if (mj8Var.k != null) {
                    ImageReceiver imageReceiver9 = mj8Var.f;
                    canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                    rsa rsaVar = mj8Var.k;
                    lj8 lj8Var = mj8Var.d;
                    ImageReceiver imageReceiver10 = mj8Var.f;
                    rsaVar.c(canvas, lj8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
                } else {
                    ssaVar.h(en2.p(-1, (int) (mj8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = mj8Var.f;
                    ssaVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) mj8Var.f.w());
                    ssaVar.draw(canvas);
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
        kj8 kj8Var;
        mj8 mj8Var = this.f;
        float[] fArr = mj8Var.Q;
        if (mj8Var.C == null) {
            float f3 = mj8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                mj8Var.P = f4;
                if (f4 > 1.0f) {
                    mj8Var.P = 1.0f;
                } else {
                    mj8Var.f();
                }
            }
        }
        float interpolation = t43.f.getInterpolation(mj8Var.P) * mj8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (kj8Var = mj8Var.F) != null) {
            kj8Var.a(fArr);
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
        mj8Var.d(canvas, 1.0f - interpolation, mj8Var.o - getLeft(), mj8Var.p - getTop(), f, f2);
    }
}
