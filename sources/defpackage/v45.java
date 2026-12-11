package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class v45 implements q45, sm0, z35 {
    public final q45 a;
    public ai9 c;
    public ct3 d;
    public int e;
    public q45 f;
    public l35 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final lg9 w = new lg9(0, false);
    public final RenderNode b = em1.k();

    public v45(q45 q45Var) {
        this.a = q45Var;
    }

    @Override
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            q45 q45Var = this.a;
            if (q45Var != null) {
                q45Var.P(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            q45 q45Var2 = this.f;
            if (q45Var2 != null) {
                q45Var2.P(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                l35 l35Var = this.h;
                if (l35Var != null) {
                    l35Var.P(f, f2, f3, f4, canvas);
                } else {
                    ct3 ct3Var = this.d;
                    if (ct3Var != null) {
                        ct3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            xpb.b();
        }
    }

    @Override
    public final int a() {
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (l35Var != null) {
            return l35Var.a();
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
        ct3 ct3Var;
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (this.f != null || l35Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            q45 q45Var = this.f;
            if (q45Var != null) {
                float f4 = i << 1;
                q45Var.P(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (l35Var == null && Build.VERSION.SDK_INT >= 31 && (ct3Var = this.d) != null) {
                ct3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (l35Var != null) {
            l35Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final int e() {
        ct3 ct3Var;
        at3 at3Var;
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (l35Var != null) {
            return l35Var.e();
        }
        if (Build.VERSION.SDK_INT >= 31 && (ct3Var = this.d) != null) {
            int i = this.e;
            if (ct3Var.a && ct3Var.k != 0) {
                bt3 bt3Var = (bt3) ct3Var.j.get(0);
                if ((i == -2 || i == -4) && (at3Var = bt3Var.c) != null) {
                    return at3Var.e;
                }
                return bt3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int f() {
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (l35Var != null) {
            return l35Var.f();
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
        xpb.b();
        return null;
    }

    public final void i() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        xpb.b();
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
