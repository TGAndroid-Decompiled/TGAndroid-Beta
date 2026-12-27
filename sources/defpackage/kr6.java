package defpackage;

import java.util.logging.Logger;
public abstract class kr6 {
    public static kr6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            yl ylVar = new yl((byte) 0);
            ylVar.b = simpleName;
            return ylVar;
        }
        String simpleName2 = cls.getSimpleName();
        yl ylVar2 = new yl((byte) 1);
        ylVar2.b = Logger.getLogger(simpleName2);
        return ylVar2;
    }

    public abstract void b(String str);
}
