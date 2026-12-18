package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class ei9 extends ImageView {
    public HashMap a;
    public bi9 b;
    public ci9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.stop();
        }
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        bi9 bi9Var = this.b;
        if (bi9Var != null && bi9Var.m0) {
            return true;
        }
        return false;
    }

    public final void d() {
        bi9 bi9Var = this.b;
        if (bi9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (bi9Var != null) {
                    bi9Var.start();
                }
                ci9 ci9Var = this.c;
                if (ci9Var != null) {
                    ci9Var.v0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new bi9(i, cm.M(i2), cm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public bi9 getAnimatedDrawable() {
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
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.M(i, str);
        }
    }

    public final void i() {
        bi9 bi9Var = this.b;
        if (bi9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (bi9Var != null) {
                    bi9Var.stop();
                }
                ci9 ci9Var = this.c;
                if (ci9Var != null) {
                    ci9Var.w0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.H();
            if (this.f) {
                this.c.v0(false);
            }
        }
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.stop();
        }
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.J();
        }
    }

    public void setAnimation(bi9 bi9Var) {
        if (this.b == bi9Var) {
            return;
        }
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.J();
            this.c = null;
        }
        this.b = bi9Var;
        bi9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                bi9 bi9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                bi9Var2.s.put((String) entry.getKey(), num);
                bi9Var2.C();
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
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            ci9Var.l0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            bi9Var.P(true, f);
        }
    }

    public void c() {
    }
}
