package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class g10 {
    public final dnb a;
    public final Handler b;
    public h94 c;
    public t00 d;
    public byte f;
    public j10 h;
    public float g = 1.0f;
    public byte e = 0;

    public g10(Context context, Looper looper, h94 h94Var) {
        this.a = g8f.a(new e10(context, (byte) 0));
        this.c = h94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            m10.a((AudioManager) this.a.get(), this.h);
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
                h94 h94Var = this.c;
                if (h94Var != null) {
                    h94Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        h10 h10Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    j10 j10Var = this.h;
                    if (j10Var == null) {
                        if (j10Var == null) {
                            ?? obj = new Object();
                            t00 t00Var = t00.i;
                            obj.a = b;
                            h10Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = j10Var.a;
                            h10Var = obj2;
                        }
                        t00 t00Var2 = this.d;
                        if (t00Var2 != null && t00Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        t00Var2.getClass();
                        this.h = new j10(h10Var.a, new d10(this, (byte) 0), this.b, t00Var2, z2, true);
                    }
                    int i2 = m10.i((AudioManager) this.a.get(), this.h);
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
