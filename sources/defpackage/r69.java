package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class r69 extends ImageView {
    public HashMap a;
    public o69 b;
    public p69 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        o69 o69Var = this.b;
        if (o69Var != null) {
            o69Var.stop();
        }
        p69 p69Var = this.c;
        if (p69Var != null) {
            p69Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        o69 o69Var = this.b;
        if (o69Var != null && o69Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        o69 o69Var = this.b;
        if (o69Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (o69Var != null) {
                    o69Var.start();
                }
                p69 p69Var = this.c;
                if (p69Var != null) {
                    p69Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new o69(i, gl.M(i2), gl.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r69.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public o69 getAnimatedDrawable() {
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
        o69 o69Var = this.b;
        if (o69Var != null) {
            o69Var.L(i, str);
        }
    }

    public final void i() {
        o69 o69Var = this.b;
        if (o69Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (o69Var != null) {
                    o69Var.stop();
                }
                p69 p69Var = this.c;
                if (p69Var != null) {
                    p69Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        p69 p69Var = this.c;
        if (p69Var != null) {
            p69Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        o69 o69Var = this.b;
        if (o69Var != null) {
            o69Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        o69 o69Var = this.b;
        if (o69Var != null) {
            o69Var.stop();
        }
        p69 p69Var = this.c;
        if (p69Var != null) {
            p69Var.K();
        }
    }

    public void setAnimation(o69 o69Var) {
        if (this.b == o69Var) {
            return;
        }
        p69 p69Var = this.c;
        if (p69Var != null) {
            p69Var.K();
            this.c = null;
        }
        this.b = o69Var;
        o69Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                o69 o69Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                o69Var2.s.put((String) entry.getKey(), num);
                o69Var2.B();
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
        p69 p69Var = this.c;
        if (p69Var != null) {
            p69Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        o69 o69Var = this.b;
        if (o69Var != null) {
            o69Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        o69 o69Var = this.b;
        if (o69Var != null) {
            o69Var.O(true, f);
        }
    }

    public void c() {
    }
}
