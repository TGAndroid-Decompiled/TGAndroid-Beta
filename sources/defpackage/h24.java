package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class h24 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public h24(int i, int i2, int i3, bl2 bl2Var, String str) {
        this.f = bl2Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        pm7 pm7Var = (pm7) ((pm7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (pm7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = pm7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (pm7Var != null) {
                this.e = pm7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                pm7 pm7Var2 = (pm7) this.e;
                if (pm7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (pm7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = pm7Var2;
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
        h24 h24Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                h24Var = this;
                h24Var.e = new llf(h24Var, this.a, this.b, this.c, (String) this.d);
            } else {
                h24Var = this;
                h24Var.e = new mlf(h24Var, h24Var.a, h24Var.b, h24Var.c);
            }
        } else {
            h24Var = this;
        }
        return (VolumeProvider) h24Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (pm7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        mm7 b = ((pm7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public h24(pm7 pm7Var) {
        this.a = (byte) 1;
        this.d = pm7Var;
        this.e = pm7Var;
    }
}
