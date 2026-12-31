package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class k45 implements b45, dn0, k35 {
    public final b45 a;
    public te9 c;
    public ts3 d;
    public int e;
    public b45 f;
    public x25 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final ed9 w = new ed9(0, false);
    public final RenderNode b = yu1.k();

    public k45(b45 b45Var) {
        this.a = b45Var;
    }

    @Override
    public final int a() {
        x25 x25Var = this.h;
        if (x25Var == null) {
            x25Var = null;
        }
        if (x25Var != null) {
            return x25Var.a();
        }
        return 0;
    }

    @Override
    public final cn0 b() {
        cn0 cn0Var = new cn0(this, this, this);
        c(cn0Var);
        return cn0Var;
    }

    @Override
    public final void c(cn0 cn0Var) {
        this.w.add(cn0Var);
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ts3 ts3Var;
        x25 x25Var = this.h;
        if (x25Var == null) {
            x25Var = null;
        }
        if (this.f != null || x25Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            b45 b45Var = this.f;
            if (b45Var != null) {
                float f4 = i << 1;
                b45Var.f(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (x25Var == null && Build.VERSION.SDK_INT >= 31 && (ts3Var = this.d) != null) {
                ts3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (x25Var != null) {
            x25Var.e(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            b45 b45Var = this.a;
            if (b45Var != null) {
                b45Var.f(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            b45 b45Var2 = this.f;
            if (b45Var2 != null) {
                b45Var2.f(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                x25 x25Var = this.h;
                if (x25Var != null) {
                    x25Var.f(f, f2, f3, f4, canvas);
                } else {
                    ts3 ts3Var = this.d;
                    if (ts3Var != null) {
                        ts3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            une.a();
        }
    }

    @Override
    public final int g() {
        ts3 ts3Var;
        rs3 rs3Var;
        x25 x25Var = this.h;
        if (x25Var == null) {
            x25Var = null;
        }
        if (x25Var != null) {
            return x25Var.g();
        }
        if (Build.VERSION.SDK_INT >= 31 && (ts3Var = this.d) != null) {
            int i = this.e;
            if (ts3Var.a && ts3Var.k != 0) {
                ss3 ss3Var = (ss3) ts3Var.j.get(0);
                if ((i == -2 || i == -4) && (rs3Var = ss3Var.c) != null) {
                    return rs3Var.e;
                }
                return ss3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int h() {
        x25 x25Var = this.h;
        if (x25Var == null) {
            x25Var = null;
        }
        if (x25Var != null) {
            return x25Var.h();
        }
        return 0;
    }

    @Override
    public final boolean i() {
        if (g() > 1) {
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
        une.a();
        return null;
    }

    public final void k() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        une.a();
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
