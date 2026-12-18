package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class k44 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public k44(re3 re3Var, int i, int i2, int i3, String str) {
        this.f = re3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        ks7 ks7Var = (ks7) ((ks7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (ks7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = ks7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (ks7Var != null) {
                this.e = ks7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                ks7 ks7Var2 = (ks7) this.e;
                if (ks7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (ks7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = ks7Var2;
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
        k44 k44Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                k44Var = this;
                k44Var.e = new g9d(k44Var, this.a, this.b, this.c, (String) this.d);
            } else {
                k44Var = this;
                k44Var.e = new h9d(k44Var, k44Var.a, k44Var.b, k44Var.c);
            }
        } else {
            k44Var = this;
        }
        return (VolumeProvider) k44Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (ks7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        hs7 b = ((ks7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public k44(ks7 ks7Var) {
        this.a = (byte) 1;
        this.d = ks7Var;
        this.e = ks7Var;
    }
}
