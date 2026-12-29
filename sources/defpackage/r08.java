package defpackage;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class r08 {
    public static final Logger a = Logger.getLogger(r08.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(cc3.class);
        hashSet.add(w1a.class);
        hashSet.add(rh0.class);
        hashSet.add(kb4.class);
        hashSet.add(q08.class);
        hashSet.add(x49.class);
        hashSet.add(b60.class);
        hashSet.add(lb4.class);
        hashSet.add(qw3.class);
        hashSet.add(tb3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            ei3 ei3Var = (ei3) cls.getAnnotation(ei3.class);
            int[] tags = ei3Var.tags();
            int objectTypeIndication = ei3Var.objectTypeIndication();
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

    public static rh0 a(int i, ByteBuffer byteBuffer) {
        rh0 rh0Var;
        int i2 = ysh.i(byteBuffer);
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
                rh0Var = (rh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                cze.i(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            rh0Var = new Object();
        }
        rh0Var.a = i2;
        int a2 = ysh.a(byteBuffer.get());
        rh0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = ysh.a(byteBuffer.get());
            i3++;
            rh0Var.b = (rh0Var.b << 7) | (a2 & 127);
        }
        rh0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(rh0Var.b);
        rh0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + rh0Var.b);
        return rh0Var;
    }
}
