package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class sa9 extends ImageView {
    public HashMap a;
    public pa9 b;
    public qa9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.stop();
        }
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        pa9 pa9Var = this.b;
        if (pa9Var != null && pa9Var.m0) {
            return true;
        }
        return false;
    }

    public final void d() {
        pa9 pa9Var = this.b;
        if (pa9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (pa9Var != null) {
                    pa9Var.start();
                }
                qa9 qa9Var = this.c;
                if (qa9Var != null) {
                    qa9Var.u0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new pa9(i, nm.M(i2), nm.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public pa9 getAnimatedDrawable() {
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
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.M(i, str);
        }
    }

    public final void i() {
        pa9 pa9Var = this.b;
        if (pa9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (pa9Var != null) {
                    pa9Var.stop();
                }
                qa9 qa9Var = this.c;
                if (qa9Var != null) {
                    qa9Var.v0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.H();
            if (this.f) {
                this.c.u0(false);
            }
        }
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.stop();
        }
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.J();
        }
    }

    public void setAnimation(pa9 pa9Var) {
        if (this.b == pa9Var) {
            return;
        }
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.J();
            this.c = null;
        }
        this.b = pa9Var;
        pa9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                pa9 pa9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                pa9Var2.s.put((String) entry.getKey(), num);
                pa9Var2.C();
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
        qa9 qa9Var = this.c;
        if (qa9Var != null) {
            qa9Var.k0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        pa9 pa9Var = this.b;
        if (pa9Var != null) {
            pa9Var.P(true, f);
        }
    }

    public void c() {
    }
}
