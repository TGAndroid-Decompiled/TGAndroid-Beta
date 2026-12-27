package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class fb5 implements wa5, fo0, fa5 {
    public final wa5 a;
    public qr9 c;
    public kx3 d;
    public int e;
    public wa5 f;
    public s95 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final bq9 w = new bq9(0, false);
    public final RenderNode b = tx1.k();

    public fb5(wa5 wa5Var) {
        this.a = wa5Var;
    }

    @Override
    public final int a() {
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (s95Var != null) {
            return s95Var.a();
        }
        return 0;
    }

    @Override
    public final eo0 b() {
        eo0 eo0Var = new eo0(this, this, this);
        c(eo0Var);
        return eo0Var;
    }

    @Override
    public final void c(eo0 eo0Var) {
        this.w.add(eo0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        kx3 kx3Var;
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (this.f != null || s95Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            wa5 wa5Var = this.f;
            if (wa5Var != null) {
                float f4 = i << 1;
                wa5Var.h(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (s95Var == null && Build.VERSION.SDK_INT >= 31 && (kx3Var = this.d) != null) {
                kx3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (s95Var != null) {
            s95Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int f() {
        kx3 kx3Var;
        ix3 ix3Var;
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (s95Var != null) {
            return s95Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (kx3Var = this.d) != null) {
            int i = this.e;
            if (kx3Var.a && kx3Var.k != 0) {
                jx3 jx3Var = (jx3) kx3Var.j.get(0);
                if ((i == -2 || i == -4) && (ix3Var = jx3Var.c) != null) {
                    return ix3Var.e;
                }
                return jx3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (s95Var != null) {
            return s95Var.g();
        }
        return 0;
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            wa5 wa5Var = this.a;
            if (wa5Var != null) {
                wa5Var.h(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            wa5 wa5Var2 = this.f;
            if (wa5Var2 != null) {
                wa5Var2.h(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                s95 s95Var = this.h;
                if (s95Var != null) {
                    s95Var.h(f, f2, f3, f4, canvas);
                } else {
                    kx3 kx3Var = this.d;
                    if (kx3Var != null) {
                        kx3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            dld.a();
        }
    }

    @Override
    public final boolean i() {
        if (f() > 1) {
            return true;
        }
        return false;
    }

    public final RecordingCanvas j(int i, int i2) {
        if (!this.r) {
            this.r = true;
            this.b.setPosition(0, 0, i, i2);
            RecordingCanvas beginRecording = this.b.beginRecording(i, i2);
            this.s = beginRecording;
            return beginRecording;
        }
        dld.a();
        return null;
    }

    public final void k() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        dld.a();
    }

    public final boolean l(int i, int i2) {
        if (this.b.hasDisplayList() && this.b.getWidth() == i && this.b.getHeight() == i2) {
            return false;
        }
        return true;
    }

    public final void m(float f) {
        RenderEffect renderEffect;
        RenderNode renderNode = this.b;
        if (f > 0.0f) {
            renderEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP);
        } else {
            renderEffect = null;
        }
        renderNode.setRenderEffect(renderEffect);
    }

    public final void n(float f, RenderEffect renderEffect) {
        this.b.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP), renderEffect));
    }

    public final void o(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
