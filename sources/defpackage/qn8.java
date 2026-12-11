package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class qn8 {
    public static final qn8 b = new pn8().b();
    public static final String c;
    public final sn4 a;

    static {
        String str = nkc.a;
        c = "0";
    }

    public qn8(sn4 sn4Var) {
        this.a = sn4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            sn4 sn4Var = this.a;
            if (i < sn4Var.a.size()) {
                arrayList.add(Integer.valueOf(sn4Var.a(i)));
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
        if (!(obj instanceof qn8)) {
            return false;
        }
        return this.a.equals(((qn8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
