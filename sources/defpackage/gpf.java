package defpackage;

import java.util.Map;
public abstract class gpf {
    public static oqc a(oqc oqcVar, String[] strArr, Map map) {
        int i = 0;
        if (oqcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (oqc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                oqc oqcVar2 = new oqc();
                int length = strArr.length;
                while (i < length) {
                    oqcVar2.a((oqc) map.get(strArr[i]));
                    i++;
                }
                return oqcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                oqcVar.a((oqc) map.get(strArr[0]));
                return oqcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    oqcVar.a((oqc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return oqcVar;
    }
}
