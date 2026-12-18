package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class ca5 implements t95, in0, c95 {
    public final t95 a;
    public eq9 c;
    public jw3 d;
    public int e;
    public t95 f;
    public p85 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final oo9 w = new oo9(0, false);
    public final RenderNode b = bx1.k();

    public ca5(t95 t95Var) {
        this.a = t95Var;
    }

    @Override
    public final int a() {
        p85 p85Var = this.h;
        if (p85Var == null) {
            p85Var = null;
        }
        if (p85Var != null) {
            return p85Var.a();
        }
        return 0;
    }

    @Override
    public final hn0 b() {
        hn0 hn0Var = new hn0(this, this, this);
        c(hn0Var);
        return hn0Var;
    }

    @Override
    public final void c(hn0 hn0Var) {
        this.w.add(hn0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        jw3 jw3Var;
        p85 p85Var = this.h;
        if (p85Var == null) {
            p85Var = null;
        }
        if (this.f != null || p85Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            t95 t95Var = this.f;
            if (t95Var != null) {
                float f4 = i << 1;
                t95Var.t(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (p85Var == null && Build.VERSION.SDK_INT >= 31 && (jw3Var = this.d) != null) {
                jw3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (p85Var != null) {
            p85Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int e() {
        jw3 jw3Var;
        hw3 hw3Var;
        p85 p85Var = this.h;
        if (p85Var == null) {
            p85Var = null;
        }
        if (p85Var != null) {
            return p85Var.e();
        }
        if (Build.VERSION.SDK_INT >= 31 && (jw3Var = this.d) != null) {
            int i = this.e;
            if (jw3Var.a && jw3Var.k != 0) {
                iw3 iw3Var = (iw3) jw3Var.j.get(0);
                if ((i == -2 || i == -4) && (hw3Var = iw3Var.c) != null) {
                    return hw3Var.e;
                }
                return iw3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int f() {
        p85 p85Var = this.h;
        if (p85Var == null) {
            p85Var = null;
        }
        if (p85Var != null) {
            return p85Var.f();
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
        wzb.a();
        return null;
    }

    public final void i() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        wzb.a();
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

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            t95 t95Var = this.a;
            if (t95Var != null) {
                t95Var.t(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            t95 t95Var2 = this.f;
            if (t95Var2 != null) {
                t95Var2.t(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                p85 p85Var = this.h;
                if (p85Var != null) {
                    p85Var.t(f, f2, f3, f4, canvas);
                } else {
                    jw3 jw3Var = this.d;
                    if (jw3Var != null) {
                        jw3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            wzb.a();
        }
    }
}
