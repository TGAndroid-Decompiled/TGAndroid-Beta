package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class n55 implements e55, sm0, n45 {
    public final e55 a;
    public gj9 c;
    public tt3 d;
    public int e;
    public e55 f;
    public a45 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final rh9 w = new rh9(0, false);
    public final RenderNode b = iw1.k();

    public n55(e55 e55Var) {
        this.a = e55Var;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            e55 e55Var = this.a;
            if (e55Var != null) {
                e55Var.J(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            e55 e55Var2 = this.f;
            if (e55Var2 != null) {
                e55Var2.J(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                a45 a45Var = this.h;
                if (a45Var != null) {
                    a45Var.J(f, f2, f3, f4, canvas);
                } else {
                    tt3 tt3Var = this.d;
                    if (tt3Var != null) {
                        tt3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            trb.a();
        }
    }

    @Override
    public final int a() {
        a45 a45Var = this.h;
        if (a45Var == null) {
            a45Var = null;
        }
        if (a45Var != null) {
            return a45Var.a();
        }
        return 0;
    }

    @Override
    public final rm0 b() {
        rm0 rm0Var = new rm0(this, this, this);
        c(rm0Var);
        return rm0Var;
    }

    @Override
    public final void c(rm0 rm0Var) {
        this.w.add(rm0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        tt3 tt3Var;
        a45 a45Var = this.h;
        if (a45Var == null) {
            a45Var = null;
        }
        if (this.f != null || a45Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            e55 e55Var = this.f;
            if (e55Var != null) {
                float f4 = i << 1;
                e55Var.J(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (a45Var == null && Build.VERSION.SDK_INT >= 31 && (tt3Var = this.d) != null) {
                tt3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (a45Var != null) {
            a45Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int e() {
        tt3 tt3Var;
        rt3 rt3Var;
        a45 a45Var = this.h;
        if (a45Var == null) {
            a45Var = null;
        }
        if (a45Var != null) {
            return a45Var.e();
        }
        if (Build.VERSION.SDK_INT >= 31 && (tt3Var = this.d) != null) {
            int i = this.e;
            if (tt3Var.a && tt3Var.k != 0) {
                st3 st3Var = (st3) tt3Var.j.get(0);
                if ((i == -2 || i == -4) && (rt3Var = st3Var.c) != null) {
                    return rt3Var.e;
                }
                return st3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int f() {
        a45 a45Var = this.h;
        if (a45Var == null) {
            a45Var = null;
        }
        if (a45Var != null) {
            return a45Var.f();
        }
        return 0;
    }

    @Override
    public final boolean g() {
        if (e() > 1) {
            return true;
        }
        return false;
    }

    public final RecordingCanvas h(int i, int i2) {
        if (!this.r) {
            this.r = true;
            this.b.setPosition(0, 0, i, i2);
            RecordingCanvas beginRecording = this.b.beginRecording(i, i2);
            this.s = beginRecording;
            return beginRecording;
        }
        trb.a();
        return null;
    }

    public final void i() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        trb.a();
    }

    public final boolean j(int i, int i2) {
        if (this.b.hasDisplayList() && this.b.getWidth() == i && this.b.getHeight() == i2) {
            return false;
        }
        return true;
    }

    public final void k(float f) {
        RenderEffect renderEffect;
        RenderNode renderNode = this.b;
        if (f > 0.0f) {
            renderEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP);
        } else {
            renderEffect = null;
        }
        renderNode.setRenderEffect(renderEffect);
    }

    public final void l(float f, RenderEffect renderEffect) {
        this.b.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP), renderEffect));
    }

    public final void m(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
