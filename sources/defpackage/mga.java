package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class mga {
    public static final ig9 d;
    public static final ig9 e;
    public static final ig9 f;
    public static final ig9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        d = ig9Var;
        e = ys5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        i3f.a(7, objArr);
        f = ys5.o(7, objArr);
        g = ig9Var;
        String str = dkc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public mga(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof mga) {
            mga mgaVar = (mga) obj;
            if (this.a == mgaVar.a && TextUtils.equals(this.b, mgaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public mga(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
