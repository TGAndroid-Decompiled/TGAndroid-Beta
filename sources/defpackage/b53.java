package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class b53 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final ky5 b;
    public final et c;
    public final ct4 d;
    public final lf1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        ds1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        ds1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public b53(Context context, ky5 ky5Var, et etVar, ct4 ct4Var, lf1 lf1Var) {
        this.a = context;
        this.b = ky5Var;
        this.c = etVar;
        this.d = ct4Var;
        this.e = lf1Var;
    }

    public static sb0 c(omd omdVar, int i) {
        sb0 sb0Var;
        String str = (String) omdVar.c;
        String str2 = (String) omdVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) omdVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        omd omdVar2 = (omd) omdVar.e;
        if (i >= 8) {
            omd omdVar3 = omdVar2;
            while (omdVar3 != null) {
                omdVar3 = (omd) omdVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (omdVar2 != null && i3 == 0) {
                sb0Var = c(omdVar2, i + 1);
            } else {
                sb0Var = null;
            }
            if (b == 1) {
                return new sb0(str, str2, d, sb0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            w5c.h(ax2.o("Missing required properties:", sb));
            return null;
        }
        uod.j("Null frames");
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

    public static tb0 e() {
        return new tb0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        et etVar = this.c;
        String str = etVar.e;
        if (str != null) {
            String str2 = etVar.b;
            if (b == 3) {
                return Collections.singletonList(new rb0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            w5c.h(ax2.o("Missing required properties:", sb));
            return null;
        }
        uod.j("Null name");
        return null;
    }

    public final defpackage.zb0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b53.b(int):zb0");
    }
}
