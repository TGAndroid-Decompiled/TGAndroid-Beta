package defpackage;

import java.util.Map;
public abstract class h8f {
    public static occ a(occ occVar, String[] strArr, Map map) {
        int i = 0;
        if (occVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (occ) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                occ occVar2 = new occ();
                int length = strArr.length;
                while (i < length) {
                    occVar2.a((occ) map.get(strArr[i]));
                    i++;
                }
                return occVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                occVar.a((occ) map.get(strArr[0]));
                return occVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    occVar.a((occ) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return occVar;
    }
}
