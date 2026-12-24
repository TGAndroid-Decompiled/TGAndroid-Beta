package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class ax8 {
    public static final ax8 b = new zw8().b();
    public static final String c;
    public final ht4 a;

    static {
        String str = ayc.a;
        c = "0";
    }

    public ax8(ht4 ht4Var) {
        this.a = ht4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ht4 ht4Var = this.a;
            if (i < ht4Var.a.size()) {
                arrayList.add(Integer.valueOf(ht4Var.a(i)));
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
        if (!(obj instanceof ax8)) {
            return false;
        }
        return this.a.equals(((ax8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
