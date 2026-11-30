package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class m49 extends ImageView {
    public HashMap a;
    public j49 b;
    public k49 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.stop();
        }
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        j49 j49Var = this.b;
        if (j49Var != null && j49Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        j49 j49Var = this.b;
        if (j49Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (j49Var != null) {
                    j49Var.start();
                }
                k49 k49Var = this.c;
                if (k49Var != null) {
                    k49Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new j49(i, gl.M(i2), gl.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m49.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public j49 getAnimatedDrawable() {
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
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.L(i, str);
        }
    }

    public final void i() {
        j49 j49Var = this.b;
        if (j49Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (j49Var != null) {
                    j49Var.stop();
                }
                k49 k49Var = this.c;
                if (k49Var != null) {
                    k49Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.stop();
        }
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.K();
        }
    }

    public void setAnimation(j49 j49Var) {
        if (this.b == j49Var) {
            return;
        }
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.K();
            this.c = null;
        }
        this.b = j49Var;
        j49Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                j49 j49Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                j49Var2.s.put((String) entry.getKey(), num);
                j49Var2.B();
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
        k49 k49Var = this.c;
        if (k49Var != null) {
            k49Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        j49 j49Var = this.b;
        if (j49Var != null) {
            j49Var.O(true, f);
        }
    }

    public void c() {
    }
}
