package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class jj8 {
    public static final jj8 b = new ij8().b();
    public static final String c;
    public final ml4 a;

    static {
        String str = egc.a;
        c = "0";
    }

    public jj8(ml4 ml4Var) {
        this.a = ml4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ml4 ml4Var = this.a;
            if (i < ml4Var.a.size()) {
                arrayList.add(Integer.valueOf(ml4Var.a(i)));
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
        if (!(obj instanceof jj8)) {
            return false;
        }
        return this.a.equals(((jj8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
