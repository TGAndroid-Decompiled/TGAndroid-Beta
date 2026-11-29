package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class i13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final sn5 b;
    public final ds c;
    public final pk4 d;
    public final d19 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        bq1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        bq1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public i13(Context context, sn5 sn5Var, ds dsVar, pk4 pk4Var, d19 d19Var) {
        this.a = context;
        this.b = sn5Var;
        this.c = dsVar;
        this.d = pk4Var;
        this.e = d19Var;
    }

    public static y90 c(nba nbaVar, int i) {
        y90 y90Var;
        String str = (String) nbaVar.b;
        String str2 = (String) nbaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) nbaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        nba nbaVar2 = (nba) nbaVar.d;
        if (i >= 8) {
            nba nbaVar3 = nbaVar2;
            while (nbaVar3 != null) {
                nbaVar3 = (nba) nbaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (nbaVar2 != null && i3 == 0) {
                y90Var = c(nbaVar2, i + 1);
            } else {
                y90Var = null;
            }
            if (b == 1) {
                return new y90(str, str2, d, y90Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            okb.g(ht2.o("Missing required properties:", sb));
            return null;
        }
        w3d.j("Null frames");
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

    public static z90 e() {
        return new z90(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        ds dsVar = this.c;
        String str = dsVar.e;
        if (str != null) {
            String str2 = dsVar.b;
            if (b == 3) {
                return Collections.singletonList(new x90(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            okb.g(ht2.o("Missing required properties:", sb));
            return null;
        }
        w3d.j("Null name");
        return null;
    }

    public final defpackage.fa0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i13.b(int):fa0");
    }
}
