package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class hha {
    public static final mh9 d;
    public static final mh9 e;
    public static final mh9 f;
    public static final mh9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        d = mh9Var;
        e = cu5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        e4f.a(7, objArr);
        f = cu5.o(7, objArr);
        g = mh9Var;
        String str = wkc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public hha(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof hha) {
            hha hhaVar = (hha) obj;
            if (this.a == hhaVar.a && TextUtils.equals(this.b, hhaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public hha(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
