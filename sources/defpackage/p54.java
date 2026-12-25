package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class p54 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public p54(z63 z63Var, int i, int i2, int i3, String str) {
        this.f = z63Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        it7 it7Var = (it7) ((it7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (it7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = it7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (it7Var != null) {
                this.e = it7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                it7 it7Var2 = (it7) this.e;
                if (it7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (it7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = it7Var2;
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
        p54 p54Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                p54Var = this;
                p54Var.e = new iad(p54Var, this.a, this.b, this.c, (String) this.d);
            } else {
                p54Var = this;
                p54Var.e = new jad(p54Var, p54Var.a, p54Var.b, p54Var.c);
            }
        } else {
            p54Var = this;
        }
        return (VolumeProvider) p54Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (it7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        ft7 b = ((it7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public p54(it7 it7Var) {
        this.a = (byte) 1;
        this.d = it7Var;
        this.e = it7Var;
    }
}
