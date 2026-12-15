package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class db9 extends ImageView {
    public HashMap a;
    public ab9 b;
    public bb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.stop();
        }
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        ab9 ab9Var = this.b;
        if (ab9Var != null && ab9Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        ab9 ab9Var = this.b;
        if (ab9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (ab9Var != null) {
                    ab9Var.start();
                }
                bb9 bb9Var = this.c;
                if (bb9Var != null) {
                    bb9Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new ab9(i, bm.M(i2), bm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public ab9 getAnimatedDrawable() {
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
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.M(i, str);
        }
    }

    public final void i() {
        ab9 ab9Var = this.b;
        if (ab9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (ab9Var != null) {
                    ab9Var.stop();
                }
                bb9 bb9Var = this.c;
                if (bb9Var != null) {
                    bb9Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.stop();
        }
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.K();
        }
    }

    public void setAnimation(ab9 ab9Var) {
        if (this.b == ab9Var) {
            return;
        }
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.K();
            this.c = null;
        }
        this.b = ab9Var;
        ab9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                ab9 ab9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                ab9Var2.s.put((String) entry.getKey(), num);
                ab9Var2.C();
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
        bb9 bb9Var = this.c;
        if (bb9Var != null) {
            bb9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        ab9 ab9Var = this.b;
        if (ab9Var != null) {
            ab9Var.P(true, f);
        }
    }

    public void c() {
    }
}
