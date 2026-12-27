package defpackage;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class s68 {
    public static final Logger a = Logger.getLogger(s68.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(ye3.class);
        hashSet.add(s9a.class);
        hashSet.add(ki0.class);
        hashSet.add(ye4.class);
        hashSet.add(r68.class);
        hashSet.add(ac9.class);
        hashSet.add(q60.class);
        hashSet.add(ze4.class);
        hashSet.add(qz3.class);
        hashSet.add(pe3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            zk3 zk3Var = (zk3) cls.getAnnotation(zk3.class);
            int[] tags = zk3Var.tags();
            int objectTypeIndication = zk3Var.objectTypeIndication();
            Map map = (Map) b.get(Integer.valueOf(objectTypeIndication));
            if (map == null) {
                map = new HashMap();
            }
            for (int i : tags) {
                map.put(Integer.valueOf(i), cls);
            }
            b.put(Integer.valueOf(objectTypeIndication), map);
        }
    }

    public static ki0 a(int i, ByteBuffer byteBuffer) {
        ki0 ki0Var;
        int i2 = ayg.i(byteBuffer);
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = b;
        Map map = (Map) hashMap.get(valueOf);
        if (map == null) {
            map = (Map) hashMap.get(-1);
        }
        Class cls = (Class) map.get(Integer.valueOf(i2));
        Logger logger = a;
        if (cls != null && !cls.isInterface() && !Modifier.isAbstract(cls.getModifiers())) {
            try {
                ki0Var = (ki0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                zwd.j(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            ki0Var = new Object();
        }
        ki0Var.a = i2;
        int a2 = ayg.a(byteBuffer.get());
        ki0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = ayg.a(byteBuffer.get());
            i3++;
            ki0Var.b = (ki0Var.b << 7) | (a2 & 127);
        }
        ki0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(ki0Var.b);
        ki0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + ki0Var.b);
        return ki0Var;
    }
}
