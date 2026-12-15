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
        tm7 tm7Var = (tm7) ((tm7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (tm7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = tm7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (tm7Var != null) {
                this.e = tm7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                tm7 tm7Var2 = (tm7) this.e;
                if (tm7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (tm7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = tm7Var2;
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
                p14Var.e = new xyc(p14Var, this.a, this.b, this.c, (String) this.d);
            } else {
                p14Var = this;
                p14Var.e = new yyc(p14Var, p14Var.a, p14Var.b, p14Var.c);
            }
        } else {
            p14Var = this;
        }
        return (VolumeProvider) p14Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (tm7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        qm7 b = ((tm7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public p14(tm7 tm7Var) {
        this.a = (byte) 1;
        this.d = tm7Var;
        this.e = tm7Var;
    }
}
