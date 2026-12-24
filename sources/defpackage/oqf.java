package defpackage;

import java.util.Map;
public abstract class oqf {
    public static xrc a(xrc xrcVar, String[] strArr, Map map) {
        int i = 0;
        if (xrcVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (xrc) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                xrc xrcVar2 = new xrc();
                int length = strArr.length;
                while (i < length) {
                    xrcVar2.a((xrc) map.get(strArr[i]));
                    i++;
                }
                return xrcVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                xrcVar.a((xrc) map.get(strArr[0]));
                return xrcVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    xrcVar.a((xrc) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return xrcVar;
    }
}
