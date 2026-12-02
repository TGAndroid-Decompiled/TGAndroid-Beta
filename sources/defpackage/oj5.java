package defpackage;

import android.content.Context;
import android.os.Build;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
public final class oj5 {
    public static final fp8 b = new fp8("fire-global");
    public static final fp8 c = new fp8("fire-count");
    public static final fp8 d = new fp8("last-used-date");
    public final xy5 a;

    public oj5(Context context, String str) {
        this.a = new xy5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static fp8 d(tn7 tn7Var, String str) {
        for (Map.Entry entry : tn7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((fp8) entry.getKey()).a;
                        str3.getClass();
                        return new fp8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(tn7 tn7Var, String str) {
        fp8 d2 = d(tn7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) zwe.a(tn7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            tn7Var.b();
            tn7Var.a.remove(d2);
            return;
        }
        tn7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new kz2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) f1e.a(new t93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new ta0(((fp8) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        j(System.currentTimeMillis());
        return arrayList;
    }

    public final synchronized void e() {
        this.a.a(new a2(this, c(System.currentTimeMillis())));
    }

    public final synchronized boolean g(long j) {
        return h(b, j);
    }

    public final synchronized boolean h(fp8 fp8Var, long j) {
        if (c(((Long) this.a.b(fp8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        tn7 tn7Var = (tn7) f1e.a(new vy5(this.a, fp8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                fp8 fp8Var = new fp8(str);
                this.a.a(new j33(this, c2, str, fp8Var, (byte) 2));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void j(final long j) {
        this.a.a(new mu4() {
            @Override
            public final Object invoke(Object obj) {
                ((tn7) obj).c(oj5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
