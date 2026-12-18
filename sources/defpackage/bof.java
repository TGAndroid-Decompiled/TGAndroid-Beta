package defpackage;

import java.util.Map;
public abstract class bof {
    public static spc a(spc spcVar, String[] strArr, Map map) {
        int i = 0;
        if (spcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (spc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                spc spcVar2 = new spc();
                int length = strArr.length;
                while (i < length) {
                    spcVar2.a((spc) map.get(strArr[i]));
                    i++;
                }
                return spcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                spcVar.a((spc) map.get(strArr[0]));
                return spcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    spcVar.a((spc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return spcVar;
    }
}
