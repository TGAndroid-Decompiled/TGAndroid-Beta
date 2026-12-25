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
public final class bs5 {
    public static final b09 b = new b09("fire-global");
    public static final b09 c = new b09("fire-count");
    public static final b09 d = new b09("last-used-date");
    public final a86 a;

    public bs5(Context context, String str) {
        this.a = new a86(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static b09 d(cx7 cx7Var, String str) {
        for (Map.Entry entry : cx7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((b09) entry.getKey()).a;
                        str3.getClass();
                        return new b09(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(cx7 cx7Var, String str) {
        b09 d2 = d(cx7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) hef.a(cx7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            cx7Var.b();
            cx7Var.a.remove(d2);
            return;
        }
        cx7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new j23(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) she.a(new xc3(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new qc0(((b09) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        j(System.currentTimeMillis());
        return arrayList;
    }

    public final synchronized void e() {
        this.a.a(new z1(this, c(System.currentTimeMillis())));
    }

    public final synchronized boolean g(long j) {
        return h(b, j);
    }

    public final synchronized boolean h(b09 b09Var, long j) {
        if (c(((Long) this.a.b(b09Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        cx7 cx7Var = (cx7) she.a(new y76(this.a, b09Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                b09 b09Var = new b09(str);
                this.a.a(new k63(this, c2, str, b09Var, (byte) 2));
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
        this.a.a(new a15() {
            @Override
            public final Object invoke(Object obj) {
                ((cx7) obj).c(bs5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
