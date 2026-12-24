package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class lb5 implements cb5, jo0, la5 {
    public final cb5 a;
    public wr9 c;
    public qx3 d;
    public int e;
    public cb5 f;
    public y95 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final hq9 w = new hq9(0, false);
    public final RenderNode b = ay1.k();

    public lb5(cb5 cb5Var) {
        this.a = cb5Var;
    }

    @Override
    public final int a() {
        y95 y95Var = this.h;
        if (y95Var == null) {
            y95Var = null;
        }
        if (y95Var != null) {
            return y95Var.a();
        }
        return 0;
    }

    @Override
    public final io0 b() {
        io0 io0Var = new io0(this, this, this);
        c(io0Var);
        return io0Var;
    }

    @Override
    public final void c(io0 io0Var) {
        this.w.add(io0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        qx3 qx3Var;
        y95 y95Var = this.h;
        if (y95Var == null) {
            y95Var = null;
        }
        if (this.f != null || y95Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            cb5 cb5Var = this.f;
            if (cb5Var != null) {
                float f4 = i << 1;
                cb5Var.h(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (y95Var == null && Build.VERSION.SDK_INT >= 31 && (qx3Var = this.d) != null) {
                qx3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (y95Var != null) {
            y95Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int e() {
        qx3 qx3Var;
        ox3 ox3Var;
        y95 y95Var = this.h;
        if (y95Var == null) {
            y95Var = null;
        }
        if (y95Var != null) {
            return y95Var.e();
        }
        if (Build.VERSION.SDK_INT >= 31 && (qx3Var = this.d) != null) {
            int i = this.e;
            if (qx3Var.a && qx3Var.k != 0) {
                px3 px3Var = (px3) qx3Var.j.get(0);
                if ((i == -2 || i == -4) && (ox3Var = px3Var.c) != null) {
                    return ox3Var.e;
                }
                return px3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        y95 y95Var = this.h;
        if (y95Var == null) {
            y95Var = null;
        }
        if (y95Var != null) {
            return y95Var.g();
        }
        return 0;
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            cb5 cb5Var = this.a;
            if (cb5Var != null) {
                cb5Var.h(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            cb5 cb5Var2 = this.f;
            if (cb5Var2 != null) {
                cb5Var2.h(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                y95 y95Var = this.h;
                if (y95Var != null) {
                    y95Var.h(f, f2, f3, f4, canvas);
                } else {
                    qx3 qx3Var = this.d;
                    if (qx3Var != null) {
                        qx3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            w5c.e();
        }
    }

    @Override
    public final boolean i() {
        if (e() > 1) {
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
        w5c.e();
        return null;
    }

    public final void k() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        w5c.e();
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
