package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class t10 {
    public final nib a;
    public final Handler b;
    public o84 c;
    public i10 d;
    public byte f;
    public w10 h;
    public float g = 1.0f;
    public byte e = 0;

    public t10(Context context, Looper looper, o84 o84Var) {
        this.a = cbi.a(new s10(context, (byte) 0));
        this.c = o84Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b != 1 && b != 0 && this.h != null) {
            f20.a((AudioManager) this.a.get(), this.h);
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
                o84 o84Var = this.c;
                if (o84Var != null) {
                    o84Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        u10 u10Var;
        boolean z2;
        if (i != 1 && (b = this.f) == 1) {
            byte b2 = this.e;
            if (z) {
                if (b2 != 2) {
                    w10 w10Var = this.h;
                    if (w10Var == null) {
                        if (w10Var == null) {
                            ?? obj = new Object();
                            i10 i10Var = i10.i;
                            obj.a = b;
                            u10Var = obj;
                        } else {
                            ?? obj2 = new Object();
                            obj2.a = w10Var.a;
                            u10Var = obj2;
                        }
                        i10 i10Var2 = this.d;
                        if (i10Var2 != null && i10Var2.a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i10Var2.getClass();
                        this.h = new w10(u10Var.a, new r10(this, (byte) 0), this.b, i10Var2, z2, true);
                    }
                    int i2 = f20.i((AudioManager) this.a.get(), this.h);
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
