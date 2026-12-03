package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class a10 {
    public final hlb a;
    public final Handler b;
    public d94 c;
    public n00 d;
    public byte f;
    public d10 h;
    public float g = 1.0f;
    public byte e = 0;

    public a10(Context context, Looper looper, d94 d94Var) {
        this.a = i6f.a(new y00(context, (byte) 0));
        this.c = d94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            g10.a((AudioManager) this.a.get(), this.h);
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
                d94 d94Var = this.c;
                if (d94Var != null) {
                    d94Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        b10 b10Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    d10 d10Var = this.h;
                    if (d10Var == null) {
                        if (d10Var == null) {
                            ?? obj = new Object();
                            n00 n00Var = n00.i;
                            obj.a = b;
                            b10Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = d10Var.a;
                            b10Var = obj2;
                        }
                        n00 n00Var2 = this.d;
                        if (n00Var2 != null && n00Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        n00Var2.getClass();
                        this.h = new d10(b10Var.a, new x00(this, (byte) 0), this.b, n00Var2, z2, true);
                    }
                    int i2 = g10.i((AudioManager) this.a.get(), this.h);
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
