package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class lc9 extends ImageView {
    public HashMap a;
    public ic9 b;
    public jc9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.stop();
        }
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        ic9 ic9Var = this.b;
        if (ic9Var != null && ic9Var.m0) {
            return true;
        }
        return false;
    }

    public final void d() {
        ic9 ic9Var = this.b;
        if (ic9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (ic9Var != null) {
                    ic9Var.start();
                }
                jc9 jc9Var = this.c;
                if (jc9Var != null) {
                    jc9Var.u0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new ic9(i, nm.M(i2), nm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public ic9 getAnimatedDrawable() {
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
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.M(i, str);
        }
    }

    public final void i() {
        ic9 ic9Var = this.b;
        if (ic9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (ic9Var != null) {
                    ic9Var.stop();
                }
                jc9 jc9Var = this.c;
                if (jc9Var != null) {
                    jc9Var.v0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.stop();
        }
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.J();
        }
    }

    public void setAnimation(ic9 ic9Var) {
        if (this.b == ic9Var) {
            return;
        }
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.J();
            this.c = null;
        }
        this.b = ic9Var;
        ic9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                ic9 ic9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                ic9Var2.s.put((String) entry.getKey(), num);
                ic9Var2.C();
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
        jc9 jc9Var = this.c;
        if (jc9Var != null) {
            jc9Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        ic9 ic9Var = this.b;
        if (ic9Var != null) {
            ic9Var.P(true, f);
        }
    }

    public void c() {
    }
}
