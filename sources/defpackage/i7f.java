package defpackage;

import java.util.Map;
public abstract class i7f {
    public static tbc a(tbc tbcVar, String[] strArr, Map map) {
        int i = 0;
        if (tbcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (tbc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                tbc tbcVar2 = new tbc();
                int length = strArr.length;
                while (i < length) {
                    tbcVar2.a((tbc) map.get(strArr[i]));
                    i++;
                }
                return tbcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                tbcVar.a((tbc) map.get(strArr[0]));
                return tbcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    tbcVar.a((tbc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return tbcVar;
    }
}
