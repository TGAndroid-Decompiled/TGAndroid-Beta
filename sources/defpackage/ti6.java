package defpackage;

import java.util.logging.Logger;
public abstract class ti6 {
    public static ti6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            nk nkVar = new nk((byte) 0);
            nkVar.b = simpleName;
            return nkVar;
        }
        String simpleName2 = cls.getSimpleName();
        nk nkVar2 = new nk((byte) 1);
        nkVar2.b = Logger.getLogger(simpleName2);
        return nkVar2;
    }

    public abstract void b(String str);
}
