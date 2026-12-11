package defpackage;

import java.util.logging.Logger;
public abstract class ck6 {
    public static ck6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            yk ykVar = new yk((byte) 0);
            ykVar.b = simpleName;
            return ykVar;
        }
        String simpleName2 = cls.getSimpleName();
        yk ykVar2 = new yk((byte) 1);
        ykVar2.b = Logger.getLogger(simpleName2);
        return ykVar2;
    }

    public abstract void b(String str);
}
