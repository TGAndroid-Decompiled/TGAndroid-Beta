package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class uo8 {
    public static final uo8 b = new to8().b();
    public static final String c;
    public final io4 a;

    static {
        String str = pmc.a;
        c = "0";
    }

    public uo8(io4 io4Var) {
        this.a = io4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            io4 io4Var = this.a;
            if (i < io4Var.a.size()) {
                arrayList.add(Integer.valueOf(io4Var.a(i)));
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
        if (!(obj instanceof uo8)) {
            return false;
        }
        return this.a.equals(((uo8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
