package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class tj9 extends ImageView {
    public HashMap a;
    public qj9 b;
    public rj9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.stop();
        }
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        qj9 qj9Var = this.b;
        if (qj9Var != null && qj9Var.m0) {
            return true;
        }
        return false;
    }

    public final void d() {
        qj9 qj9Var = this.b;
        if (qj9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (qj9Var != null) {
                    qj9Var.start();
                }
                rj9 rj9Var = this.c;
                if (rj9Var != null) {
                    rj9Var.v0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new qj9(i, an.M(i2), an.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public qj9 getAnimatedDrawable() {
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
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.M(i, str);
        }
    }

    public final void i() {
        qj9 qj9Var = this.b;
        if (qj9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (qj9Var != null) {
                    qj9Var.stop();
                }
                rj9 rj9Var = this.c;
                if (rj9Var != null) {
                    rj9Var.w0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.H();
            if (this.f) {
                this.c.v0(false);
            }
        }
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.stop();
        }
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.J();
        }
    }

    public void setAnimation(qj9 qj9Var) {
        if (this.b == qj9Var) {
            return;
        }
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.J();
            this.c = null;
        }
        this.b = qj9Var;
        qj9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                qj9 qj9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                qj9Var2.s.put((String) entry.getKey(), num);
                qj9Var2.C();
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
        rj9 rj9Var = this.c;
        if (rj9Var != null) {
            rj9Var.l0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        qj9 qj9Var = this.b;
        if (qj9Var != null) {
            qj9Var.P(true, f);
        }
    }

    public void c() {
    }
}
