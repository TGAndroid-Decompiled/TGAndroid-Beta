package defpackage;

import java.util.Map;
public abstract class j7f {
    public static wbc a(wbc wbcVar, String[] strArr, Map map) {
        int i = 0;
        if (wbcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (wbc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                wbc wbcVar2 = new wbc();
                int length = strArr.length;
                while (i < length) {
                    wbcVar2.a((wbc) map.get(strArr[i]));
                    i++;
                }
                return wbcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                wbcVar.a((wbc) map.get(strArr[0]));
                return wbcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    wbcVar.a((wbc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return wbcVar;
    }
}
