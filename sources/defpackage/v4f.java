package defpackage;

import java.util.Map;
public abstract class v4f {
    public static s9c a(s9c s9cVar, String[] strArr, Map map) {
        int i = 0;
        if (s9cVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (s9c) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                s9c s9cVar2 = new s9c();
                int length = strArr.length;
                while (i < length) {
                    s9cVar2.a((s9c) map.get(strArr[i]));
                    i++;
                }
                return s9cVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                s9cVar.a((s9c) map.get(strArr[0]));
                return s9cVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    s9cVar.a((s9c) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return s9cVar;
    }
}
