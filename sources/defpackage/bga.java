package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class bga {
    public static final yf9 d;
    public static final yf9 e;
    public static final yf9 f;
    public static final yf9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        d = yf9Var;
        e = rs5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        e3f.a(7, objArr);
        f = rs5.o(7, objArr);
        g = yf9Var;
        String str = wjc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public bga(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof bga) {
            bga bgaVar = (bga) obj;
            if (this.a == bgaVar.a && TextUtils.equals(this.b, bgaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public bga(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
