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
public final class fj5 {
    public static final hp8 b = new hp8("fire-global");
    public static final hp8 c = new hp8("fire-count");
    public static final hp8 d = new hp8("last-used-date");
    public final ty5 a;

    public fj5(Context context, String str) {
        this.a = new ty5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static hp8 d(in7 in7Var, String str) {
        for (Map.Entry entry : in7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((hp8) entry.getKey()).a;
                        str3.getClass();
                        return new hp8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(in7 in7Var, String str) {
        hp8 d2 = d(in7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) r1i.a(in7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            in7Var.b();
            in7Var.a.remove(d2);
            return;
        }
        in7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new vx2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) v4h.a(new g83(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new tb0(((hp8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(hp8 hp8Var, long j) {
        if (c(((Long) this.a.b(hp8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        in7 in7Var = (in7) v4h.a(new ry5(this.a, hp8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                hp8 hp8Var = new hp8(str);
                this.a.a(new u13(this, c2, str, hp8Var, (byte) 2));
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
        this.a.a(new hu4() {
            @Override
            public final Object invoke(Object obj) {
                ((in7) obj).c(fj5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
