package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class n20 {
    public final ozb a;
    public final Handler b;
    public de4 c;
    public c20 d;
    public byte f;
    public q20 h;
    public float g = 1.0f;
    public byte e = 0;

    public n20(Context context, Looper looper, de4 de4Var) {
        this.a = q7h.a(new m20(context, (byte) 0));
        this.c = de4Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            z20.a((AudioManager) this.a.get(), this.h);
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
                de4 de4Var = this.c;
                if (de4Var != null) {
                    de4Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        o20 o20Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    q20 q20Var = this.h;
                    if (q20Var == null) {
                        if (q20Var == null) {
                            ?? obj = new Object();
                            c20 c20Var = c20.i;
                            obj.a = b;
                            o20Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = q20Var.a;
                            o20Var = obj2;
                        }
                        c20 c20Var2 = this.d;
                        if (c20Var2 != null && c20Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c20Var2.getClass();
                        this.h = new q20(o20Var.a, new l20(this, (byte) 0), this.b, c20Var2, z2, true);
                    }
                    int i2 = z20.i((AudioManager) this.a.get(), this.h);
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
