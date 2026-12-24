package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class lka {
    public static final gk9 d;
    public static final gk9 e;
    public static final gk9 f;
    public static final gk9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        d = gk9Var;
        e = lv5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        i9f.a(7, objArr);
        f = lv5.o(7, objArr);
        g = gk9Var;
        String str = spc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public lka(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        uaf.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof lka) {
            lka lkaVar = (lka) obj;
            if (this.a == lkaVar.a && TextUtils.equals(this.b, lkaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public lka(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
