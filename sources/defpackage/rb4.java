package defpackage;

import java.util.Hashtable;
import java.util.StringTokenizer;
public final class rb4 {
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

    public rb4(Class cls, String str) {
        this.a = cls.getClassLoader();
    }

    public static java.lang.Class a(java.lang.ClassLoader r1, java.lang.String r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb4.a(java.lang.ClassLoader, java.lang.String):java.lang.Class");
    }

    public static zha b(xl4 xl4Var, Object obj, Object obj2) {
        return new zha(xl4Var, obj, obj2, c, (byte) 7);
    }

    public static zha c(xl4 xl4Var, Object obj, Object obj2, Object obj3) {
        return new zha(xl4Var, obj, obj2, new Object[]{obj3}, (byte) 7);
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

    public final xl4 e(la laVar) {
        xl4 xl4Var = new xl4((byte) 10, false);
        xl4Var.b = laVar;
        return xl4Var;
    }
}
