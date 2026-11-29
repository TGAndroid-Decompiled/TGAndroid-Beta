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
public final class nh5 {
    public static final lm8 b = new lm8("fire-global");
    public static final lm8 c = new lm8("fire-count");
    public static final lm8 d = new lm8("last-used-date");
    public final ww5 a;

    public nh5(Context context, String str) {
        this.a = new ww5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static lm8 d(wl7 wl7Var, String str) {
        for (Map.Entry entry : wl7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((lm8) entry.getKey()).a;
                        str3.getClass();
                        return new lm8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(wl7 wl7Var, String str) {
        lm8 d2 = d(wl7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) pte.a(wl7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            wl7Var.b();
            wl7Var.a.remove(d2);
            return;
        }
        wl7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new ty2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) pxd.a(new c93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new wa0(((lm8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(lm8 lm8Var, long j) {
        if (c(((Long) this.a.b(lm8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        wl7 wl7Var = (wl7) pxd.a(new uw5(this.a, lm8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                lm8 lm8Var = new lm8(str);
                this.a.a(new s23(this, c2, str, lm8Var, (byte) 2));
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
        this.a.a(new ws4() {
            @Override
            public final Object invoke(Object obj) {
                ((wl7) obj).c(nh5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
