package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class g25 implements b25, vl0, k15 {
    public final b25 a;
    public af9 c;
    public as3 d;
    public int e;
    public b25 f;
    public w05 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final ld9 w = new ld9(0, false);
    public final RenderNode b = jl1.k();

    public g25(b25 b25Var) {
        this.a = b25Var;
    }

    @Override
    public final int a() {
        w05 w05Var = this.h;
        if (w05Var == null) {
            w05Var = null;
        }
        if (w05Var != null) {
            return w05Var.a();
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
        as3 as3Var;
        w05 w05Var = this.h;
        if (w05Var == null) {
            w05Var = null;
        }
        if (this.f != null || w05Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            b25 b25Var = this.f;
            if (b25Var != null) {
                float f4 = i << 1;
                b25Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (w05Var == null && Build.VERSION.SDK_INT >= 31 && (as3Var = this.d) != null) {
                as3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (w05Var != null) {
            w05Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            b25 b25Var = this.a;
            if (b25Var != null) {
                b25Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            b25 b25Var2 = this.f;
            if (b25Var2 != null) {
                b25Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                w05 w05Var = this.h;
                if (w05Var != null) {
                    w05Var.e(f, f2, f3, f4, canvas);
                } else {
                    as3 as3Var = this.d;
                    if (as3Var != null) {
                        as3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            rmb.c();
        }
    }

    @Override
    public final int f() {
        as3 as3Var;
        yr3 yr3Var;
        w05 w05Var = this.h;
        if (w05Var == null) {
            w05Var = null;
        }
        if (w05Var != null) {
            return w05Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.d) != null) {
            int i = this.e;
            if (as3Var.a && as3Var.k != 0) {
                zr3 zr3Var = (zr3) as3Var.j.get(0);
                if ((i == -2 || i == -4) && (yr3Var = zr3Var.c) != null) {
                    return yr3Var.e;
                }
                return zr3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        w05 w05Var = this.h;
        if (w05Var == null) {
            w05Var = null;
        }
        if (w05Var != null) {
            return w05Var.g();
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
        rmb.c();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        rmb.c();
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
