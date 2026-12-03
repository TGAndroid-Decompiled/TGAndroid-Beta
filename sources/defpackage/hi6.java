package defpackage;

import java.util.logging.Logger;
public abstract class hi6 {
    public static hi6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            mk mkVar = new mk((byte) 0);
            mkVar.b = simpleName;
            return mkVar;
        }
        String simpleName2 = cls.getSimpleName();
        mk mkVar2 = new mk((byte) 1);
        mkVar2.b = Logger.getLogger(simpleName2);
        return mkVar2;
    }

    public abstract void b(String str);
}
