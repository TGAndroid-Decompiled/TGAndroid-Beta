package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class az3 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public az3(cn3 cn3Var, int i, int i2, int i3, String str) {
        this.f = cn3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        li7 li7Var = (li7) ((li7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (li7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = li7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (li7Var != null) {
                this.e = li7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                li7 li7Var2 = (li7) this.e;
                if (li7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (li7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = li7Var2;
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
        az3 az3Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                az3Var = this;
                az3Var.e = new ksc(az3Var, this.a, this.b, this.c, (String) this.d);
            } else {
                az3Var = this;
                az3Var.e = new lsc(az3Var, az3Var.a, az3Var.b, az3Var.c);
            }
        } else {
            az3Var = this;
        }
        return (VolumeProvider) az3Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (li7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        ii7 b = ((li7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public az3(li7 li7Var) {
        this.a = (byte) 1;
        this.d = li7Var;
        this.e = li7Var;
    }
}
