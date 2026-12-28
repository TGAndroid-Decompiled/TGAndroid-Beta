package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class lo8 {
    public static final lo8 b = new ko8().b();
    public static final String c;
    public final cp4 a;

    static {
        String str = t7f.a;
        c = "0";
    }

    public lo8(cp4 cp4Var) {
        this.a = cp4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            cp4 cp4Var = this.a;
            if (i < cp4Var.a.size()) {
                arrayList.add(Integer.valueOf(cp4Var.a(i)));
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
        if (!(obj instanceof lo8)) {
            return false;
        }
        return this.a.equals(((lo8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
