package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class ca9 extends ImageView {
    public HashMap a;
    public z99 b;
    public aa9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.stop();
        }
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        z99 z99Var = this.b;
        if (z99Var != null && z99Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        z99 z99Var = this.b;
        if (z99Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (z99Var != null) {
                    z99Var.start();
                }
                aa9 aa9Var = this.c;
                if (aa9Var != null) {
                    aa9Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new z99(i, am.M(i2), am.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public z99 getAnimatedDrawable() {
        return this.b;
    }

    public ImageReceiver getImageReceiver() {
        return this.c;
    }

    public final void h(int i, String str) {
        HashMap hashMap = this.a;
        if (hashMap == null) {
            hashMap = new HashMap();
            this.a = hashMap;
        }
        hashMap.put(str, Integer.valueOf(i));
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.M(i, str);
        }
    }

    public final void i() {
        z99 z99Var = this.b;
        if (z99Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (z99Var != null) {
                    z99Var.stop();
                }
                aa9 aa9Var = this.c;
                if (aa9Var != null) {
                    aa9Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.stop();
        }
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.K();
        }
    }

    public void setAnimation(z99 z99Var) {
        if (this.b == z99Var) {
            return;
        }
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.K();
            this.c = null;
        }
        this.b = z99Var;
        z99Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                z99 z99Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                z99Var2.s.put((String) entry.getKey(), num);
                z99Var2.C();
            }
            this.b.j();
        }
        this.b.F(true);
        setImageDrawable(this.b);
    }

    public void setAutoRepeat(boolean z) {
        this.d = z;
    }

    @Override
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.b = null;
    }

    public void setLayerNum(Integer num) {
        this.h = num;
        aa9 aa9Var = this.c;
        if (aa9Var != null) {
            aa9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        z99 z99Var = this.b;
        if (z99Var != null) {
            z99Var.P(true, f);
        }
    }

    public void c() {
    }
}
