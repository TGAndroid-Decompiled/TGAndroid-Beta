package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class j15 implements e15, kl0, o05 {
    public final e15 a;
    public vd9 c;
    public gr3 d;
    public int e;
    public e15 f;
    public a05 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final gc9 w = new gc9(0, false);
    public final RenderNode b = xk1.k();

    public j15(e15 e15Var) {
        this.a = e15Var;
    }

    @Override
    public final int a() {
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (a05Var != null) {
            return a05Var.a();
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
        gr3 gr3Var;
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (this.f != null || a05Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            e15 e15Var = this.f;
            if (e15Var != null) {
                float f4 = i << 1;
                e15Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (a05Var == null && Build.VERSION.SDK_INT >= 31 && (gr3Var = this.d) != null) {
                gr3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (a05Var != null) {
            a05Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            e15 e15Var = this.a;
            if (e15Var != null) {
                e15Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            e15 e15Var2 = this.f;
            if (e15Var2 != null) {
                e15Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                a05 a05Var = this.h;
                if (a05Var != null) {
                    a05Var.e(f, f2, f3, f4, canvas);
                } else {
                    gr3 gr3Var = this.d;
                    if (gr3Var != null) {
                        gr3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            llb.c();
        }
    }

    @Override
    public final int f() {
        gr3 gr3Var;
        er3 er3Var;
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (a05Var != null) {
            return a05Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (gr3Var = this.d) != null) {
            int i = this.e;
            if (gr3Var.a && gr3Var.k != 0) {
                fr3 fr3Var = (fr3) gr3Var.j.get(0);
                if ((i == -2 || i == -4) && (er3Var = fr3Var.c) != null) {
                    return er3Var.e;
                }
                return fr3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (a05Var != null) {
            return a05Var.g();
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
        llb.c();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        llb.c();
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
