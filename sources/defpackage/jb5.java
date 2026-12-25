package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class jb5 implements ab5, io0, ja5 {
    public final ab5 a;
    public wq9 c;
    public ox3 d;
    public int e;
    public ab5 f;
    public w95 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final hp9 w = new hp9(0, false);
    public final RenderNode b = yx1.k();

    public jb5(ab5 ab5Var) {
        this.a = ab5Var;
    }

    @Override
    public final int a() {
        w95 w95Var = this.h;
        if (w95Var == null) {
            w95Var = null;
        }
        if (w95Var != null) {
            return w95Var.a();
        }
        return 0;
    }

    @Override
    public final ho0 b() {
        ho0 ho0Var = new ho0(this, this, this);
        c(ho0Var);
        return ho0Var;
    }

    @Override
    public final void c(ho0 ho0Var) {
        this.w.add(ho0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ox3 ox3Var;
        w95 w95Var = this.h;
        if (w95Var == null) {
            w95Var = null;
        }
        if (this.f != null || w95Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            ab5 ab5Var = this.f;
            if (ab5Var != null) {
                float f4 = i << 1;
                ab5Var.h(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (w95Var == null && Build.VERSION.SDK_INT >= 31 && (ox3Var = this.d) != null) {
                ox3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (w95Var != null) {
            w95Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int e() {
        ox3 ox3Var;
        mx3 mx3Var;
        w95 w95Var = this.h;
        if (w95Var == null) {
            w95Var = null;
        }
        if (w95Var != null) {
            return w95Var.e();
        }
        if (Build.VERSION.SDK_INT >= 31 && (ox3Var = this.d) != null) {
            int i = this.e;
            if (ox3Var.a && ox3Var.k != 0) {
                nx3 nx3Var = (nx3) ox3Var.j.get(0);
                if ((i == -2 || i == -4) && (mx3Var = nx3Var.c) != null) {
                    return mx3Var.e;
                }
                return nx3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        w95 w95Var = this.h;
        if (w95Var == null) {
            w95Var = null;
        }
        if (w95Var != null) {
            return w95Var.g();
        }
        return 0;
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            ab5 ab5Var = this.a;
            if (ab5Var != null) {
                ab5Var.h(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            ab5 ab5Var2 = this.f;
            if (ab5Var2 != null) {
                ab5Var2.h(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                w95 w95Var = this.h;
                if (w95Var != null) {
                    w95Var.h(f, f2, f3, f4, canvas);
                } else {
                    ox3 ox3Var = this.d;
                    if (ox3Var != null) {
                        ox3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            qac.e();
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
        qac.e();
        return null;
    }

    public final void k() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        qac.e();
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
