package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class t43 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final by5 b;
    public final ct c;
    public final us4 d;
    public final ff1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        xr1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        xr1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public t43(Context context, by5 by5Var, ct ctVar, us4 us4Var, ff1 ff1Var) {
        this.a = context;
        this.b = by5Var;
        this.c = ctVar;
        this.d = us4Var;
        this.e = ff1Var;
    }

    public static qb0 c(ira iraVar, int i) {
        qb0 qb0Var;
        String str = (String) iraVar.c;
        String str2 = (String) iraVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) iraVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        ira iraVar2 = (ira) iraVar.e;
        if (i >= 8) {
            ira iraVar3 = iraVar2;
            while (iraVar3 != null) {
                iraVar3 = (ira) iraVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (iraVar2 != null && i3 == 0) {
                qb0Var = c(iraVar2, i + 1);
            } else {
                qb0Var = null;
            }
            if (b == 1) {
                return new qb0(str, str2, d, qb0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            dld.b(sw2.o("Missing required properties:", sb));
            return null;
        }
        yaf.i("Null frames");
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

    public static rb0 e() {
        return new rb0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        ct ctVar = this.c;
        String str = ctVar.e;
        if (str != null) {
            String str2 = ctVar.b;
            if (b == 3) {
                return Collections.singletonList(new pb0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            dld.b(sw2.o("Missing required properties:", sb));
            return null;
        }
        yaf.i("Null name");
        return null;
    }

    public final defpackage.xb0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t43.b(int):xb0");
    }
}
