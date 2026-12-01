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
public final class ti5 {
    public static final mo8 b = new mo8("fire-global");
    public static final mo8 c = new mo8("fire-count");
    public static final mo8 d = new mo8("last-used-date");
    public final cy5 a;

    public ti5(Context context, String str) {
        this.a = new cy5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static mo8 d(cn7 cn7Var, String str) {
        for (Map.Entry entry : cn7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((mo8) entry.getKey()).a;
                        str3.getClass();
                        return new mo8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(cn7 cn7Var, String str) {
        mo8 d2 = d(cn7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) xve.a(cn7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            cn7Var.b();
            cn7Var.a.remove(d2);
            return;
        }
        cn7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new ry2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) b0e.a(new a93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new ga0(((mo8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(mo8 mo8Var, long j) {
        if (c(((Long) this.a.b(mo8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        cn7 cn7Var = (cn7) b0e.a(new ay5(this.a, mo8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                mo8 mo8Var = new mo8(str);
                this.a.a(new q23(this, c2, str, mo8Var, (byte) 2));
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
        this.a.a(new st4() {
            @Override
            public final Object invoke(Object obj) {
                ((cn7) obj).c(ti5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
