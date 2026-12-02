package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class o79 extends ImageView {
    public HashMap a;
    public l79 b;
    public m79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        l79 l79Var = this.b;
        if (l79Var != null) {
            l79Var.stop();
        }
        m79 m79Var = this.c;
        if (m79Var != null) {
            m79Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        l79 l79Var = this.b;
        if (l79Var != null && l79Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        l79 l79Var = this.b;
        if (l79Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (l79Var != null) {
                    l79Var.start();
                }
                m79 m79Var = this.c;
                if (m79Var != null) {
                    m79Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new l79(i, ol.M(i2), ol.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o79.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public l79 getAnimatedDrawable() {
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
        l79 l79Var = this.b;
        if (l79Var != null) {
            l79Var.L(i, str);
        }
    }

    public final void i() {
        l79 l79Var = this.b;
        if (l79Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (l79Var != null) {
                    l79Var.stop();
                }
                m79 m79Var = this.c;
                if (m79Var != null) {
                    m79Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        m79 m79Var = this.c;
        if (m79Var != null) {
            m79Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        l79 l79Var = this.b;
        if (l79Var != null) {
            l79Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        l79 l79Var = this.b;
        if (l79Var != null) {
            l79Var.stop();
        }
        m79 m79Var = this.c;
        if (m79Var != null) {
            m79Var.K();
        }
    }

    public void setAnimation(l79 l79Var) {
        if (this.b == l79Var) {
            return;
        }
        m79 m79Var = this.c;
        if (m79Var != null) {
            m79Var.K();
            this.c = null;
        }
        this.b = l79Var;
        l79Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                l79 l79Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                l79Var2.s.put((String) entry.getKey(), num);
                l79Var2.B();
            }
            this.b.j();
        }
        this.b.E(true);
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
        m79 m79Var = this.c;
        if (m79Var != null) {
            m79Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        l79 l79Var = this.b;
        if (l79Var != null) {
            l79Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        l79 l79Var = this.b;
        if (l79Var != null) {
            l79Var.O(true, f);
        }
    }

    public void c() {
    }
}
