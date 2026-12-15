package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class k10 {
    public final gpb a;
    public final Handler b;
    public y94 c;
    public y00 d;
    public byte f;
    public n10 h;
    public float g = 1.0f;
    public byte e = 0;

    public k10(Context context, Looper looper, y94 y94Var) {
        this.a = naf.a(new j10(context, (byte) 0));
        this.c = y94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            q10.a((AudioManager) this.a.get(), this.h);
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
                y94 y94Var = this.c;
                if (y94Var != null) {
                    y94Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        l10 l10Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    n10 n10Var = this.h;
                    if (n10Var == null) {
                        if (n10Var == null) {
                            ?? obj = new Object();
                            y00 y00Var = y00.i;
                            obj.a = b;
                            l10Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = n10Var.a;
                            l10Var = obj2;
                        }
                        y00 y00Var2 = this.d;
                        if (y00Var2 != null && y00Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        y00Var2.getClass();
                        this.h = new n10(l10Var.a, new i10(this, (byte) 0), this.b, y00Var2, z2, true);
                    }
                    int i2 = q10.i((AudioManager) this.a.get(), this.h);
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
