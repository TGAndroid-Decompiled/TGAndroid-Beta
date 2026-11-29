package defpackage;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class dt7 {
    public static final Logger a = Logger.getLogger(dt7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(fb3.class);
        hashSet.add(su9.class);
        hashSet.add(tg0.class);
        hashSet.add(v84.class);
        hashSet.add(ct7.class);
        hashSet.add(fx8.class);
        hashSet.add(y40.class);
        hashSet.add(w84.class);
        hashSet.add(ju3.class);
        hashSet.add(wa3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            bg3 bg3Var = (bg3) cls.getAnnotation(bg3.class);
            int[] tags = bg3Var.tags();
            int objectTypeIndication = bg3Var.objectTypeIndication();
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

    public static tg0 a(int i, ByteBuffer byteBuffer) {
        tg0 tg0Var;
        int i2 = jte.i(byteBuffer);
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
                tg0Var = (tg0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                okb.i(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            tg0Var = new Object();
        }
        tg0Var.a = i2;
        int a2 = jte.a(byteBuffer.get());
        tg0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = jte.a(byteBuffer.get());
            i3++;
            tg0Var.b = (tg0Var.b << 7) | (a2 & 127);
        }
        tg0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(tg0Var.b);
        tg0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + tg0Var.b);
        return tg0Var;
    }
}
