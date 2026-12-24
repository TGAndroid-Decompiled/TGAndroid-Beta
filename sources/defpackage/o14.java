package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class o14 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public o14(ue3 ue3Var, int i, int i2, int i3, String str) {
        this.f = ue3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        vn7 vn7Var = (vn7) ((vn7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (vn7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = vn7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (vn7Var != null) {
                this.e = vn7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                vn7 vn7Var2 = (vn7) this.e;
                if (vn7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (vn7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = vn7Var2;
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
        o14 o14Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                o14Var = this;
                o14Var.e = new e2d(o14Var, this.a, this.b, this.c, (String) this.d);
            } else {
                o14Var = this;
                o14Var.e = new f2d(o14Var, o14Var.a, o14Var.b, o14Var.c);
            }
        } else {
            o14Var = this;
        }
        return (VolumeProvider) o14Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (vn7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        sn7 b = ((vn7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public o14(vn7 vn7Var) {
        this.a = (byte) 1;
        this.d = vn7Var;
        this.e = vn7Var;
    }
}
