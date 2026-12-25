package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class aw8 {
    public static final aw8 b = new zv8().b();
    public static final String c;
    public final ft4 a;

    static {
        String str = swc.a;
        c = "0";
    }

    public aw8(ft4 ft4Var) {
        this.a = ft4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ft4 ft4Var = this.a;
            if (i < ft4Var.a.size()) {
                arrayList.add(Integer.valueOf(ft4Var.a(i)));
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
        if (!(obj instanceof aw8)) {
            return false;
        }
        return this.a.equals(((aw8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
