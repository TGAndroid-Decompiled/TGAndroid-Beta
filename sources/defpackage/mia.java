package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class mia {
    public static final ii9 d;
    public static final ii9 e;
    public static final ii9 f;
    public static final ii9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        d = ii9Var;
        e = yu5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        b6f.a(7, objArr);
        f = yu5.o(7, objArr);
        g = ii9Var;
        String str = nmc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public mia(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof mia) {
            mia miaVar = (mia) obj;
            if (this.a == miaVar.a && TextUtils.equals(this.b, miaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public mia(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
