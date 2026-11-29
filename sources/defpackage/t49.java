package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class t49 extends ImageView {
    public HashMap a;
    public q49 b;
    public r49 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.stop();
        }
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        q49 q49Var = this.b;
        if (q49Var != null && q49Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        q49 q49Var = this.b;
        if (q49Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (q49Var != null) {
                    q49Var.start();
                }
                r49 r49Var = this.c;
                if (r49Var != null) {
                    r49Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new q49(i, hm.L(i2), hm.L(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t49.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public q49 getAnimatedDrawable() {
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
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.L(i, str);
        }
    }

    public final void i() {
        q49 q49Var = this.b;
        if (q49Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (q49Var != null) {
                    q49Var.stop();
                }
                r49 r49Var = this.c;
                if (r49Var != null) {
                    r49Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.stop();
        }
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.K();
        }
    }

    public void setAnimation(q49 q49Var) {
        if (this.b == q49Var) {
            return;
        }
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.K();
            this.c = null;
        }
        this.b = q49Var;
        q49Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                q49 q49Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                q49Var2.s.put((String) entry.getKey(), num);
                q49Var2.B();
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
        r49 r49Var = this.c;
        if (r49Var != null) {
            r49Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        q49 q49Var = this.b;
        if (q49Var != null) {
            q49Var.O(true, f);
        }
    }

    public void c() {
    }
}
