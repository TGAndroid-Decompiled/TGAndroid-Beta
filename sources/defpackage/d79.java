package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class d79 extends ImageView {
    public HashMap a;
    public a79 b;
    public b79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.stop();
        }
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        a79 a79Var = this.b;
        if (a79Var != null && a79Var.m0) {
            return true;
        }
        return false;
    }

    public final void d() {
        a79 a79Var = this.b;
        if (a79Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (a79Var != null) {
                    a79Var.start();
                }
                b79 b79Var = this.c;
                if (b79Var != null) {
                    b79Var.u0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new a79(i, pm.M(i2), pm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d79.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public a79 getAnimatedDrawable() {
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
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.M(i, str);
        }
    }

    public final void i() {
        a79 a79Var = this.b;
        if (a79Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (a79Var != null) {
                    a79Var.stop();
                }
                b79 b79Var = this.c;
                if (b79Var != null) {
                    b79Var.v0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.stop();
        }
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.J();
        }
    }

    public void setAnimation(a79 a79Var) {
        if (this.b == a79Var) {
            return;
        }
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.J();
            this.c = null;
        }
        this.b = a79Var;
        a79Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                a79 a79Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                a79Var2.s.put((String) entry.getKey(), num);
                a79Var2.C();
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
        b79 b79Var = this.c;
        if (b79Var != null) {
            b79Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        a79 a79Var = this.b;
        if (a79Var != null) {
            a79Var.P(true, f);
        }
    }

    public void c() {
    }
}
