package defpackage;

import java.util.logging.Logger;
public abstract class gg6 {
    public static gg6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            fl flVar = new fl((byte) 0);
            flVar.b = simpleName;
            return flVar;
        }
        String simpleName2 = cls.getSimpleName();
        fl flVar2 = new fl((byte) 1);
        flVar2.b = Logger.getLogger(simpleName2);
        return flVar2;
    }

    public abstract void b(String str);
}
