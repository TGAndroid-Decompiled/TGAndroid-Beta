package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class vra {
    public static final tq9 d;
    public static final tq9 e;
    public static final tq9 f;
    public static final tq9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        d = tq9Var;
        e = t06.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        u2h.a(7, objArr);
        f = t06.o(7, objArr);
        g = tq9Var;
        String str = ghe.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public vra(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof vra) {
            vra vraVar = (vra) obj;
            if (this.a == vraVar.a && TextUtils.equals(this.b, vraVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public vra(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
