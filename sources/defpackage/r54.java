package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class r54 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public r54(b73 b73Var, int i, int i2, int i3, String str) {
        this.f = b73Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        wt7 wt7Var = (wt7) ((wt7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (wt7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = wt7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (wt7Var != null) {
                this.e = wt7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                wt7 wt7Var2 = (wt7) this.e;
                if (wt7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (wt7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = wt7Var2;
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
        r54 r54Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                r54Var = this;
                r54Var.e = new sbd(r54Var, this.a, this.b, this.c, (String) this.d);
            } else {
                r54Var = this;
                r54Var.e = new tbd(r54Var, r54Var.a, r54Var.b, r54Var.c);
            }
        } else {
            r54Var = this;
        }
        return (VolumeProvider) r54Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (wt7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        tt7 b = ((wt7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public r54(wt7 wt7Var) {
        this.a = (byte) 1;
        this.d = wt7Var;
        this.e = wt7Var;
    }
}
