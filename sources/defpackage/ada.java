package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class ada {
    public static final yc9 d;
    public static final yc9 e;
    public static final yc9 f;
    public static final yc9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        d = yc9Var;
        e = sq5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        jze.a(7, objArr);
        f = sq5.o(7, objArr);
        g = yc9Var;
        String str = egc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public ada(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof ada) {
            ada adaVar = (ada) obj;
            if (this.a == adaVar.a && TextUtils.equals(this.b, adaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public ada(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
