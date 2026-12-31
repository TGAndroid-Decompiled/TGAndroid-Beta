package defpackage;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class kw7 {
    public static final Logger a = Logger.getLogger(kw7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(na3.class);
        hashSet.add(yv9.class);
        hashSet.add(lh0.class);
        hashSet.add(j94.class);
        hashSet.add(jw7.class);
        hashSet.add(rz8.class);
        hashSet.add(w50.class);
        hashSet.add(k94.class);
        hashSet.add(av3.class);
        hashSet.add(ea3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            mg3 mg3Var = (mg3) cls.getAnnotation(mg3.class);
            int[] tags = mg3Var.tags();
            int objectTypeIndication = mg3Var.objectTypeIndication();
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

    public static lh0 a(int i, ByteBuffer byteBuffer) {
        lh0 lh0Var;
        int i2 = i1i.i(byteBuffer);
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
                lh0Var = (lh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                une.c(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            lh0Var = new Object();
        }
        lh0Var.a = i2;
        int a2 = i1i.a(byteBuffer.get());
        lh0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = i1i.a(byteBuffer.get());
            i3++;
            lh0Var.b = (lh0Var.b << 7) | (a2 & 127);
        }
        lh0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(lh0Var.b);
        lh0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + lh0Var.b);
        return lh0Var;
    }
}
