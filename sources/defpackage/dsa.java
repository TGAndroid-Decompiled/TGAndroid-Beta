package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class dsa {
    public static final zq9 d;
    public static final zq9 e;
    public static final zq9 f;
    public static final zq9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        d = zq9Var;
        e = b16.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        ljf.a(7, objArr);
        f = b16.o(7, objArr);
        g = zq9Var;
        String str = ayc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public dsa(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        alf.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
        this.a = i2;
        this.b = "";
        this.c = Bundle.EMPTY;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt(h, this.a);
        bundle.putString(i, this.b);
        bundle.putBundle(j, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dsa) {
            dsa dsaVar = (dsa) obj;
            if (this.a == dsaVar.a && TextUtils.equals(this.b, dsaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public dsa(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
