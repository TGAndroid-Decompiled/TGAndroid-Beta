package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class g99 extends ImageView {
    public HashMap a;
    public d99 b;
    public e99 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.stop();
        }
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        d99 d99Var = this.b;
        if (d99Var != null && d99Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        d99 d99Var = this.b;
        if (d99Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (d99Var != null) {
                    d99Var.start();
                }
                e99 e99Var = this.c;
                if (e99Var != null) {
                    e99Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new d99(i, ul.M(i2), ul.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g99.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public d99 getAnimatedDrawable() {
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
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.M(i, str);
        }
    }

    public final void i() {
        d99 d99Var = this.b;
        if (d99Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (d99Var != null) {
                    d99Var.stop();
                }
                e99 e99Var = this.c;
                if (e99Var != null) {
                    e99Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.stop();
        }
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.K();
        }
    }

    public void setAnimation(d99 d99Var) {
        if (this.b == d99Var) {
            return;
        }
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.K();
            this.c = null;
        }
        this.b = d99Var;
        d99Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                d99 d99Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                d99Var2.s.put((String) entry.getKey(), num);
                d99Var2.C();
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
        e99 e99Var = this.c;
        if (e99Var != null) {
            e99Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        d99 d99Var = this.b;
        if (d99Var != null) {
            d99Var.P(true, f);
        }
    }

    public void c() {
    }
}
