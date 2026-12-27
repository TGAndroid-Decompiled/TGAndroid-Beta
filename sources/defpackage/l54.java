package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class l54 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public l54(t63 t63Var, int i, int i2, int i3, String str) {
        this.f = t63Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        st7 st7Var = (st7) ((st7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (st7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = st7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (st7Var != null) {
                this.e = st7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                st7 st7Var2 = (st7) this.e;
                if (st7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (st7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = st7Var2;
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
        l54 l54Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                l54Var = this;
                l54Var.e = new zue(l54Var, this.a, this.b, this.c, (String) this.d);
            } else {
                l54Var = this;
                l54Var.e = new ave(l54Var, l54Var.a, l54Var.b, l54Var.c);
            }
        } else {
            l54Var = this;
        }
        return (VolumeProvider) l54Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (st7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        pt7 b = ((st7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public l54(st7 st7Var) {
        this.a = (byte) 1;
        this.d = st7Var;
        this.e = st7Var;
    }
}
