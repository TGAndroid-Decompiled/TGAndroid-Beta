package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class a35 implements v25, hm0, e25 {
    public final v25 a;
    public pf9 c;
    public us3 d;
    public int e;
    public v25 f;
    public q15 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final ae9 w = new ae9(0, false);
    public final RenderNode b = wl1.k();

    public a35(v25 v25Var) {
        this.a = v25Var;
    }

    @Override
    public final int a() {
        q15 q15Var = this.h;
        if (q15Var == null) {
            q15Var = null;
        }
        if (q15Var != null) {
            return q15Var.a();
        }
        return 0;
    }

    @Override
    public final gm0 b() {
        gm0 gm0Var = new gm0(this, this, this);
        c(gm0Var);
        return gm0Var;
    }

    @Override
    public final void c(gm0 gm0Var) {
        this.w.add(gm0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        us3 us3Var;
        q15 q15Var = this.h;
        if (q15Var == null) {
            q15Var = null;
        }
        if (this.f != null || q15Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            v25 v25Var = this.f;
            if (v25Var != null) {
                float f4 = i << 1;
                v25Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (q15Var == null && Build.VERSION.SDK_INT >= 31 && (us3Var = this.d) != null) {
                us3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (q15Var != null) {
            q15Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            v25 v25Var = this.a;
            if (v25Var != null) {
                v25Var.e(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            v25 v25Var2 = this.f;
            if (v25Var2 != null) {
                v25Var2.e(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                q15 q15Var = this.h;
                if (q15Var != null) {
                    q15Var.e(f, f2, f3, f4, canvas);
                } else {
                    us3 us3Var = this.d;
                    if (us3Var != null) {
                        us3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            jnb.c();
        }
    }

    @Override
    public final int f() {
        us3 us3Var;
        ss3 ss3Var;
        q15 q15Var = this.h;
        if (q15Var == null) {
            q15Var = null;
        }
        if (q15Var != null) {
            return q15Var.f();
        }
        if (Build.VERSION.SDK_INT >= 31 && (us3Var = this.d) != null) {
            int i = this.e;
            if (us3Var.a && us3Var.k != 0) {
                ts3 ts3Var = (ts3) us3Var.j.get(0);
                if ((i == -2 || i == -4) && (ss3Var = ts3Var.c) != null) {
                    return ss3Var.e;
                }
                return ts3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int g() {
        q15 q15Var = this.h;
        if (q15Var == null) {
            q15Var = null;
        }
        if (q15Var != null) {
            return q15Var.g();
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
        jnb.c();
        return null;
    }

    public final void j() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        jnb.c();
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
