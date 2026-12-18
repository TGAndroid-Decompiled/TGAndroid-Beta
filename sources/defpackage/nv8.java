package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class nv8 {
    public static final nv8 b = new mv8().b();
    public static final String c;
    public final bs4 a;

    static {
        String str = ovc.a;
        c = "0";
    }

    public nv8(bs4 bs4Var) {
        this.a = bs4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            bs4 bs4Var = this.a;
            if (i < bs4Var.a.size()) {
                arrayList.add(Integer.valueOf(bs4Var.a(i)));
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
        if (!(obj instanceof nv8)) {
            return false;
        }
        return this.a.equals(((nv8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
