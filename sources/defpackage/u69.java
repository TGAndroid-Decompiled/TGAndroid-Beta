package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class u69 extends ImageView {
    public HashMap a;
    public r69 b;
    public s69 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.stop();
        }
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        r69 r69Var = this.b;
        if (r69Var != null && r69Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        r69 r69Var = this.b;
        if (r69Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (r69Var != null) {
                    r69Var.start();
                }
                s69 s69Var = this.c;
                if (s69Var != null) {
                    s69Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new r69(i, gl.M(i2), gl.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u69.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public r69 getAnimatedDrawable() {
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
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.L(i, str);
        }
    }

    public final void i() {
        r69 r69Var = this.b;
        if (r69Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (r69Var != null) {
                    r69Var.stop();
                }
                s69 s69Var = this.c;
                if (s69Var != null) {
                    s69Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.stop();
        }
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.K();
        }
    }

    public void setAnimation(r69 r69Var) {
        if (this.b == r69Var) {
            return;
        }
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.K();
            this.c = null;
        }
        this.b = r69Var;
        r69Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                r69 r69Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                r69Var2.s.put((String) entry.getKey(), num);
                r69Var2.B();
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
        s69 s69Var = this.c;
        if (s69Var != null) {
            s69Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        r69 r69Var = this.b;
        if (r69Var != null) {
            r69Var.O(true, f);
        }
    }

    public void c() {
    }
}
