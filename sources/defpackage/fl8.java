package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class fl8 {
    public static final fl8 b = new el8().b();
    public static final String c;
    public final dn4 a;

    static {
        String str = hic.a;
        c = "0";
    }

    public fl8(dn4 dn4Var) {
        this.a = dn4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            dn4 dn4Var = this.a;
            if (i < dn4Var.a.size()) {
                arrayList.add(Integer.valueOf(dn4Var.a(i)));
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
        if (!(obj instanceof fl8)) {
            return false;
        }
        return this.a.equals(((fl8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
