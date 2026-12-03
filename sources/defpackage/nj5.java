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
public final class nj5 {
    public static final ep8 b = new ep8("fire-global");
    public static final ep8 c = new ep8("fire-count");
    public static final ep8 d = new ep8("last-used-date");
    public final wy5 a;

    public nj5(Context context, String str) {
        this.a = new wy5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static ep8 d(sn7 sn7Var, String str) {
        for (Map.Entry entry : sn7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((ep8) entry.getKey()).a;
                        str3.getClass();
                        return new ep8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(sn7 sn7Var, String str) {
        ep8 d2 = d(sn7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) ywe.a(sn7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            sn7Var.b();
            sn7Var.a.remove(d2);
            return;
        }
        sn7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new kz2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) e1e.a(new t93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new ta0(((ep8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(ep8 ep8Var, long j) {
        if (c(((Long) this.a.b(ep8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        sn7 sn7Var = (sn7) e1e.a(new uy5(this.a, ep8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                ep8 ep8Var = new ep8(str);
                this.a.a(new j33(this, c2, str, ep8Var, (byte) 2));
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
        this.a.a(new lu4() {
            @Override
            public final Object invoke(Object obj) {
                ((sn7) obj).c(nj5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
