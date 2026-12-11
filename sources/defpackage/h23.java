package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class h23 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final lr5 b;
    public final cs c;
    public final bq4 d;
    public final rd1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        kq1.r(5, hashMap, "armeabi", 6, "armeabi-v7a");
        kq1.r(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public h23(Context context, lr5 lr5Var, cs csVar, bq4 bq4Var, rd1 rd1Var) {
        this.a = context;
        this.b = lr5Var;
        this.c = csVar;
        this.d = bq4Var;
        this.e = rd1Var;
    }

    public static ga0 c(k7d k7dVar, int i) {
        ga0 ga0Var;
        String str = (String) k7dVar.b;
        String str2 = (String) k7dVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) k7dVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        k7d k7dVar2 = (k7d) k7dVar.d;
        if (i >= 8) {
            k7d k7dVar3 = k7dVar2;
            while (k7dVar3 != null) {
                k7dVar3 = (k7d) k7dVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (k7dVar2 != null && i3 == 0) {
                ga0Var = c(k7dVar2, i + 1);
            } else {
                ga0Var = null;
            }
            if (b == 1) {
                return new ga0(str, str2, d, ga0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            xpb.d(ku2.n("Missing required properties:", sb));
            return null;
        }
        t8d.i("Null frames");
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

    public static ha0 e() {
        return new ha0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        cs csVar = this.c;
        String str = csVar.e;
        if (str != null) {
            String str2 = csVar.b;
            if (b == 3) {
                return Collections.singletonList(new fa0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            xpb.d(ku2.n("Missing required properties:", sb));
            return null;
        }
        t8d.i("Null name");
        return null;
    }

    public final defpackage.na0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h23.b(int):na0");
    }
}
