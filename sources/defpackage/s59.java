package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class s59 extends ImageView {
    public HashMap a;
    public p59 b;
    public q59 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.stop();
        }
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        p59 p59Var = this.b;
        if (p59Var != null && p59Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        p59 p59Var = this.b;
        if (p59Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (p59Var != null) {
                    p59Var.start();
                }
                q59 q59Var = this.c;
                if (q59Var != null) {
                    q59Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new p59(i, hl.M(i2), hl.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s59.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public p59 getAnimatedDrawable() {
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
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.L(i, str);
        }
    }

    public final void i() {
        p59 p59Var = this.b;
        if (p59Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (p59Var != null) {
                    p59Var.stop();
                }
                q59 q59Var = this.c;
                if (q59Var != null) {
                    q59Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.stop();
        }
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.K();
        }
    }

    public void setAnimation(p59 p59Var) {
        if (this.b == p59Var) {
            return;
        }
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.K();
            this.c = null;
        }
        this.b = p59Var;
        p59Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                p59 p59Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                p59Var2.s.put((String) entry.getKey(), num);
                p59Var2.B();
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
        q59 q59Var = this.c;
        if (q59Var != null) {
            q59Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        p59 p59Var = this.b;
        if (p59Var != null) {
            p59Var.O(true, f);
        }
    }

    public void c() {
    }
}
