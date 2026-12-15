package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class m14 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public m14(jp3 jp3Var, int i, int i2, int i3, String str) {
        this.f = jp3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        nm7 nm7Var = (nm7) ((nm7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (nm7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = nm7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (nm7Var != null) {
                this.e = nm7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                nm7 nm7Var2 = (nm7) this.e;
                if (nm7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (nm7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = nm7Var2;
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
        m14 m14Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                m14Var = this;
                m14Var.e = new kyc(m14Var, this.a, this.b, this.c, (String) this.d);
            } else {
                m14Var = this;
                m14Var.e = new lyc(m14Var, m14Var.a, m14Var.b, m14Var.c);
            }
        } else {
            m14Var = this;
        }
        return (VolumeProvider) m14Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (nm7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        km7 b = ((nm7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public m14(nm7 nm7Var) {
        this.a = (byte) 1;
        this.d = nm7Var;
        this.e = nm7Var;
    }
}
