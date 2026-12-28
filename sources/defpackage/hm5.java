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
public final class hm5 {
    public static final ms8 b = new ms8("fire-global");
    public static final ms8 c = new ms8("fire-count");
    public static final ms8 d = new ms8("last-used-date");
    public final d26 a;

    public hm5(Context context, String str) {
        this.a = new d26(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static ms8 d(iq7 iq7Var, String str) {
        for (Map.Entry entry : iq7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((ms8) entry.getKey()).a;
                        str3.getClass();
                        return new ms8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(iq7 iq7Var, String str) {
        ms8 d2 = d(iq7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) sph.a(iq7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            iq7Var.b();
            iq7Var.a.remove(d2);
            return;
        }
        iq7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new iz2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) zsg.a(new u93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new yb0(((ms8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(ms8 ms8Var, long j) {
        if (c(((Long) this.a.b(ms8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        iq7 iq7Var = (iq7) zsg.a(new b26(this.a, ms8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                ms8 ms8Var = new ms8(str);
                this.a.a(new h33(this, c2, str, ms8Var, (byte) 2));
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
        this.a.a(new ww4() {
            @Override
            public final Object invoke(Object obj) {
                ((iq7) obj).c(hm5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
