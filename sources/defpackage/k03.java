package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class k03 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final hp5 b;
    public final rs c;
    public final nw3 d;
    public final n39 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        vp1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        vp1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public k03(Context context, hp5 hp5Var, rs rsVar, nw3 nw3Var, n39 n39Var) {
        this.a = context;
        this.b = hp5Var;
        this.c = rsVar;
        this.d = nw3Var;
        this.e = n39Var;
    }

    public static va0 c(r7g r7gVar, int i) {
        va0 va0Var;
        String str = (String) r7gVar.b;
        String str2 = (String) r7gVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) r7gVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        r7g r7gVar2 = (r7g) r7gVar.d;
        if (i >= 8) {
            r7g r7gVar3 = r7gVar2;
            while (r7gVar3 != null) {
                r7gVar3 = (r7g) r7gVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (r7gVar2 != null && i3 == 0) {
                va0Var = c(r7gVar2, i + 1);
            } else {
                va0Var = null;
            }
            if (b == 1) {
                return new va0(str, str2, d, va0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            une.b(os2.o("Missing required properties:", sb));
            return null;
        }
        scg.i("Null frames");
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

    public static wa0 e() {
        return new wa0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        rs rsVar = this.c;
        String str = rsVar.e;
        if (str != null) {
            String str2 = rsVar.b;
            if (b == 3) {
                return Collections.singletonList(new ua0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            une.b(os2.o("Missing required properties:", sb));
            return null;
        }
        scg.i("Null name");
        return null;
    }

    public final defpackage.cb0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k03.b(int):cb0");
    }
}
