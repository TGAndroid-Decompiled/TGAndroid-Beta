package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class p20 {
    public final oyb a;
    public final Handler b;
    public ie4 c;
    public e20 d;
    public byte f;
    public s20 h;
    public float g = 1.0f;
    public byte e = 0;

    public p20(Context context, Looper looper, ie4 ie4Var) {
        this.a = wmf.a(new o20(context, (byte) 0));
        this.c = ie4Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            b30.a((AudioManager) this.a.get(), this.h);
        }
    }

    public final void b(int i) {
        float f;
        if (this.e != i) {
            this.e = i;
            if (i == 4) {
                f = 0.2f;
            } else {
                f = 1.0f;
            }
            if (this.g != f) {
                this.g = f;
                ie4 ie4Var = this.c;
                if (ie4Var != null) {
                    ie4Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        q20 q20Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    s20 s20Var = this.h;
                    if (s20Var == null) {
                        if (s20Var == null) {
                            ?? obj = new Object();
                            e20 e20Var = e20.i;
                            obj.a = b;
                            q20Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = s20Var.a;
                            q20Var = obj2;
                        }
                        e20 e20Var2 = this.d;
                        if (e20Var2 != null && e20Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        e20Var2.getClass();
                        this.h = new s20(q20Var.a, new n20(this, (byte) 0), this.b, e20Var2, z2, true);
                    }
                    int i2 = b30.i((AudioManager) this.a.get(), this.h);
                    if (i2 != 1 && i2 != 2) {
                        b(1);
                        return -1;
                    }
                    b(2);
                    return 1;
                }
            } else if (b2 == 1) {
                return -1;
            } else {
                if (b2 == 3) {
                    return 0;
                }
            }
            return 1;
        }
        a();
        b(0);
        return 1;
    }
}
