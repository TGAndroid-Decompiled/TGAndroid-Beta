package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class k35 implements f35, im0, o25 {
    public final f35 a;
    public vg9 c;
    public ws3 d;
    public int e;
    public f35 f;
    public a25 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final gf9 w = new gf9(0, false);
    public final RenderNode b = wl1.k();

    public k35(f35 f35Var) {
        this.a = f35Var;
    }

    @Override
    public final int a() {
        a25 a25Var = this.h;
        if (a25Var == null) {
            a25Var = null;
        }
        if (a25Var != null) {
            return a25Var.a();
        }
        return 0;
    }

    @Override
    public final hm0 b() {
        hm0 hm0Var = new hm0(this, this, this);
        c(hm0Var);
        return hm0Var;
    }

    @Override
    public final void c(hm0 hm0Var) {
        this.w.add(hm0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ws3 ws3Var;
        a25 a25Var = this.h;
        if (a25Var == null) {
            a25Var = null;
        }
        if (this.f != null || a25Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            f35 f35Var = this.f;
            if (f35Var != null) {
                float f4 = i << 1;
                f35Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (a25Var == null && Build.VERSION.SDK_INT >= 31 && (ws3Var = this.d) != null) {
                ws3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (a25Var != null) {
            a25Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            f35 f35Var = this.a;
            if (f35Var != null) {
                f35Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            f35 f35Var2 = this.f;
            if (f35Var2 != null) {
                f35Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                a25 a25Var = this.h;
                if (a25Var != null) {
                    a25Var.e(f, f2, f3, f4, canvas);
                } else {
                    ws3 ws3Var = this.d;
                    if (ws3Var != null) {
                        ws3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            xob.b();
        }
    }

    @Override
    public final int f() {
        ws3 ws3Var;
        us3 us3Var;
        a25 a25Var = this.h;
        if (a25Var == null) {
            a25Var = null;
        }
        if (a25Var != null) {
            return a25Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (ws3Var = this.d) != null) {
            int i = this.e;
            if (ws3Var.a && ws3Var.k != 0) {
                vs3 vs3Var = (vs3) ws3Var.j.get(0);
                if ((i == -2 || i == -4) && (us3Var = vs3Var.c) != null) {
                    return us3Var.e;
                }
                return vs3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        a25 a25Var = this.h;
        if (a25Var == null) {
            a25Var = null;
        }
        if (a25Var != null) {
            return a25Var.g();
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
        xob.b();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        xob.b();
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
