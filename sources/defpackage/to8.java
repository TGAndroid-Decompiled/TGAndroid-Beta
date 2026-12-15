package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class to8 {
    public static final to8 b = new so8().b();
    public static final String c;
    public final ho4 a;

    static {
        String str = nmc.a;
        c = "0";
    }

    public to8(ho4 ho4Var) {
        this.a = ho4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ho4 ho4Var = this.a;
            if (i < ho4Var.a.size()) {
                arrayList.add(Integer.valueOf(ho4Var.a(i)));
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
        if (!(obj instanceof to8)) {
            return false;
        }
        return this.a.equals(((to8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
