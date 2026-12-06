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
public final class dk5 {
    public static final vq8 b = new vq8("fire-global");
    public static final vq8 c = new vq8("fire-count");
    public static final vq8 d = new vq8("last-used-date");
    public final nz5 a;

    public dk5(Context context, String str) {
        this.a = new nz5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static vq8 d(ko7 ko7Var, String str) {
        for (Map.Entry entry : ko7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((vq8) entry.getKey()).a;
                        str3.getClass();
                        return new vq8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(ko7 ko7Var, String str) {
        vq8 d2 = d(ko7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) tye.a(ko7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            ko7Var.b();
            ko7Var.a.remove(d2);
            return;
        }
        ko7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new pz2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) z2e.a(new y93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new za0(((vq8) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(vq8 vq8Var, long j) {
        if (c(((Long) this.a.b(vq8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        ko7 ko7Var = (ko7) z2e.a(new lz5(this.a, vq8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                vq8 vq8Var = new vq8(str);
                this.a.a(new o33(this, c2, str, vq8Var, (byte) 2));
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
        this.a.a(new av4() {
            @Override
            public final Object invoke(Object obj) {
                ((ko7) obj).c(dk5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
