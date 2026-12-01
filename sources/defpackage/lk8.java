package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class lk8 {
    public static final lk8 b = new kk8().b();
    public static final String c;
    public final jm4 a;

    static {
        String str = ghc.a;
        c = "0";
    }

    public lk8(jm4 jm4Var) {
        this.a = jm4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            jm4 jm4Var = this.a;
            if (i < jm4Var.a.size()) {
                arrayList.add(Integer.valueOf(jm4Var.a(i)));
                i++;
            } else {
                bundle.putIntegerArrayList(c, arrayList);
                return bundle;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk8)) {
            return false;
        }
        return this.a.equals(((lk8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
