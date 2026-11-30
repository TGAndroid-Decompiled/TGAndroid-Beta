package defpackage;

import java.util.Map;
public abstract class e6f {
    public static oac a(oac oacVar, String[] strArr, Map map) {
        int i = 0;
        if (oacVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (oac) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                oac oacVar2 = new oac();
                int length = strArr.length;
                while (i < length) {
                    oacVar2.a((oac) map.get(strArr[i]));
                    i++;
                }
                return oacVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                oacVar.a((oac) map.get(strArr[0]));
                return oacVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    oacVar.a((oac) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return oacVar;
    }
}
