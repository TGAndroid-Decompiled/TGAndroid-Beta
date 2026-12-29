package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class hja {
    public static final gj9 d;
    public static final gj9 e;
    public static final gj9 f;
    public static final gj9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        d = gj9Var;
        e = fv5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        fxh.a(7, objArr);
        f = fv5.o(7, objArr);
        g = gj9Var;
        String str = lbf.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public hja(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof hja) {
            hja hjaVar = (hja) obj;
            if (this.a == hjaVar.a && TextUtils.equals(this.b, hjaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public hja(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
