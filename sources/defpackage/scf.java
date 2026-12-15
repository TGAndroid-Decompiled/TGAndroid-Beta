package defpackage;

import java.util.Map;
public abstract class scf {
    public static sgc a(sgc sgcVar, String[] strArr, Map map) {
        int i = 0;
        if (sgcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (sgc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                sgc sgcVar2 = new sgc();
                int length = strArr.length;
                while (i < length) {
                    sgcVar2.a((sgc) map.get(strArr[i]));
                    i++;
                }
                return sgcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                sgcVar.a((sgc) map.get(strArr[0]));
                return sgcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    sgcVar.a((sgc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return sgcVar;
    }
}
