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
public final class sg5 {
    public static final bm8 b = new bm8("fire-global");
    public static final bm8 c = new bm8("fire-count");
    public static final bm8 d = new bm8("last-used-date");
    public final bw5 a;

    public sg5(Context context, String str) {
        this.a = new bw5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static bm8 d(bl7 bl7Var, String str) {
        for (Map.Entry entry : bl7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((bm8) entry.getKey()).a;
                        str3.getClass();
                        return new bm8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(bl7 bl7Var, String str) {
        bm8 d2 = d(bl7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) bte.a(bl7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            bl7Var.b();
            bl7Var.a.remove(d2);
            return;
        }
        bl7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new wx2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) vwd.a(new d83(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new w90(((bm8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(bm8 bm8Var, long j) {
        if (c(((Long) this.a.b(bm8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        bl7 bl7Var = (bl7) vwd.a(new zv5(this.a, bm8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                bm8 bm8Var = new bm8(str);
                this.a.a(new v13(this, c2, str, bm8Var, (byte) 2));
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
        this.a.a(new rs4() {
            @Override
            public final Object invoke(Object obj) {
                ((bl7) obj).c(sg5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
