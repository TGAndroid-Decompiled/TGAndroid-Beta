package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class r04 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public r04(no3 no3Var, int i, int i2, int i3, String str) {
        this.f = no3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        fk7 fk7Var = (fk7) ((fk7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (fk7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = fk7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (fk7Var != null) {
                this.e = fk7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                fk7 fk7Var2 = (fk7) this.e;
                if (fk7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (fk7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = fk7Var2;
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
        r04 r04Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                r04Var = this;
                r04Var.e = new juc(r04Var, this.a, this.b, this.c, (String) this.d);
            } else {
                r04Var = this;
                r04Var.e = new kuc(r04Var, r04Var.a, r04Var.b, r04Var.c);
            }
        } else {
            r04Var = this;
        }
        return (VolumeProvider) r04Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (fk7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        ck7 b = ((fk7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public r04(fk7 fk7Var) {
        this.a = (byte) 1;
        this.d = fk7Var;
        this.e = fk7Var;
    }
}
