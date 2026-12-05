package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class mm8 {
    public static final mm8 b = new lm8().b();
    public static final String c;
    public final nn4 a;

    static {
        String str = wjc.a;
        c = "0";
    }

    public mm8(nn4 nn4Var) {
        this.a = nn4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            nn4 nn4Var = this.a;
            if (i < nn4Var.a.size()) {
                arrayList.add(Integer.valueOf(nn4Var.a(i)));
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
        if (!(obj instanceof mm8)) {
            return false;
        }
        return this.a.equals(((mm8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
