package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class o04 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public o04(int i, int i2, int i3, oh2 oh2Var, String str) {
        this.f = oh2Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        oj7 oj7Var = (oj7) ((oj7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (oj7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = oj7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (oj7Var != null) {
                this.e = oj7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                oj7 oj7Var2 = (oj7) this.e;
                if (oj7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (oj7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = oj7Var2;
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
        o04 o04Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                o04Var = this;
                o04Var.e = new ixf(o04Var, this.a, this.b, this.c, (String) this.d);
            } else {
                o04Var = this;
                o04Var.e = new jxf(o04Var, o04Var.a, o04Var.b, o04Var.c);
            }
        } else {
            o04Var = this;
        }
        return (VolumeProvider) o04Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (oj7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        lj7 b = ((oj7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public o04(oj7 oj7Var) {
        this.a = (byte) 1;
        this.d = oj7Var;
        this.e = oj7Var;
    }
}
