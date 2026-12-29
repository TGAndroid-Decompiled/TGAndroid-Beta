package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class e75 implements v65, jn0, e65 {
    public final v65 a;
    public dk9 c;
    public ju3 d;
    public int e;
    public v65 f;
    public r55 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final oi9 w = new oi9(0, false);
    public final RenderNode b = aw1.k();

    public e75(v65 v65Var) {
        this.a = v65Var;
    }

    @Override
    public final int a() {
        r55 r55Var = this.h;
        if (r55Var == null) {
            r55Var = null;
        }
        if (r55Var != null) {
            return r55Var.a();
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
        ju3 ju3Var;
        r55 r55Var = this.h;
        if (r55Var == null) {
            r55Var = null;
        }
        if (this.f != null || r55Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            v65 v65Var = this.f;
            if (v65Var != null) {
                float f4 = i << 1;
                v65Var.n(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (r55Var == null && Build.VERSION.SDK_INT >= 31 && (ju3Var = this.d) != null) {
                ju3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (r55Var != null) {
            r55Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int e() {
        ju3 ju3Var;
        hu3 hu3Var;
        r55 r55Var = this.h;
        if (r55Var == null) {
            r55Var = null;
        }
        if (r55Var != null) {
            return r55Var.e();
        }
        if (Build.VERSION.SDK_INT >= 31 && (ju3Var = this.d) != null) {
            int i = this.e;
            if (ju3Var.a && ju3Var.k != 0) {
                iu3 iu3Var = (iu3) ju3Var.j.get(0);
                if ((i == -2 || i == -4) && (hu3Var = iu3Var.c) != null) {
                    return hu3Var.e;
                }
                return iu3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int f() {
        r55 r55Var = this.h;
        if (r55Var == null) {
            r55Var = null;
        }
        if (r55Var != null) {
            return r55Var.f();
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
        rfe.a();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        rfe.a();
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
            v65 v65Var = this.a;
            if (v65Var != null) {
                v65Var.n(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            v65 v65Var2 = this.f;
            if (v65Var2 != null) {
                v65Var2.n(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                r55 r55Var = this.h;
                if (r55Var != null) {
                    r55Var.n(f, f2, f3, f4, canvas);
                } else {
                    ju3 ju3Var = this.d;
                    if (ju3Var != null) {
                        ju3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            rfe.a();
        }
    }

    public final void o(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
