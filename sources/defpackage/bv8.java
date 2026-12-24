package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class bv8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final iz c;
    public final yg0 d;
    private Path e;
    public final cv8 f;

    public bv8(cv8 cv8Var, Context context) {
        super(context);
        this.f = cv8Var;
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
        frameLayout.addView(izVar, mgf.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        izVar.addView(textureView, mgf.c(-1.0f, -1));
        addView(frameLayout, mgf.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        Path path;
        Path path2;
        Path path3;
        cv8 cv8Var = this.f;
        float[] fArr = cv8Var.m;
        y8b y8bVar = cv8Var.j;
        if (cv8Var.n && cv8Var.e != null && cv8Var.a != null) {
            cv8Var.i();
            float left = cv8Var.o - getLeft();
            float top = cv8Var.p - getTop();
            canvas.save();
            float f3 = cv8Var.O;
            float f4 = cv8Var.A;
            float f5 = ((f3 * f4) + 1.0f) - f4;
            canvas.scale(f5, f5, cv8Var.s + left, cv8Var.t + top);
            float f6 = cv8Var.J;
            float f7 = cv8Var.A;
            canvas.translate((f6 * f7) + left, (cv8Var.K * f7) + top);
            ImageReceiver imageReceiver = cv8Var.g;
            if (imageReceiver != null && imageReceiver.D()) {
                float f8 = cv8Var.B;
                if (f8 != 1.0f) {
                    float f9 = f8 + 0.10666667f;
                    cv8Var.B = f9;
                    if (f9 > 1.0f) {
                        cv8Var.B = 1.0f;
                    } else {
                        cv8Var.f();
                    }
                }
                cv8Var.g.setAlpha(cv8Var.B);
            }
            float f10 = cv8Var.u;
            float f11 = cv8Var.v;
            float f12 = cv8Var.w;
            float f13 = cv8Var.y;
            if (f12 == f13 && cv8Var.x == cv8Var.z) {
                f2 = 1.0f;
            } else {
                if (f5 < 1.0f) {
                    f = 0.0f;
                } else if (f5 < 1.4f) {
                    f = (f5 - 1.0f) / 0.4f;
                } else {
                    f = 1.0f;
                }
                float f14 = cv8Var.z;
                f2 = 1.0f;
                float f15 = cv8Var.x;
                float f16 = ((f14 - f15) / 2.0f) * f;
                f10 -= f16;
                float f17 = ((f13 - f12) / 2.0f) * f;
                f11 -= f17;
                ImageReceiver imageReceiver2 = cv8Var.f;
                if (imageReceiver2 != null) {
                    imageReceiver2.h0(f10, f11, (f16 * 2.0f) + f15, (f17 * 2.0f) + f12);
                }
            }
            if (!cv8Var.R) {
                ImageReceiver imageReceiver3 = cv8Var.f;
                if (imageReceiver3 != null) {
                    if (cv8Var.B != f2) {
                        if (imageReceiver3.x() != null || cv8Var.f.l() != null || cv8Var.g.x() != null || cv8Var.g.l() != null) {
                            invalidate();
                        }
                        cv8Var.f.g(canvas);
                        ImageReceiver imageReceiver4 = cv8Var.g;
                        ImageReceiver imageReceiver5 = cv8Var.f;
                        imageReceiver4.h0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                        cv8Var.g.g(canvas);
                    } else {
                        cv8Var.g.h0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                        cv8Var.g.g(canvas);
                        if (cv8Var.g.x() != null || cv8Var.g.l() != null) {
                            invalidate();
                        }
                    }
                }
            } else {
                float f18 = cv8Var.s - cv8Var.u;
                FrameLayout frameLayout = this.a;
                frameLayout.setPivotX(f18);
                frameLayout.setPivotY(cv8Var.t - cv8Var.v);
                frameLayout.setScaleY(f5);
                frameLayout.setScaleX(f5);
                frameLayout.setTranslationX((cv8Var.J * f5 * cv8Var.A) + f10 + left);
                frameLayout.setTranslationY((cv8Var.K * f5 * cv8Var.A) + f11 + top);
            }
            if (cv8Var.i) {
                cv8Var.h.setAlpha(cv8Var.f.getAlpha());
                cv8Var.h.r0(cv8Var.f.y());
                ImageReceiver imageReceiver6 = cv8Var.h;
                ImageReceiver imageReceiver7 = cv8Var.f;
                imageReceiver6.h0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
                cv8Var.h.g(canvas);
                int[] y = cv8Var.f.y();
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
                ImageReceiver imageReceiver8 = cv8Var.f;
                rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), cv8Var.f.w());
                path = cv8Var.l;
                path.rewind();
                path2 = cv8Var.l;
                path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.save();
                path3 = cv8Var.l;
                canvas.clipPath(path3);
                if (cv8Var.k != null) {
                    ImageReceiver imageReceiver9 = cv8Var.f;
                    canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                    x8b x8bVar = cv8Var.k;
                    bv8 bv8Var = cv8Var.d;
                    ImageReceiver imageReceiver10 = cv8Var.f;
                    x8bVar.c(canvas, bv8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
                } else {
                    y8bVar.h(or2.p(-1, (int) (cv8Var.f.getAlpha() * 82.875f)));
                    ImageReceiver imageReceiver11 = cv8Var.f;
                    y8bVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) cv8Var.f.w());
                    y8bVar.draw(canvas);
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
        av8 av8Var;
        cv8 cv8Var = this.f;
        float[] fArr = cv8Var.Q;
        if (cv8Var.C == null) {
            float f3 = cv8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                cv8Var.P = f4;
                if (f4 > 1.0f) {
                    cv8Var.P = 1.0f;
                } else {
                    cv8Var.f();
                }
            }
        }
        float interpolation = m93.f.getInterpolation(cv8Var.P) * cv8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation != 1.0f && (av8Var = cv8Var.F) != null) {
            av8Var.b(fArr);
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
        cv8Var.d(canvas, 1.0f - interpolation, cv8Var.o - getLeft(), cv8Var.p - getTop(), f, f2);
    }
}
