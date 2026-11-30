package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class n03 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final bo5 b;
    public final dr c;
    public final ao4 d;
    public final jc1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        dp1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        dp1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public n03(Context context, bo5 bo5Var, dr drVar, ao4 ao4Var, jc1 jc1Var) {
        this.a = context;
        this.b = bo5Var;
        this.c = drVar;
        this.d = ao4Var;
        this.e = jc1Var;
    }

    public static y80 c(nca ncaVar, int i) {
        y80 y80Var;
        String str = (String) ncaVar.b;
        String str2 = (String) ncaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ncaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        nca ncaVar2 = (nca) ncaVar.d;
        if (i >= 8) {
            nca ncaVar3 = ncaVar2;
            while (ncaVar3 != null) {
                ncaVar3 = (nca) ncaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (ncaVar2 != null && i3 == 0) {
                y80Var = c(ncaVar2, i + 1);
            } else {
                y80Var = null;
            }
            if (b == 1) {
                return new y80(str, str2, d, y80Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            llb.g(ls2.n("Missing required properties:", sb));
            return null;
        }
        p4d.j("Null frames");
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

    public static z80 e() {
        return new z80(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        dr drVar = this.c;
        String str = drVar.e;
        if (str != null) {
            String str2 = drVar.b;
            if (b == 3) {
                return Collections.singletonList(new x80(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            llb.g(ls2.n("Missing required properties:", sb));
            return null;
        }
        p4d.j("Null name");
        return null;
    }

    public final defpackage.f90 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n03.b(int):f90");
    }
}
