package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class s04 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public s04(oo3 oo3Var, int i, int i2, int i3, String str) {
        this.f = oo3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        rk7 rk7Var = (rk7) ((rk7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (rk7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = rk7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (rk7Var != null) {
                this.e = rk7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                rk7 rk7Var2 = (rk7) this.e;
                if (rk7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (rk7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = rk7Var2;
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
        s04 s04Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                s04Var = this;
                s04Var.e = new zvc(s04Var, this.a, this.b, this.c, (String) this.d);
            } else {
                s04Var = this;
                s04Var.e = new awc(s04Var, s04Var.a, s04Var.b, s04Var.c);
            }
        } else {
            s04Var = this;
        }
        return (VolumeProvider) s04Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (rk7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        ok7 b = ((rk7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public s04(rk7 rk7Var) {
        this.a = (byte) 1;
        this.d = rk7Var;
        this.e = rk7Var;
    }
}
