package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class c35 implements x25, im0, g25 {
    public final x25 a;
    public qf9 c;
    public vs3 d;
    public int e;
    public x25 f;
    public s15 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final be9 w = new be9(0, false);
    public final RenderNode b = xl1.k();

    public c35(x25 x25Var) {
        this.a = x25Var;
    }

    @Override
    public final int a() {
        s15 s15Var = this.h;
        if (s15Var == null) {
            s15Var = null;
        }
        if (s15Var != null) {
            return s15Var.a();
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
        vs3 vs3Var;
        s15 s15Var = this.h;
        if (s15Var == null) {
            s15Var = null;
        }
        if (this.f != null || s15Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            x25 x25Var = this.f;
            if (x25Var != null) {
                float f4 = i << 1;
                x25Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (s15Var == null && Build.VERSION.SDK_INT >= 31 && (vs3Var = this.d) != null) {
                vs3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (s15Var != null) {
            s15Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            x25 x25Var = this.a;
            if (x25Var != null) {
                x25Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            x25 x25Var2 = this.f;
            if (x25Var2 != null) {
                x25Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                s15 s15Var = this.h;
                if (s15Var != null) {
                    s15Var.e(f, f2, f3, f4, canvas);
                } else {
                    vs3 vs3Var = this.d;
                    if (vs3Var != null) {
                        vs3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            knb.c();
        }
    }

    @Override
    public final int f() {
        vs3 vs3Var;
        ts3 ts3Var;
        s15 s15Var = this.h;
        if (s15Var == null) {
            s15Var = null;
        }
        if (s15Var != null) {
            return s15Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (vs3Var = this.d) != null) {
            int i = this.e;
            if (vs3Var.a && vs3Var.k != 0) {
                us3 us3Var = (us3) vs3Var.j.get(0);
                if ((i == -2 || i == -4) && (ts3Var = us3Var.c) != null) {
                    return ts3Var.e;
                }
                return us3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        s15 s15Var = this.h;
        if (s15Var == null) {
            s15Var = null;
        }
        if (s15Var != null) {
            return s15Var.g();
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
        knb.c();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        knb.c();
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
