package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class fd9 extends ImageView {
    public HashMap a;
    public cd9 b;
    public dd9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.stop();
        }
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        cd9 cd9Var = this.b;
        if (cd9Var != null && cd9Var.j0) {
            return true;
        }
        return false;
    }

    public final void d() {
        cd9 cd9Var = this.b;
        if (cd9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (cd9Var != null) {
                    cd9Var.start();
                }
                dd9 dd9Var = this.c;
                if (dd9Var != null) {
                    dd9Var.u0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new cd9(i, bm.M(i2), bm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public cd9 getAnimatedDrawable() {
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
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.M(i, str);
        }
    }

    public final void i() {
        cd9 cd9Var = this.b;
        if (cd9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (cd9Var != null) {
                    cd9Var.stop();
                }
                dd9 dd9Var = this.c;
                if (dd9Var != null) {
                    dd9Var.v0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.stop();
        }
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.J();
        }
    }

    public void setAnimation(cd9 cd9Var) {
        if (this.b == cd9Var) {
            return;
        }
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.J();
            this.c = null;
        }
        this.b = cd9Var;
        cd9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                cd9 cd9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                cd9Var2.s.put((String) entry.getKey(), num);
                cd9Var2.C();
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
        dd9 dd9Var = this.c;
        if (dd9Var != null) {
            dd9Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.s0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        cd9 cd9Var = this.b;
        if (cd9Var != null) {
            cd9Var.P(true, f);
        }
    }

    public void c() {
    }
}
