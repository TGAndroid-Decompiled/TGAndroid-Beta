package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;
public abstract class da8 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(g01 g01Var, String str) {
        mx2 parent = g01Var.getParent();
        ArrayList arrayList = ((yi0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            g01 g01Var2 = (g01) obj;
            if (g01Var2.getType().equals(g01Var.getType())) {
                if (g01Var2 == g01Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", g01Var.getType(), Integer.valueOf(i)).concat(str);
        if (parent instanceof g01) {
            return a((g01) parent, concat);
        }
        return concat;
    }
}
