package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class d75 implements u65, jn0, d65 {
    public final u65 a;
    public li9 c;
    public iu3 d;
    public int e;
    public u65 f;
    public q55 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final wg9 w = new wg9(0, false);
    public final RenderNode b = aw1.k();

    public d75(u65 u65Var) {
        this.a = u65Var;
    }

    @Override
    public final int a() {
        q55 q55Var = this.h;
        if (q55Var == null) {
            q55Var = null;
        }
        if (q55Var != null) {
            return q55Var.a();
        }
        return 0;
    }

    @Override
    public final in0 b() {
        in0 in0Var = new in0(this, this, this);
        c(in0Var);
        return in0Var;
    }

    @Override
    public final void c(in0 in0Var) {
        this.w.add(in0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        iu3 iu3Var;
        q55 q55Var = this.h;
        if (q55Var == null) {
            q55Var = null;
        }
        if (this.f != null || q55Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            u65 u65Var = this.f;
            if (u65Var != null) {
                float f4 = i << 1;
                u65Var.n(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (q55Var == null && Build.VERSION.SDK_INT >= 31 && (iu3Var = this.d) != null) {
                iu3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (q55Var != null) {
            q55Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int e() {
        iu3 iu3Var;
        gu3 gu3Var;
        q55 q55Var = this.h;
        if (q55Var == null) {
            q55Var = null;
        }
        if (q55Var != null) {
            return q55Var.e();
        }
        if (Build.VERSION.SDK_INT >= 31 && (iu3Var = this.d) != null) {
            int i = this.e;
            if (iu3Var.a && iu3Var.k != 0) {
                hu3 hu3Var = (hu3) iu3Var.j.get(0);
                if ((i == -2 || i == -4) && (gu3Var = hu3Var.c) != null) {
                    return gu3Var.e;
                }
                return hu3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int f() {
        q55 q55Var = this.h;
        if (q55Var == null) {
            q55Var = null;
        }
        if (q55Var != null) {
            return q55Var.f();
        }
        return 0;
    }

    @Override
    public final boolean h() {
        if (e() > 1) {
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
        vce.a();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        vce.a();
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

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            u65 u65Var = this.a;
            if (u65Var != null) {
                u65Var.n(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            u65 u65Var2 = this.f;
            if (u65Var2 != null) {
                u65Var2.n(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                q55 q55Var = this.h;
                if (q55Var != null) {
                    q55Var.n(f, f2, f3, f4, canvas);
                } else {
                    iu3 iu3Var = this.d;
                    if (iu3Var != null) {
                        iu3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            vce.a();
        }
    }

    public final void o(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
