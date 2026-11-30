package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class bi8 {
    public static final bi8 b = new ai8().b();
    public static final String c;
    public final hl4 a;

    static {
        String str = xec.a;
        c = "0";
    }

    public bi8(hl4 hl4Var) {
        this.a = hl4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            hl4 hl4Var = this.a;
            if (i < hl4Var.a.size()) {
                arrayList.add(Integer.valueOf(hl4Var.a(i)));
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
        if (!(obj instanceof bi8)) {
            return false;
        }
        return this.a.equals(((bi8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
