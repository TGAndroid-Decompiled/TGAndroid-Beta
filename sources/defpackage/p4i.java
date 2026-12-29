package defpackage;

import java.util.Map;
public abstract class p4i {
    public static m5f a(m5f m5fVar, String[] strArr, Map map) {
        int i = 0;
        if (m5fVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (m5f) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                m5f m5fVar2 = new m5f();
                int length = strArr.length;
                while (i < length) {
                    m5fVar2.a((m5f) map.get(strArr[i]));
                    i++;
                }
                return m5fVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                m5fVar.a((m5f) map.get(strArr[0]));
                return m5fVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    m5fVar.a((m5f) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return m5fVar;
    }
}
