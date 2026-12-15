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
public final class gm5 {
    public static final ws8 b = new ws8("fire-global");
    public static final ws8 c = new ws8("fire-count");
    public static final ws8 d = new ws8("last-used-date");
    public final q16 a;

    public gm5(Context context, String str) {
        this.a = new q16(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static ws8 d(gq7 gq7Var, String str) {
        for (Map.Entry entry : gq7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((ws8) entry.getKey()).a;
                        str3.getClass();
                        return new ws8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(gq7 gq7Var, String str) {
        ws8 d2 = d(gq7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) u1f.a(gq7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            gq7Var.b();
            gq7Var.a.remove(d2);
            return;
        }
        gq7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new e03(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) r5e.a(new pa3(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new fb0(((ws8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(ws8 ws8Var, long j) {
        if (c(((Long) this.a.b(ws8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        gq7 gq7Var = (gq7) r5e.a(new o16(this.a, ws8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                ws8 ws8Var = new ws8(str);
                this.a.a(new f43(this, c2, str, ws8Var, (byte) 2));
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
        this.a.a(new vv4() {
            @Override
            public final Object invoke(Object obj) {
                ((gq7) obj).c(gm5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
