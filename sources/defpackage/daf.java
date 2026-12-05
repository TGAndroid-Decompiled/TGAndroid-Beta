package defpackage;

import java.util.Map;
public abstract class daf {
    public static eec a(eec eecVar, String[] strArr, Map map) {
        int i = 0;
        if (eecVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (eec) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                eec eecVar2 = new eec();
                int length = strArr.length;
                while (i < length) {
                    eecVar2.a((eec) map.get(strArr[i]));
                    i++;
                }
                return eecVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                eecVar.a((eec) map.get(strArr[0]));
                return eecVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    eecVar.a((eec) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return eecVar;
    }
}
