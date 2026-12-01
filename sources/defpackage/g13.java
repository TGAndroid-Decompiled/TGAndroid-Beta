package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class g13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final zo5 b;
    public final cr c;
    public final jl4 d;
    public final uc1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        pp1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        pp1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public g13(Context context, zo5 zo5Var, cr crVar, jl4 jl4Var, uc1 uc1Var) {
        this.a = context;
        this.b = zo5Var;
        this.c = crVar;
        this.d = jl4Var;
        this.e = uc1Var;
    }

    public static i90 c(rda rdaVar, int i) {
        i90 i90Var;
        String str = (String) rdaVar.b;
        String str2 = (String) rdaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) rdaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        rda rdaVar2 = (rda) rdaVar.d;
        if (i >= 8) {
            rda rdaVar3 = rdaVar2;
            while (rdaVar3 != null) {
                rdaVar3 = (rda) rdaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (rdaVar2 != null && i3 == 0) {
                i90Var = c(rdaVar2, i + 1);
            } else {
                i90Var = null;
            }
            if (b == 1) {
                return new i90(str, str2, d, i90Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            qmb.g(et2.n("Missing required properties:", sb));
            return null;
        }
        s5d.j("Null frames");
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

    public static j90 e() {
        return new j90(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        cr crVar = this.c;
        String str = crVar.e;
        if (str != null) {
            String str2 = crVar.b;
            if (b == 3) {
                return Collections.singletonList(new h90(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            qmb.g(et2.n("Missing required properties:", sb));
            return null;
        }
        s5d.j("Null name");
        return null;
    }

    public final defpackage.p90 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g13.b(int):p90");
    }
}
