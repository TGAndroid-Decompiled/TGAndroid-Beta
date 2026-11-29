package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class ae1 {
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

    public ae1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = v2f.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = v2f.e(str2);
        this.c = v2f.e(str3);
        this.d = v2f.e(str4);
        this.e = v2f.e(str5);
        this.f = v2f.e(str6);
        this.g = v2f.e(str7);
        this.h = v2f.e(str8);
        this.i = v2f.e(str9);
        this.k = v2f.a(str10) == null ? c() : str10;
        this.j = v2f.e(str11) == null ? d() : str11;
        v2f.e(str12);
        v2f.b(str13);
        v2f.e(str14);
        this.l = v2f.e(str15);
    }

    public final void a(d19 d19Var) {
        oz6.w();
        oz6.w();
        ((nz6) this.d).l();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((sk) this.i).a(new mv2((byte) 3));
                ((d03) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (d19Var.c().b.a) {
                if (!((d03) this.f).d(d19Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((d03) this.f).j(((TaskCompletionSource) ((AtomicReference) d19Var.h).get()).getTask());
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

    public final void b(d19 d19Var) {
        Future<?> submit = ((n13) ((oz6) this.n).b).a.submit(new e03(this, d19Var, (byte) 1));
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
        if (v2f.d((String) this.k) && !v2f.d(str2)) {
            if (v2f.c(str2, o)) {
                str = "American Express";
            } else if (v2f.c(str2, p)) {
                str = "Discover";
            } else if (v2f.c(str2, q)) {
                str = "JCB";
            } else if (v2f.c(str2, r)) {
                str = "Diners Club";
            } else if (v2f.c(str2, s)) {
                str = "Visa";
            } else if (v2f.c(str2, t)) {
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
        if (!v2f.d((String) this.j)) {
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
        oz6.w();
        try {
            nz6 nz6Var = (nz6) this.d;
            if (!new File((File) ((je4) nz6Var.c).c, (String) nz6Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public ae1(oj4 oj4Var, sn5 sn5Var, f03 f03Var, x73 x73Var, sk skVar, sk skVar2, je4 je4Var, zz2 zz2Var, et8 et8Var, oz6 oz6Var) {
        this.b = x73Var;
        oj4Var.a();
        this.a = oj4Var.a;
        this.g = sn5Var;
        this.l = f03Var;
        this.i = skVar;
        this.j = skVar2;
        this.h = je4Var;
        this.k = zz2Var;
        this.m = et8Var;
        this.n = oz6Var;
        System.currentTimeMillis();
        this.c = new pk4((byte) 13);
    }
}
