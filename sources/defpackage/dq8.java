package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class dq8 {
    public static final dq8 b = new cq8().b();
    public static final String c;
    public final dp4 a;

    static {
        String str = lbf.a;
        c = "0";
    }

    public dq8(dp4 dp4Var) {
        this.a = dp4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            dp4 dp4Var = this.a;
            if (i < dp4Var.a.size()) {
                arrayList.add(Integer.valueOf(dp4Var.a(i)));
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
        if (!(obj instanceof dq8)) {
            return false;
        }
        return this.a.equals(((dq8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
