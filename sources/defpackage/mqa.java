package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class mqa {
    public static final hp9 d;
    public static final hp9 e;
    public static final hp9 f;
    public static final hp9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        d = hp9Var;
        e = uz5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        ygf.a(7, objArr);
        f = uz5.o(7, objArr);
        g = hp9Var;
        String str = ovc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public mqa(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        nif.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof mqa) {
            mqa mqaVar = (mqa) obj;
            if (this.a == mqaVar.a && TextUtils.equals(this.b, mqaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public mqa(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
