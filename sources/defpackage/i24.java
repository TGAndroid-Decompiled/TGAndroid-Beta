package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class i24 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public i24(int i, int i2, int i3, cl2 cl2Var, String str) {
        this.f = cl2Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        un7 un7Var = (un7) ((un7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (un7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = un7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (un7Var != null) {
                this.e = un7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                un7 un7Var2 = (un7) this.e;
                if (un7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (un7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = un7Var2;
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
        i24 i24Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                i24Var = this;
                i24Var.e = new fpf(i24Var, this.a, this.b, this.c, (String) this.d);
            } else {
                i24Var = this;
                i24Var.e = new gpf(i24Var, i24Var.a, i24Var.b, i24Var.c);
            }
        } else {
            i24Var = this;
        }
        return (VolumeProvider) i24Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (un7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        rn7 b = ((un7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public i24(un7 un7Var) {
        this.a = (byte) 1;
        this.d = un7Var;
        this.e = un7Var;
    }
}
