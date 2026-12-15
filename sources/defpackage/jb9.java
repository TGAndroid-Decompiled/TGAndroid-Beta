package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class jb9 extends ImageView {
    public HashMap a;
    public gb9 b;
    public hb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.stop();
        }
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        gb9 gb9Var = this.b;
        if (gb9Var != null && gb9Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        gb9 gb9Var = this.b;
        if (gb9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (gb9Var != null) {
                    gb9Var.start();
                }
                hb9 hb9Var = this.c;
                if (hb9Var != null) {
                    hb9Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new gb9(i, bm.M(i2), bm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public gb9 getAnimatedDrawable() {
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
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.M(i, str);
        }
    }

    public final void i() {
        gb9 gb9Var = this.b;
        if (gb9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (gb9Var != null) {
                    gb9Var.stop();
                }
                hb9 hb9Var = this.c;
                if (hb9Var != null) {
                    hb9Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.stop();
        }
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.K();
        }
    }

    public void setAnimation(gb9 gb9Var) {
        if (this.b == gb9Var) {
            return;
        }
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.K();
            this.c = null;
        }
        this.b = gb9Var;
        gb9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                gb9 gb9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                gb9Var2.s.put((String) entry.getKey(), num);
                gb9Var2.C();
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
        hb9 hb9Var = this.c;
        if (hb9Var != null) {
            hb9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        gb9 gb9Var = this.b;
        if (gb9Var != null) {
            gb9Var.P(true, f);
        }
    }

    public void c() {
    }
}
