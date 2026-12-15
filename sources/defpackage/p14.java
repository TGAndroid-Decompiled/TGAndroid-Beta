package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class p14 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public p14(lp3 lp3Var, int i, int i2, int i3, String str) {
        this.f = lp3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        rm7 rm7Var = (rm7) ((rm7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (rm7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = rm7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (rm7Var != null) {
                this.e = rm7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                rm7 rm7Var2 = (rm7) this.e;
                if (rm7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (rm7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = rm7Var2;
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        p14 p14Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                p14Var = this;
                p14Var.e = new vyc(p14Var, this.a, this.b, this.c, (String) this.d);
            } else {
                p14Var = this;
                p14Var.e = new wyc(p14Var, p14Var.a, p14Var.b, p14Var.c);
            }
        } else {
            p14Var = this;
        }
        return (VolumeProvider) p14Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (rm7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        om7 b = ((rm7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public p14(rm7 rm7Var) {
        this.a = (byte) 1;
        this.d = rm7Var;
        this.e = rm7Var;
    }
}
