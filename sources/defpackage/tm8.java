package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class tm8 {
    public static final tm8 b = new sm8().b();
    public static final String c;
    public final on4 a;

    static {
        String str = dkc.a;
        c = "0";
    }

    public tm8(on4 on4Var) {
        this.a = on4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            on4 on4Var = this.a;
            if (i < on4Var.a.size()) {
                arrayList.add(Integer.valueOf(on4Var.a(i)));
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
        if (!(obj instanceof tm8)) {
            return false;
        }
        return this.a.equals(((tm8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
