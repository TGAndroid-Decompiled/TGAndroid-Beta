package defpackage;

import java.util.Map;
public abstract class udi {
    public static sdf a(sdf sdfVar, String[] strArr, Map map) {
        int i = 0;
        if (sdfVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (sdf) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                sdf sdfVar2 = new sdf();
                int length = strArr.length;
                while (i < length) {
                    sdfVar2.a((sdf) map.get(strArr[i]));
                    i++;
                }
                return sdfVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                sdfVar.a((sdf) map.get(strArr[0]));
                return sdfVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    sdfVar.a((sdf) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return sdfVar;
    }
}
