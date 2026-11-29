package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class ki8 {
    public static final ki8 b = new ji8().b();
    public static final String c;
    public final pl4 a;

    static {
        String str = ifc.a;
        c = "0";
    }

    public ki8(pl4 pl4Var) {
        this.a = pl4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            pl4 pl4Var = this.a;
            if (i < pl4Var.a.size()) {
                arrayList.add(Integer.valueOf(pl4Var.a(i)));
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
        if (!(obj instanceof ki8)) {
            return false;
        }
        return this.a.equals(((ki8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
