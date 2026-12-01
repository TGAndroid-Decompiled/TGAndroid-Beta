package defpackage;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class gv7 {
    public static final Logger a = Logger.getLogger(gv7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(db3.class);
        hashSet.add(tw9.class);
        hashSet.add(dg0.class);
        hashSet.add(y84.class);
        hashSet.add(fv7.class);
        hashSet.add(iz8.class);
        hashSet.add(i40.class);
        hashSet.add(z84.class);
        hashSet.add(iu3.class);
        hashSet.add(ua3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            yf3 yf3Var = (yf3) cls.getAnnotation(yf3.class);
            int[] tags = yf3Var.tags();
            int objectTypeIndication = yf3Var.objectTypeIndication();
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

    public static dg0 a(int i, ByteBuffer byteBuffer) {
        dg0 dg0Var;
        int i2 = xve.i(byteBuffer);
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
                dg0Var = (dg0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                rmb.h(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            dg0Var = new Object();
        }
        dg0Var.a = i2;
        int a2 = xve.a(byteBuffer.get());
        dg0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = xve.a(byteBuffer.get());
            i3++;
            dg0Var.b = (dg0Var.b << 7) | (a2 & 127);
        }
        dg0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(dg0Var.b);
        dg0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + dg0Var.b);
        return dg0Var;
    }
}
