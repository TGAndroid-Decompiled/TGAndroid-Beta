package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
public final class tz3 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public tz3(wn3 wn3Var, int i, int i2, int i3, String str) {
        this.f = wn3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        ei7 ei7Var = (ei7) ((ei7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a != 2) {
            if (ei7Var == null) {
                c();
            } else {
                this.a = (byte) 2;
                this.e = ei7Var;
                this.c = 1;
                i2 = i3;
            }
        } else {
            if (ei7Var != null) {
                this.e = ei7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                ei7 ei7Var2 = (ei7) this.e;
                if (ei7Var2.b != null) {
                    i3 = 3;
                    if (this.c == 1) {
                        if (d()) {
                            this.f = (ei7) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f = ei7Var2;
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
        tz3 tz3Var;
        if (((VolumeProvider) this.e) == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                tz3Var = this;
                tz3Var.e = new krc(tz3Var, this.a, this.b, this.c, (String) this.d);
            } else {
                tz3Var = this;
                tz3Var.e = new lrc(tz3Var, tz3Var.a, tz3Var.b, tz3Var.c);
            }
        } else {
            tz3Var = this;
        }
        return (VolumeProvider) tz3Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (ei7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        bi7 b = ((ei7) this.e).b.b();
        int a = b.a(6);
        if ((a != 0 && b.b.get(a + b.a) != 0) || this.b == 65039) {
            return true;
        }
        return false;
    }

    public tz3(ei7 ei7Var) {
        this.a = (byte) 1;
        this.d = ei7Var;
        this.e = ei7Var;
    }
}
