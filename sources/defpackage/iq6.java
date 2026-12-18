package defpackage;

import java.util.logging.Logger;
public abstract class iq6 {
    public static iq6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            al alVar = new al((byte) 0);
            alVar.b = simpleName;
            return alVar;
        }
        String simpleName2 = cls.getSimpleName();
        al alVar2 = new al((byte) 1);
        alVar2.b = Logger.getLogger(simpleName2);
        return alVar2;
    }

    public abstract void b(String str);
}
