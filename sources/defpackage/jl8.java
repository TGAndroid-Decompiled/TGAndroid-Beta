package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class jl8 {
    public static final jl8 b = new il8().b();
    public static final String c;
    public final rm4 a;

    static {
        String str = pjf.a;
        c = "0";
    }

    public jl8(rm4 rm4Var) {
        this.a = rm4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            rm4 rm4Var = this.a;
            if (i < rm4Var.a.size()) {
                arrayList.add(Integer.valueOf(rm4Var.a(i)));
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
        if (!(obj instanceof jl8)) {
            return false;
        }
        return this.a.equals(((jl8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
