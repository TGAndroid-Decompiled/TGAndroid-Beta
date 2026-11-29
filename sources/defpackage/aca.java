package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class aca {
    public static final bc9 d;
    public static final bc9 e;
    public static final bc9 f;
    public static final bc9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        d = bc9Var;
        e = kq5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        bye.a(7, objArr);
        f = kq5.o(7, objArr);
        g = bc9Var;
        String str = ifc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public aca(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        kze.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof aca) {
            aca acaVar = (aca) obj;
            if (this.a == acaVar.a && TextUtils.equals(this.b, acaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public aca(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
