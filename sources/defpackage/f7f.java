package defpackage;

import java.util.Map;
public abstract class f7f {
    public static qbc a(qbc qbcVar, String[] strArr, Map map) {
        int i = 0;
        if (qbcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (qbc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                qbc qbcVar2 = new qbc();
                int length = strArr.length;
                while (i < length) {
                    qbcVar2.a((qbc) map.get(strArr[i]));
                    i++;
                }
                return qbcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                qbcVar.a((qbc) map.get(strArr[0]));
                return qbcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    qbcVar.a((qbc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return qbcVar;
    }
}
