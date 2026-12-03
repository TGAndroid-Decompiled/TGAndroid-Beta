package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class el8 {
    public static final el8 b = new dl8().b();
    public static final String c;
    public final cn4 a;

    static {
        String str = gic.a;
        c = "0";
    }

    public el8(cn4 cn4Var) {
        this.a = cn4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            cn4 cn4Var = this.a;
            if (i < cn4Var.a.size()) {
                arrayList.add(Integer.valueOf(cn4Var.a(i)));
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
        if (!(obj instanceof el8)) {
            return false;
        }
        return this.a.equals(((el8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
