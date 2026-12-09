package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class ao8 {
    public static final ao8 b = new zn8().b();
    public static final String c;
    public final tn4 a;

    static {
        String str = wkc.a;
        c = "0";
    }

    public ao8(tn4 tn4Var) {
        this.a = tn4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            tn4 tn4Var = this.a;
            if (i < tn4Var.a.size()) {
                arrayList.add(Integer.valueOf(tn4Var.a(i)));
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
        if (!(obj instanceof ao8)) {
            return false;
        }
        return this.a.equals(((ao8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
