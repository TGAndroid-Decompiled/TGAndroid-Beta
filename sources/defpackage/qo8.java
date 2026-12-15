package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class qo8 {
    public static final qo8 b = new po8().b();
    public static final String c;
    public final fo4 a;

    static {
        String str = gmc.a;
        c = "0";
    }

    public qo8(fo4 fo4Var) {
        this.a = fo4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            fo4 fo4Var = this.a;
            if (i < fo4Var.a.size()) {
                arrayList.add(Integer.valueOf(fo4Var.a(i)));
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
        if (!(obj instanceof qo8)) {
            return false;
        }
        return this.a.equals(((qo8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
