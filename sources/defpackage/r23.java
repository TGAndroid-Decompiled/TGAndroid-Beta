package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class r23 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final ws5 b;
    public final ds c;
    public final fn4 d;
    public final rd1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        xr1.r(5, hashMap, "armeabi", 6, "armeabi-v7a");
        xr1.r(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public r23(Context context, ws5 ws5Var, ds dsVar, fn4 fn4Var, rd1 rd1Var) {
        this.a = context;
        this.b = ws5Var;
        this.c = dsVar;
        this.d = fn4Var;
        this.e = rd1Var;
    }

    public static ha0 c(xcd xcdVar, int i) {
        ha0 ha0Var;
        String str = (String) xcdVar.b;
        String str2 = (String) xcdVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) xcdVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        xcd xcdVar2 = (xcd) xcdVar.d;
        if (i >= 8) {
            xcd xcdVar3 = xcdVar2;
            while (xcdVar3 != null) {
                xcdVar3 = (xcd) xcdVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (xcdVar2 != null && i3 == 0) {
                ha0Var = c(xcdVar2, i + 1);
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
            cub.b(xu2.m("Missing required properties:", sb));
            return null;
        }
        hed.f("Null frames");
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
            cub.b(xu2.m("Missing required properties:", sb));
            return null;
        }
        hed.f("Null name");
        return null;
    }

    public final defpackage.oa0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r23.b(int):oa0");
    }
}
