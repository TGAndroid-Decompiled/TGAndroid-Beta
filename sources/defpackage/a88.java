package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;
public abstract class a88 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(uz0 uz0Var, String str) {
        sx2 parent = uz0Var.getParent();
        ArrayList arrayList = ((ci0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            uz0 uz0Var2 = (uz0) obj;
            if (uz0Var2.getType().equals(uz0Var.getType())) {
                if (uz0Var2 == uz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", uz0Var.getType(), Integer.valueOf(i)).concat(str);
        if (parent instanceof uz0) {
            return a((uz0) parent, concat);
        }
        return concat;
    }
}
