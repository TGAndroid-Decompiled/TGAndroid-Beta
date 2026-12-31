package defpackage;

import java.util.Hashtable;
import java.util.StringTokenizer;
public final class ma4 {
    public static final Hashtable b;
    public static final Object[] c;
    public static Class d;
    public final ClassLoader a;

    static {
        Hashtable hashtable = new Hashtable();
        b = hashtable;
        hashtable.put("void", Void.TYPE);
        hashtable.put("boolean", Boolean.TYPE);
        hashtable.put("byte", Byte.TYPE);
        hashtable.put("char", Character.TYPE);
        hashtable.put("short", Short.TYPE);
        hashtable.put("int", Integer.TYPE);
        hashtable.put("long", Long.TYPE);
        hashtable.put("float", Float.TYPE);
        hashtable.put("double", Double.TYPE);
        c = new Object[0];
    }

    public ma4(Class cls, String str) {
        this.a = cls.getClassLoader();
    }

    public static java.lang.Class a(java.lang.ClassLoader r1, java.lang.String r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma4.a(java.lang.ClassLoader, java.lang.String):java.lang.Class");
    }

    public static sca b(lh3 lh3Var, Object obj, Object obj2) {
        return new sca(lh3Var, obj, obj2, c, false, (byte) 8);
    }

    public static sca c(lh3 lh3Var, Object obj, Object obj2, Object obj3) {
        return new sca(lh3Var, obj, obj2, new Object[]{obj3}, false, (byte) 8);
    }

    public final la d(String str, String str2, String str3, String str4, String str5) {
        ClassLoader classLoader = this.a;
        Class a = a(classLoader, str2);
        StringTokenizer stringTokenizer = new StringTokenizer(str3, ":");
        int countTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[countTokens];
        for (int i = 0; i < countTokens; i++) {
            clsArr[i] = a(classLoader, stringTokenizer.nextToken());
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str4, ":");
        int countTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[countTokens2];
        for (int i2 = 0; i2 < countTokens2; i2++) {
            strArr[i2] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer("", ":");
        int countTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[countTokens3];
        for (int i3 = 0; i3 < countTokens3; i3++) {
            clsArr2[i3] = a(classLoader, stringTokenizer3.nextToken());
        }
        Class a2 = a(classLoader, str5);
        la laVar = new la((byte) 2);
        laVar.b = 1;
        laVar.c = str;
        laVar.e = a;
        laVar.g = clsArr;
        laVar.h = a2;
        return laVar;
    }

    public final lh3 e(la laVar) {
        lh3 lh3Var = new lh3((byte) 15, false);
        lh3Var.b = laVar;
        return lh3Var;
    }
}
