package defpackage;

import java.util.Map;
public abstract class cdf {
    public static zgc a(zgc zgcVar, String[] strArr, Map map) {
        int i = 0;
        if (zgcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (zgc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                zgc zgcVar2 = new zgc();
                int length = strArr.length;
                while (i < length) {
                    zgcVar2.a((zgc) map.get(strArr[i]));
                    i++;
                }
                return zgcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                zgcVar.a((zgc) map.get(strArr[0]));
                return zgcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    zgcVar.a((zgc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return zgcVar;
    }
}
