package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class bd1 {
    public static final String[] o = {"34", "37"};
    public static final String[] p = {"60", "62", "64", "65"};
    public static final String[] q = {"35"};
    public static final String[] r = {"300", "301", "302", "303", "304", "305", "309", "36", "38", "39"};
    public static final String[] s = {"4"};
    public static final String[] t = {"2221", "2222", "2223", "2224", "2225", "2226", "2227", "2228", "2229", "223", "224", "225", "226", "227", "228", "229", "23", "24", "25", "26", "270", "271", "2720", "50", "51", "52", "53", "54", "55"};
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;
    public Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public bd1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        String replaceAll;
        String str16;
        if (str == null) {
            replaceAll = null;
        } else {
            replaceAll = str.trim().replaceAll("\\s+|-", "");
        }
        this.a = j2f.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = j2f.e(str2);
        this.c = j2f.e(str3);
        this.d = j2f.e(str4);
        this.e = j2f.e(str5);
        this.f = j2f.e(str6);
        this.g = j2f.e(str7);
        this.h = j2f.e(str8);
        this.i = j2f.e(str9);
        this.k = j2f.a(str10) == null ? c() : str10;
        if (j2f.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        j2f.e(str12);
        j2f.b(str13);
        j2f.e(str14);
        this.l = j2f.e(str15);
    }

    public final void a(v09 v09Var) {
        vy6.v();
        vy6.v();
        ((th2) this.d).i();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((rj) this.i).a(new dz2((byte) 1));
                ((hz2) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (v09Var.c().b.a) {
                if (!((hz2) this.f).d(v09Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((hz2) this.f).j(((TaskCompletionSource) ((AtomicReference) v09Var.h).get()).getTask());
                return;
            }
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
            }
            throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
        } finally {
            e();
        }
    }

    public final void b(v09 v09Var) {
        Future<?> submit = ((r03) ((vy6) this.n).b).a.submit(new iz2(this, v09Var, (byte) 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            submit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    public final String c() {
        String str;
        String str2 = (String) this.a;
        if (j2f.d((String) this.k) && !j2f.d(str2)) {
            if (j2f.c(str2, o)) {
                str = "American Express";
            } else if (j2f.c(str2, p)) {
                str = "Discover";
            } else if (j2f.c(str2, q)) {
                str = "JCB";
            } else if (j2f.c(str2, r)) {
                str = "Diners Club";
            } else if (j2f.c(str2, s)) {
                str = "Visa";
            } else if (j2f.c(str2, t)) {
                str = "MasterCard";
            } else {
                str = "Unknown";
            }
            this.k = str;
        }
        return (String) this.k;
    }

    public final String d() {
        String str = (String) this.a;
        if (!j2f.d((String) this.j)) {
            return (String) this.j;
        }
        if (str != null && str.length() > 4) {
            String substring = str.substring(str.length() - 4, str.length());
            this.j = substring;
            return substring;
        }
        return null;
    }

    public final void e() {
        vy6.v();
        try {
            th2 th2Var = (th2) this.d;
            if (!new File((File) ((ce4) th2Var.c).c, (String) th2Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public bd1(gj4 gj4Var, xm5 xm5Var, jz2 jz2Var, y63 y63Var, rj rjVar, rj rjVar2, ce4 ce4Var, cz2 cz2Var, us8 us8Var, vy6 vy6Var) {
        this.b = y63Var;
        gj4Var.a();
        this.a = gj4Var.a;
        this.g = xm5Var;
        this.l = jz2Var;
        this.i = rjVar;
        this.j = rjVar2;
        this.h = ce4Var;
        this.k = cz2Var;
        this.m = us8Var;
        this.n = vy6Var;
        System.currentTimeMillis();
        this.c = new vn4((byte) 11);
    }
}
