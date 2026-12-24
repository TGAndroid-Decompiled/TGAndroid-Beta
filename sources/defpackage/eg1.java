package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class eg1 {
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

    public eg1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = aof.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = aof.e(str2);
        this.c = aof.e(str3);
        this.d = aof.e(str4);
        this.e = aof.e(str5);
        this.f = aof.e(str6);
        this.g = aof.e(str7);
        this.h = aof.e(str8);
        this.i = aof.e(str9);
        this.k = aof.a(str10) == null ? c() : str10;
        this.j = aof.e(str11) == null ? d() : str11;
        aof.e(str12);
        aof.b(str13);
        aof.e(str14);
        this.l = aof.e(str15);
    }

    public final void a(lf1 lf1Var) {
        bb7.q();
        bb7.q();
        ((ab7) this.d).g();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((nl) this.i).a(new gs2((byte) 6));
                ((v33) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (lf1Var.c().b.a) {
                if (!((v33) this.f).d(lf1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((v33) this.f).j(((TaskCompletionSource) ((AtomicReference) lf1Var.h).get()).getTask());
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

    public final void b(lf1 lf1Var) {
        Future<?> submit = ((g53) ((bb7) this.n).b).a.submit(new w33(this, lf1Var, (byte) 1));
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
        if (aof.d((String) this.k) && !aof.d(str2)) {
            if (aof.c(str2, o)) {
                str = "American Express";
            } else if (aof.c(str2, p)) {
                str = "Discover";
            } else if (aof.c(str2, q)) {
                str = "JCB";
            } else if (aof.c(str2, r)) {
                str = "Diners Club";
            } else if (aof.c(str2, s)) {
                str = "Visa";
            } else if (aof.c(str2, t)) {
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
        if (!aof.d((String) this.j)) {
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
        bb7.q();
        try {
            ab7 ab7Var = (ab7) this.d;
            if (!new File((File) ((am4) ab7Var.c).c, (String) ab7Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public eg1(hr4 hr4Var, ky5 ky5Var, y33 y33Var, ub3 ub3Var, nl nlVar, nl nlVar2, am4 am4Var, r33 r33Var, zp8 zp8Var, bb7 bb7Var) {
        this.b = ub3Var;
        hr4Var.a();
        this.a = hr4Var.a;
        this.g = ky5Var;
        this.l = y33Var;
        this.i = nlVar;
        this.j = nlVar2;
        this.h = am4Var;
        this.k = r33Var;
        this.m = zp8Var;
        this.n = bb7Var;
        System.currentTimeMillis();
        this.c = new aj4((byte) 16);
    }
}
