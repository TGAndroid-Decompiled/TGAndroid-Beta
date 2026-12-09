package defpackage;

import java.util.Map;
public abstract class fbf {
    public static efc a(efc efcVar, String[] strArr, Map map) {
        int i = 0;
        if (efcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (efc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                efc efcVar2 = new efc();
                int length = strArr.length;
                while (i < length) {
                    efcVar2.a((efc) map.get(strArr[i]));
                    i++;
                }
                return efcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                efcVar.a((efc) map.get(strArr[0]));
                return efcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    efcVar.a((efc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return efcVar;
    }
}
