package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
public final class nia {
    public static final ji9 d;
    public static final ji9 e;
    public static final ji9 f;
    public static final ji9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        d = ji9Var;
        e = zu5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        d6f.a(7, objArr);
        f = zu5.o(7, objArr);
        g = ji9Var;
        String str = pmc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public nia(int i2) {
        boolean z;
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", z);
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
        if (obj instanceof nia) {
            nia niaVar = (nia) obj;
            if (this.a == niaVar.a && TextUtils.equals(this.b, niaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public nia(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
