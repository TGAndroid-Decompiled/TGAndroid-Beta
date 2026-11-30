package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class uba {
    public static final rb9 d;
    public static final rb9 e;
    public static final rb9 f;
    public static final rb9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        d = rb9Var;
        e = op5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        pxe.a(7, objArr);
        f = op5.o(7, objArr);
        g = rb9Var;
        String str = xec.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public uba(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        yye.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof uba) {
            uba ubaVar = (uba) obj;
            if (this.a == ubaVar.a && TextUtils.equals(this.b, ubaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public uba(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
