package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class nha {
    public static final oh9 d;
    public static final oh9 e;
    public static final oh9 f;
    public static final oh9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        d = oh9Var;
        e = dv5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        oth.a(7, objArr);
        f = dv5.o(7, objArr);
        g = oh9Var;
        String str = t7f.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public nha(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        evh.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof nha) {
            nha nhaVar = (nha) obj;
            if (this.a == nhaVar.a && TextUtils.equals(this.b, nhaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public nha(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
