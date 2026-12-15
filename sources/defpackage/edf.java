package defpackage;

import java.util.Map;
public abstract class edf {
    public static bhc a(bhc bhcVar, String[] strArr, Map map) {
        int i = 0;
        if (bhcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (bhc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                bhc bhcVar2 = new bhc();
                int length = strArr.length;
                while (i < length) {
                    bhcVar2.a((bhc) map.get(strArr[i]));
                    i++;
                }
                return bhcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                bhcVar.a((bhc) map.get(strArr[0]));
                return bhcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    bhcVar.a((bhc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return bhcVar;
    }
}
