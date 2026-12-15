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
public final class bm5 {
    public static final qs8 b = new qs8("fire-global");
    public static final qs8 c = new qs8("fire-count");
    public static final qs8 d = new qs8("last-used-date");
    public final l16 a;

    public bm5(Context context, String str) {
        this.a = new l16(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static qs8 d(aq7 aq7Var, String str) {
        for (Map.Entry entry : aq7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((qs8) entry.getKey()).a;
                        str3.getClass();
                        return new qs8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(aq7 aq7Var, String str) {
        qs8 d2 = d(aq7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) g1f.a(aq7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            aq7Var.b();
            aq7Var.a.remove(d2);
            return;
        }
        aq7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new e03(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) d5e.a(new pa3(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new fb0(((qs8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(qs8 qs8Var, long j) {
        if (c(((Long) this.a.b(qs8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        aq7 aq7Var = (aq7) d5e.a(new j16(this.a, qs8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                qs8 qs8Var = new qs8(str);
                this.a.a(new f43(this, c2, str, qs8Var, (byte) 2));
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
        this.a.a(new qv4() {
            @Override
            public final Object invoke(Object obj) {
                ((aq7) obj).c(bm5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
