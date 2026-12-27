package defpackage;

import java.util.Map;
public abstract class aah {
    public static bbe a(bbe bbeVar, String[] strArr, Map map) {
        int i = 0;
        if (bbeVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (bbe) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                bbe bbeVar2 = new bbe();
                int length = strArr.length;
                while (i < length) {
                    bbeVar2.a((bbe) map.get(strArr[i]));
                    i++;
                }
                return bbeVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                bbeVar.a((bbe) map.get(strArr[0]));
                return bbeVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    bbeVar.a((bbe) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return bbeVar;
    }
}
