package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class e23 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final iq5 b;
    public final vr c;
    public final xp4 d;
    public final md1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        iq1.r(5, hashMap, "armeabi", 6, "armeabi-v7a");
        iq1.r(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public e23(Context context, iq5 iq5Var, vr vrVar, xp4 xp4Var, md1 md1Var) {
        this.a = context;
        this.b = iq5Var;
        this.c = vrVar;
        this.d = xp4Var;
        this.e = md1Var;
    }

    public static ba0 c(zfa zfaVar, int i) {
        ba0 ba0Var;
        String str = (String) zfaVar.b;
        String str2 = (String) zfaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) zfaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        zfa zfaVar2 = (zfa) zfaVar.d;
        if (i >= 8) {
            zfa zfaVar3 = zfaVar2;
            while (zfaVar3 != null) {
                zfaVar3 = (zfa) zfaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (zfaVar2 != null && i3 == 0) {
                ba0Var = c(zfaVar2, i + 1);
            } else {
                ba0Var = null;
            }
            if (b == 1) {
                return new ba0(str, str2, d, ba0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            fpb.c(gu2.n("Missing required properties:", sb));
            return null;
        }
        i8d.i("Null frames");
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

    public static ca0 e() {
        return new ca0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        vr vrVar = this.c;
        String str = vrVar.e;
        if (str != null) {
            String str2 = vrVar.b;
            if (b == 3) {
                return Collections.singletonList(new aa0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            fpb.c(gu2.n("Missing required properties:", sb));
            return null;
        }
        i8d.i("Null name");
        return null;
    }

    public final defpackage.ia0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e23.b(int):ia0");
    }
}
