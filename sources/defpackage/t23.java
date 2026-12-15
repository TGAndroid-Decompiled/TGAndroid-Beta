package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class t23 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final is5 b;
    public final ds c;
    public final qq4 d;
    public final ud1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        ds1.r(5, hashMap, "armeabi", 6, "armeabi-v7a");
        ds1.r(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public t23(Context context, is5 is5Var, ds dsVar, qq4 qq4Var, ud1 ud1Var) {
        this.a = context;
        this.b = is5Var;
        this.c = dsVar;
        this.d = qq4Var;
        this.e = ud1Var;
    }

    public static ha0 c(o9d o9dVar, int i) {
        ha0 ha0Var;
        String str = (String) o9dVar.b;
        String str2 = (String) o9dVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) o9dVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        o9d o9dVar2 = (o9d) o9dVar.d;
        if (i >= 8) {
            o9d o9dVar3 = o9dVar2;
            while (o9dVar3 != null) {
                o9dVar3 = (o9d) o9dVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (o9dVar2 != null && i3 == 0) {
                ha0Var = c(o9dVar2, i + 1);
            } else {
                ha0Var = null;
            }
            if (b == 1) {
                return new ha0(str, str2, d, ha0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            prb.b(zu2.m("Missing required properties:", sb));
            return null;
        }
        xad.f("Null frames");
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        long j;
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            ?? obj = new Object();
            obj.e = i;
            obj.f = (byte) (obj.f | 4);
            long j2 = 0;
            if (stackTraceElement.isNativeMethod()) {
                j = Math.max(stackTraceElement.getLineNumber(), 0L);
            } else {
                j = 0;
            }
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j2 = stackTraceElement.getLineNumber();
            }
            obj.a = j;
            obj.b = str;
            obj.c = fileName;
            obj.d = j2;
            obj.f = (byte) (((byte) (obj.f | 1)) | 2);
            arrayList.add(obj.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static ia0 e() {
        return new ia0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        ds dsVar = this.c;
        String str = dsVar.e;
        if (str != null) {
            String str2 = dsVar.b;
            if (b == 3) {
                return Collections.singletonList(new ga0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            prb.b(zu2.m("Missing required properties:", sb));
            return null;
        }
        xad.f("Null name");
        return null;
    }

    public final defpackage.oa0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t23.b(int):oa0");
    }
}
