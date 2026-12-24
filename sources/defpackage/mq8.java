package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class mq8 {
    public static final mq8 b = new lq8().b();
    public static final String c;
    public final go4 a;

    static {
        String str = spc.a;
        c = "0";
    }

    public mq8(go4 go4Var) {
        this.a = go4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            go4 go4Var = this.a;
            if (i < go4Var.a.size()) {
                arrayList.add(Integer.valueOf(go4Var.a(i)));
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
        if (!(obj instanceof mq8)) {
            return false;
        }
        return this.a.equals(((mq8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
