package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class be1 {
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

    public be1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = yai.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = yai.e(str2);
        this.c = yai.e(str3);
        this.d = yai.e(str4);
        this.e = yai.e(str5);
        this.f = yai.e(str6);
        this.g = yai.e(str7);
        this.h = yai.e(str8);
        this.i = yai.e(str9);
        this.k = yai.a(str10) == null ? c() : str10;
        this.j = yai.e(str11) == null ? d() : str11;
        yai.e(str12);
        yai.b(str13);
        yai.e(str14);
        this.l = yai.e(str15);
    }

    public final void a(n39 n39Var) {
        f17.r();
        f17.r();
        ((e17) this.d).d();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((al) this.i).a(new wn2((byte) 6));
                ((fz2) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (n39Var.c().b.a) {
                if (!((fz2) this.f).d(n39Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((fz2) this.f).j(((TaskCompletionSource) ((AtomicReference) n39Var.h).get()).getTask());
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

    public final void b(n39 n39Var) {
        Future<?> submit = ((p03) ((f17) this.n).b).a.submit(new gz2(this, n39Var, (byte) 1));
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
        if (yai.d((String) this.k) && !yai.d(str2)) {
            if (yai.c(str2, o)) {
                str = "American Express";
            } else if (yai.c(str2, p)) {
                str = "Discover";
            } else if (yai.c(str2, q)) {
                str = "JCB";
            } else if (yai.c(str2, r)) {
                str = "Diners Club";
            } else if (yai.c(str2, s)) {
                str = "Visa";
            } else if (yai.c(str2, t)) {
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
        if (!yai.d((String) this.j)) {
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
        f17.r();
        try {
            e17 e17Var = (e17) this.d;
            if (!new File((File) ((xf4) e17Var.c).c, (String) e17Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public be1(rk4 rk4Var, hp5 hp5Var, hz2 hz2Var, b73 b73Var, al alVar, al alVar2, xf4 xf4Var, bz2 bz2Var, je8 je8Var, f17 f17Var) {
        this.b = b73Var;
        rk4Var.a();
        this.a = rk4Var.a;
        this.g = hp5Var;
        this.l = hz2Var;
        this.i = alVar;
        this.j = alVar2;
        this.h = xf4Var;
        this.k = bz2Var;
        this.m = je8Var;
        this.n = f17Var;
        System.currentTimeMillis();
        this.c = new oj3((byte) 23);
    }
}
