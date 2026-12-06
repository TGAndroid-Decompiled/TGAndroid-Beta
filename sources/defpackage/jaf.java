package defpackage;

import java.util.Map;
public abstract class jaf {
    public static kec a(kec kecVar, String[] strArr, Map map) {
        int i = 0;
        if (kecVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (kec) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                kec kecVar2 = new kec();
                int length = strArr.length;
                while (i < length) {
                    kecVar2.a((kec) map.get(strArr[i]));
                    i++;
                }
                return kecVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                kecVar.a((kec) map.get(strArr[0]));
                return kecVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    kecVar.a((kec) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return kecVar;
    }
}
