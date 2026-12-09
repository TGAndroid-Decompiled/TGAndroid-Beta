package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class la9 extends ImageView {
    public HashMap a;
    public ia9 b;
    public ja9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        ia9 ia9Var = this.b;
        if (ia9Var != null) {
            ia9Var.stop();
        }
        ja9 ja9Var = this.c;
        if (ja9Var != null) {
            ja9Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        ia9 ia9Var = this.b;
        if (ia9Var != null && ia9Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        ia9 ia9Var = this.b;
        if (ia9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (ia9Var != null) {
                    ia9Var.start();
                }
                ja9 ja9Var = this.c;
                if (ja9Var != null) {
                    ja9Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new ia9(i, bm.M(i2), bm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public ia9 getAnimatedDrawable() {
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
        ia9 ia9Var = this.b;
        if (ia9Var != null) {
            ia9Var.M(i, str);
        }
    }

    public final void i() {
        ia9 ia9Var = this.b;
        if (ia9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (ia9Var != null) {
                    ia9Var.stop();
                }
                ja9 ja9Var = this.c;
                if (ja9Var != null) {
                    ja9Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        ja9 ja9Var = this.c;
        if (ja9Var != null) {
            ja9Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        ia9 ia9Var = this.b;
        if (ia9Var != null) {
            ia9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        ia9 ia9Var = this.b;
        if (ia9Var != null) {
            ia9Var.stop();
        }
        ja9 ja9Var = this.c;
        if (ja9Var != null) {
            ja9Var.K();
        }
    }

    public void setAnimation(ia9 ia9Var) {
        if (this.b == ia9Var) {
            return;
        }
        ja9 ja9Var = this.c;
        if (ja9Var != null) {
            ja9Var.K();
            this.c = null;
        }
        this.b = ia9Var;
        ia9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                ia9 ia9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                ia9Var2.s.put((String) entry.getKey(), num);
                ia9Var2.C();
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
        ja9 ja9Var = this.c;
        if (ja9Var != null) {
            ja9Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        ia9 ia9Var = this.b;
        if (ia9Var != null) {
            ia9Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        ia9 ia9Var = this.b;
        if (ia9Var != null) {
            ia9Var.P(true, f);
        }
    }

    public void c() {
    }
}
