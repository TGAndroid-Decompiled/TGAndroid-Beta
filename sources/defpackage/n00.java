package defpackage;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
public final class n00 {
    public static final n00 i = new n00(0, 0, 1, 1, false, 0, true);
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public AudioAttributes h;

    static {
        String str = hic.a;
        j = "0";
        k = "1";
        l = "2";
        m = "3";
        n = "4";
        o = "5";
        p = "6";
    }

    public n00(int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = z;
        this.g = z2;
    }

    public static n00 a(Bundle bundle) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = j;
        boolean z = false;
        if (bundle.containsKey(str)) {
            i2 = bundle.getInt(str);
        } else {
            i2 = 0;
        }
        String str2 = k;
        if (bundle.containsKey(str2)) {
            i3 = bundle.getInt(str2);
        } else {
            i3 = 0;
        }
        String str3 = l;
        boolean z2 = true;
        if (bundle.containsKey(str3)) {
            i4 = bundle.getInt(str3);
        } else {
            i4 = 1;
        }
        String str4 = m;
        if (bundle.containsKey(str4)) {
            i5 = bundle.getInt(str4);
        } else {
            i5 = 1;
        }
        String str5 = n;
        if (bundle.containsKey(str5)) {
            i6 = bundle.getInt(str5);
        } else {
            i6 = 0;
        }
        String str6 = o;
        if (bundle.containsKey(str6)) {
            z = bundle.getBoolean(str6);
        }
        boolean z3 = z;
        String str7 = p;
        if (bundle.containsKey(str7)) {
            z2 = bundle.getBoolean(str7);
        }
        return new n00(i2, i3, i4, i5, z3, i6, z2);
    }

    public final AudioAttributes b() {
        AudioAttributes audioAttributes = this.h;
        if (audioAttributes == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.a).setFlags(this.b).setUsage(this.c);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                ds.p(usage, this.d);
                ds.t(usage, this.g);
            }
            if (i2 >= 32) {
                m00.b(usage, this.e);
                m00.a(usage, this.f);
            }
            AudioAttributes build = usage.build();
            this.h = build;
            return build;
        }
        return audioAttributes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n00.class == obj.getClass()) {
            n00 n00Var = (n00) obj;
            if (this.a == n00Var.a && this.b == n00Var.b && this.c == n00Var.c && this.d == n00Var.d && this.e == n00Var.e && this.f == n00Var.f && this.g == n00Var.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0);
    }
}
