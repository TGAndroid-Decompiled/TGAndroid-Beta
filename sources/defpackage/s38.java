package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;
public abstract class s38 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(qz0 qz0Var, String str) {
        ww2 parent = qz0Var.getParent();
        ArrayList arrayList = ((zh0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qz0 qz0Var2 = (qz0) obj;
            if (qz0Var2.getType().equals(qz0Var.getType())) {
                if (qz0Var2 == qz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", qz0Var.getType(), Integer.valueOf(i)).concat(str);
        if (parent instanceof qz0) {
            return a((qz0) parent, concat);
        }
        return concat;
    }
}
