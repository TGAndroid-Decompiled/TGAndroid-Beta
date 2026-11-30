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
        this.a = c4f.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = c4f.e(str2);
        this.c = c4f.e(str3);
        this.d = c4f.e(str4);
        this.e = c4f.e(str5);
        this.f = c4f.e(str6);
        this.g = c4f.e(str7);
        this.h = c4f.e(str8);
        this.i = c4f.e(str9);
        this.k = c4f.a(str10) == null ? c() : str10;
        this.j = c4f.e(str11) == null ? d() : str11;
        c4f.e(str12);
        c4f.b(str13);
        c4f.e(str14);
        this.l = c4f.e(str15);
    }

    public final void a(jc1 jc1Var) {
        wz6.w();
        wz6.w();
        ((uh2) this.d).r();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((sj) this.i).a(new ru2((byte) 3));
                ((iz2) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (jc1Var.c().b.a) {
                if (!((iz2) this.f).d(jc1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((iz2) this.f).j(((TaskCompletionSource) ((AtomicReference) jc1Var.h).get()).getTask());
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

    public final void b(jc1 jc1Var) {
        Future<?> submit = ((s03) ((wz6) this.n).b).a.submit(new jz2(this, jc1Var, (byte) 1));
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
        if (c4f.d((String) this.k) && !c4f.d(str2)) {
            if (c4f.c(str2, o)) {
                str = "American Express";
            } else if (c4f.c(str2, p)) {
                str = "Discover";
            } else if (c4f.c(str2, q)) {
                str = "JCB";
            } else if (c4f.c(str2, r)) {
                str = "Diners Club";
            } else if (c4f.c(str2, s)) {
                str = "Visa";
            } else if (c4f.c(str2, t)) {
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
        if (!c4f.d((String) this.j)) {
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
        wz6.w();
        try {
            uh2 uh2Var = (uh2) this.d;
            if (!new File((File) ((ie4) uh2Var.c).c, (String) uh2Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public bd1(mj4 mj4Var, bo5 bo5Var, kz2 kz2Var, b73 b73Var, sj sjVar, sj sjVar2, ie4 ie4Var, ez2 ez2Var, du8 du8Var, wz6 wz6Var) {
        this.b = b73Var;
        mj4Var.a();
        this.a = mj4Var.a;
        this.g = bo5Var;
        this.l = kz2Var;
        this.i = sjVar;
        this.j = sjVar2;
        this.h = ie4Var;
        this.k = ez2Var;
        this.m = du8Var;
        this.n = wz6Var;
        System.currentTimeMillis();
        this.c = new ao4((byte) 11);
    }
}
