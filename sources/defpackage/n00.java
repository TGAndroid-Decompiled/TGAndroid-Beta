package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class n00 {
    public final pkb a;
    public final Handler b;
    public i84 c;
    public a00 d;
    public byte f;
    public q00 h;
    public float g = 1.0f;
    public byte e = 0;

    public n00(Context context, Looper looper, i84 i84Var) {
        this.a = k5f.a(new l00(context, (byte) 0));
        this.c = i84Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            t00.a((AudioManager) this.a.get(), this.h);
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
                i84 i84Var = this.c;
                if (i84Var != null) {
                    i84Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        o00 o00Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    q00 q00Var = this.h;
                    if (q00Var == null) {
                        if (q00Var == null) {
                            ?? obj = new Object();
                            a00 a00Var = a00.i;
                            obj.a = b;
                            o00Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = q00Var.a;
                            o00Var = obj2;
                        }
                        a00 a00Var2 = this.d;
                        if (a00Var2 != null && a00Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        a00Var2.getClass();
                        this.h = new q00(o00Var.a, new k00(this, (byte) 0), this.b, a00Var2, z2, true);
                    }
                    int i2 = t00.i((AudioManager) this.a.get(), this.h);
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
