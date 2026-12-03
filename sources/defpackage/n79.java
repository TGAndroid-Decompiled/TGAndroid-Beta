package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class n79 extends ImageView {
    public HashMap a;
    public k79 b;
    public l79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.stop();
        }
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        k79 k79Var = this.b;
        if (k79Var != null && k79Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        k79 k79Var = this.b;
        if (k79Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (k79Var != null) {
                    k79Var.start();
                }
                l79 l79Var = this.c;
                if (l79Var != null) {
                    l79Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new k79(i, ol.M(i2), ol.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n79.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public k79 getAnimatedDrawable() {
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
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.M(i, str);
        }
    }

    public final void i() {
        k79 k79Var = this.b;
        if (k79Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (k79Var != null) {
                    k79Var.stop();
                }
                l79 l79Var = this.c;
                if (l79Var != null) {
                    l79Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.stop();
        }
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.K();
        }
    }

    public void setAnimation(k79 k79Var) {
        if (this.b == k79Var) {
            return;
        }
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.K();
            this.c = null;
        }
        this.b = k79Var;
        k79Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                k79 k79Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                k79Var2.s.put((String) entry.getKey(), num);
                k79Var2.C();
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
        l79 l79Var = this.c;
        if (l79Var != null) {
            l79Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        k79 k79Var = this.b;
        if (k79Var != null) {
            k79Var.P(true, f);
        }
    }

    public void c() {
    }
}
