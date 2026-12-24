package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;
public abstract class sb8 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(vz0 vz0Var, String str) {
        dy2 parent = vz0Var.getParent();
        ArrayList arrayList = ((ii0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vz0 vz0Var2 = (vz0) obj;
            if (vz0Var2.getType().equals(vz0Var.getType())) {
                if (vz0Var2 == vz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", vz0Var.getType(), Integer.valueOf(i)).concat(str);
        if (parent instanceof vz0) {
            return a((vz0) parent, concat);
        }
        return concat;
    }
}
