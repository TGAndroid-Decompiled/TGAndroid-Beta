package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class nd1 {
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

    public nd1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        String replaceAll;
        String str16;
        if (str == null) {
            replaceAll = null;
        } else {
            replaceAll = str.trim().replaceAll("\\s+|-", "");
        }
        this.a = e5f.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = e5f.e(str2);
        this.c = e5f.e(str3);
        this.d = e5f.e(str4);
        this.e = e5f.e(str5);
        this.f = e5f.e(str6);
        this.g = e5f.e(str7);
        this.h = e5f.e(str8);
        this.i = e5f.e(str9);
        this.k = e5f.a(str10) == null ? c() : str10;
        if (e5f.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        e5f.e(str12);
        e5f.b(str13);
        e5f.e(str14);
        this.l = e5f.e(str15);
    }

    public final void a(uc1 uc1Var) {
        u07.y();
        u07.y();
        ((t07) this.d).B();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((rj) this.i).a(new kv2((byte) 3));
                ((b03) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (uc1Var.c().b.a) {
                if (!((b03) this.f).d(uc1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((b03) this.f).j(((TaskCompletionSource) ((AtomicReference) uc1Var.h).get()).getTask());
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

    public final void b(uc1 uc1Var) {
        Future<?> submit = ((l13) ((u07) this.n).b).a.submit(new c03(this, uc1Var, (byte) 1));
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
        if (e5f.d((String) this.k) && !e5f.d(str2)) {
            if (e5f.c(str2, o)) {
                str = "American Express";
            } else if (e5f.c(str2, p)) {
                str = "Discover";
            } else if (e5f.c(str2, q)) {
                str = "JCB";
            } else if (e5f.c(str2, r)) {
                str = "Diners Club";
            } else if (e5f.c(str2, s)) {
                str = "Visa";
            } else if (e5f.c(str2, t)) {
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
        if (!e5f.d((String) this.j)) {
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
        u07.y();
        try {
            t07 t07Var = (t07) this.d;
            if (!new File((File) ((df4) t07Var.c).c, (String) t07Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public nd1(ik4 ik4Var, yo5 yo5Var, d03 d03Var, v73 v73Var, rj rjVar, rj rjVar2, df4 df4Var, xz2 xz2Var, tm8 tm8Var, u07 u07Var) {
        this.b = v73Var;
        ik4Var.a();
        this.a = ik4Var.a;
        this.g = yo5Var;
        this.l = d03Var;
        this.i = rjVar;
        this.j = rjVar2;
        this.h = df4Var;
        this.k = xz2Var;
        this.m = tm8Var;
        this.n = u07Var;
        System.currentTimeMillis();
        this.c = new jl4((byte) 13);
    }
}
