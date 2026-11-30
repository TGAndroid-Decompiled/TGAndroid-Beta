package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class o05 implements j05, kl0, tz4 {
    public final j05 a;
    public oc9 c;
    public dr3 d;
    public int e;
    public j05 f;
    public fz4 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final za9 w = new za9(0, false);
    public final RenderNode b = xk1.k();

    public o05(j05 j05Var) {
        this.a = j05Var;
    }

    @Override
    public final int a() {
        fz4 fz4Var = this.h;
        if (fz4Var == null) {
            fz4Var = null;
        }
        if (fz4Var != null) {
            return fz4Var.a();
        }
        return 0;
    }

    @Override
    public final jl0 b() {
        jl0 jl0Var = new jl0(this, this, this);
        c(jl0Var);
        return jl0Var;
    }

    @Override
    public final void c(jl0 jl0Var) {
        this.w.add(jl0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        dr3 dr3Var;
        fz4 fz4Var = this.h;
        if (fz4Var == null) {
            fz4Var = null;
        }
        if (this.f != null || fz4Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            j05 j05Var = this.f;
            if (j05Var != null) {
                float f4 = i << 1;
                j05Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (fz4Var == null && Build.VERSION.SDK_INT >= 31 && (dr3Var = this.d) != null) {
                dr3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (fz4Var != null) {
            fz4Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            j05 j05Var = this.a;
            if (j05Var != null) {
                j05Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            j05 j05Var2 = this.f;
            if (j05Var2 != null) {
                j05Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                fz4 fz4Var = this.h;
                if (fz4Var != null) {
                    fz4Var.e(f, f2, f3, f4, canvas);
                } else {
                    dr3 dr3Var = this.d;
                    if (dr3Var != null) {
                        dr3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            wtb.g();
        }
    }

    @Override
    public final int f() {
        dr3 dr3Var;
        br3 br3Var;
        fz4 fz4Var = this.h;
        if (fz4Var == null) {
            fz4Var = null;
        }
        if (fz4Var != null) {
            return fz4Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (dr3Var = this.d) != null) {
            int i = this.e;
            if (dr3Var.a && dr3Var.k != 0) {
                cr3 cr3Var = (cr3) dr3Var.j.get(0);
                if ((i == -2 || i == -4) && (br3Var = cr3Var.c) != null) {
                    return br3Var.e;
                }
                return cr3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        fz4 fz4Var = this.h;
        if (fz4Var == null) {
            fz4Var = null;
        }
        if (fz4Var != null) {
            return fz4Var.g();
        }
        return 0;
    }

    @Override
    public final boolean h() {
        if (f() > 1) {
            return true;
        }
        return false;
    }

    public final RecordingCanvas i(int i, int i2) {
        if (!this.r) {
            this.r = true;
            this.b.setPosition(0, 0, i, i2);
            RecordingCanvas beginRecording = this.b.beginRecording(i, i2);
            this.s = beginRecording;
            return beginRecording;
        }
        wtb.g();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        wtb.g();
    }

    public final boolean k(int i, int i2) {
        if (this.b.hasDisplayList() && this.b.getWidth() == i && this.b.getHeight() == i2) {
            return false;
        }
        return true;
    }

    public final void l(float f) {
        RenderEffect renderEffect;
        RenderNode renderNode = this.b;
        if (f > 0.0f) {
            renderEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP);
        } else {
            renderEffect = null;
        }
        renderNode.setRenderEffect(renderEffect);
    }

    public final void m(float f, RenderEffect renderEffect) {
        this.b.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP), renderEffect));
    }

    public final void n(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
