package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class eea {
    public static final ce9 d;
    public static final ce9 e;
    public static final ce9 f;
    public static final ce9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        d = ce9Var;
        e = pr5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        n0f.a(7, objArr);
        f = pr5.o(7, objArr);
        g = ce9Var;
        String str = jhc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public eea(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        x1f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof eea) {
            eea eeaVar = (eea) obj;
            if (this.a == eeaVar.a && TextUtils.equals(this.b, eeaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public eea(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
