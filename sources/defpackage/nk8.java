package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class nk8 {
    public static final nk8 b = new mk8().b();
    public static final String c;
    public final km4 a;

    static {
        String str = jhc.a;
        c = "0";
    }

    public nk8(km4 km4Var) {
        this.a = km4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            km4 km4Var = this.a;
            if (i < km4Var.a.size()) {
                arrayList.add(Integer.valueOf(km4Var.a(i)));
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
        if (!(obj instanceof nk8)) {
            return false;
        }
        return this.a.equals(((nk8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
