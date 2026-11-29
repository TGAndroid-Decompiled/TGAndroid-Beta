package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class k15 implements f15, km0, p05 {
    public final f15 a;
    public yc9 c;
    public as3 d;
    public int e;
    public f15 f;
    public b05 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final jb9 w = new jb9(0, false);
    public final RenderNode b = vl1.k();

    public k15(f15 f15Var) {
        this.a = f15Var;
    }

    @Override
    public final int a() {
        b05 b05Var = this.h;
        if (b05Var == null) {
            b05Var = null;
        }
        if (b05Var != null) {
            return b05Var.a();
        }
        return 0;
    }

    @Override
    public final jm0 b() {
        jm0 jm0Var = new jm0(this, this, this);
        c(jm0Var);
        return jm0Var;
    }

    @Override
    public final void c(jm0 jm0Var) {
        this.w.add(jm0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        as3 as3Var;
        b05 b05Var = this.h;
        if (b05Var == null) {
            b05Var = null;
        }
        if (this.f != null || b05Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            f15 f15Var = this.f;
            if (f15Var != null) {
                float f4 = i << 1;
                f15Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (b05Var == null && Build.VERSION.SDK_INT >= 31 && (as3Var = this.d) != null) {
                as3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (b05Var != null) {
            b05Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            f15 f15Var = this.a;
            if (f15Var != null) {
                f15Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            f15 f15Var2 = this.f;
            if (f15Var2 != null) {
                f15Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                b05 b05Var = this.h;
                if (b05Var != null) {
                    b05Var.e(f, f2, f3, f4, canvas);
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
            okb.c();
        }
    }

    @Override
    public final int f() {
        as3 as3Var;
        yr3 yr3Var;
        b05 b05Var = this.h;
        if (b05Var == null) {
            b05Var = null;
        }
        if (b05Var != null) {
            return b05Var.f();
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
        b05 b05Var = this.h;
        if (b05Var == null) {
            b05Var = null;
        }
        if (b05Var != null) {
            return b05Var.g();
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
        okb.c();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        okb.c();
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
