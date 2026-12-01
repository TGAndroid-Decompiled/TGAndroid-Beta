package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class h25 implements c25, vl0, l15 {
    public final c25 a;
    public ze9 c;
    public bs3 d;
    public int e;
    public c25 f;
    public x05 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final kd9 w = new kd9(0, false);
    public final RenderNode b = jl1.k();

    public h25(c25 c25Var) {
        this.a = c25Var;
    }

    @Override
    public final int a() {
        x05 x05Var = this.h;
        if (x05Var == null) {
            x05Var = null;
        }
        if (x05Var != null) {
            return x05Var.a();
        }
        return 0;
    }

    @Override
    public final ul0 b() {
        ul0 ul0Var = new ul0(this, this, this);
        c(ul0Var);
        return ul0Var;
    }

    @Override
    public final void c(ul0 ul0Var) {
        this.w.add(ul0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        bs3 bs3Var;
        x05 x05Var = this.h;
        if (x05Var == null) {
            x05Var = null;
        }
        if (this.f != null || x05Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            c25 c25Var = this.f;
            if (c25Var != null) {
                float f4 = i << 1;
                c25Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (x05Var == null && Build.VERSION.SDK_INT >= 31 && (bs3Var = this.d) != null) {
                bs3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (x05Var != null) {
            x05Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            c25 c25Var = this.a;
            if (c25Var != null) {
                c25Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            c25 c25Var2 = this.f;
            if (c25Var2 != null) {
                c25Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                x05 x05Var = this.h;
                if (x05Var != null) {
                    x05Var.e(f, f2, f3, f4, canvas);
                } else {
                    bs3 bs3Var = this.d;
                    if (bs3Var != null) {
                        bs3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            qmb.c();
        }
    }

    @Override
    public final int f() {
        bs3 bs3Var;
        zr3 zr3Var;
        x05 x05Var = this.h;
        if (x05Var == null) {
            x05Var = null;
        }
        if (x05Var != null) {
            return x05Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (bs3Var = this.d) != null) {
            int i = this.e;
            if (bs3Var.a && bs3Var.k != 0) {
                as3 as3Var = (as3) bs3Var.j.get(0);
                if ((i == -2 || i == -4) && (zr3Var = as3Var.c) != null) {
                    return zr3Var.e;
                }
                return as3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        x05 x05Var = this.h;
        if (x05Var == null) {
            x05Var = null;
        }
        if (x05Var != null) {
            return x05Var.g();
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
        qmb.c();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        qmb.c();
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
