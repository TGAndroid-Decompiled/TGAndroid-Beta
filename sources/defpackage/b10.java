package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class b10 {
    public final ilb a;
    public final Handler b;
    public e94 c;
    public o00 d;
    public byte f;
    public e10 h;
    public float g = 1.0f;
    public byte e = 0;

    public b10(Context context, Looper looper, e94 e94Var) {
        this.a = i6f.a(new z00(context, (byte) 0));
        this.c = e94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            h10.a((AudioManager) this.a.get(), this.h);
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
                e94 e94Var = this.c;
                if (e94Var != null) {
                    e94Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        c10 c10Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    e10 e10Var = this.h;
                    if (e10Var == null) {
                        if (e10Var == null) {
                            ?? obj = new Object();
                            o00 o00Var = o00.i;
                            obj.a = b;
                            c10Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = e10Var.a;
                            c10Var = obj2;
                        }
                        o00 o00Var2 = this.d;
                        if (o00Var2 != null && o00Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        o00Var2.getClass();
                        this.h = new e10(c10Var.a, new y00(this, (byte) 0), this.b, o00Var2, z2, true);
                    }
                    int i2 = h10.i((AudioManager) this.a.get(), this.h);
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
