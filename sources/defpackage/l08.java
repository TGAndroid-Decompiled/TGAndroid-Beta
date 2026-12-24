package defpackage;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class l08 {
    public static final Logger a = Logger.getLogger(l08.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(nc3.class);
        hashSet.add(s2a.class);
        hashSet.add(bh0.class);
        hashSet.add(oa4.class);
        hashSet.add(k08.class);
        hashSet.add(o59.class);
        hashSet.add(h50.class);
        hashSet.add(pa4.class);
        hashSet.add(cw3.class);
        hashSet.add(ec3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            kh3 kh3Var = (kh3) cls.getAnnotation(kh3.class);
            int[] tags = kh3Var.tags();
            int objectTypeIndication = kh3Var.objectTypeIndication();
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

    public static bh0 a(int i, ByteBuffer byteBuffer) {
        bh0 bh0Var;
        int i2 = q4f.i(byteBuffer);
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
                bh0Var = (bh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                cub.c(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            bh0Var = new Object();
        }
        bh0Var.a = i2;
        int a2 = q4f.a(byteBuffer.get());
        bh0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = q4f.a(byteBuffer.get());
            i3++;
            bh0Var.b = (bh0Var.b << 7) | (a2 & 127);
        }
        bh0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(bh0Var.b);
        bh0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + bh0Var.b);
        return bh0Var;
    }
}
