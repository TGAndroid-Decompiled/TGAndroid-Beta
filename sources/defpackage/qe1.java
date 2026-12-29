package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class qe1 {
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

    public qe1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = v1i.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = v1i.e(str2);
        this.c = v1i.e(str3);
        this.d = v1i.e(str4);
        this.e = v1i.e(str5);
        this.f = v1i.e(str6);
        this.g = v1i.e(str7);
        this.h = v1i.e(str8);
        this.i = v1i.e(str9);
        this.k = v1i.a(str10) == null ? c() : str10;
        this.j = v1i.e(str11) == null ? d() : str11;
        v1i.e(str12);
        v1i.b(str13);
        v1i.e(str14);
        this.l = v1i.e(str15);
    }

    public final void a(w89 w89Var) {
        d57.w();
        d57.w();
        ((gj2) this.d).A();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((yk) this.i).a(new kp2((byte) 6));
                ((u03) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (w89Var.c().b.a) {
                if (!((u03) this.f).d(w89Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((u03) this.f).j(((TaskCompletionSource) ((AtomicReference) w89Var.h).get()).getTask());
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

    public final void b(w89 w89Var) {
        Future<?> submit = ((e23) ((d57) this.n).b).a.submit(new v03(this, w89Var, (byte) 1));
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
        if (v1i.d((String) this.k) && !v1i.d(str2)) {
            if (v1i.c(str2, o)) {
                str = "American Express";
            } else if (v1i.c(str2, p)) {
                str = "Discover";
            } else if (v1i.c(str2, q)) {
                str = "JCB";
            } else if (v1i.c(str2, r)) {
                str = "Diners Club";
            } else if (v1i.c(str2, s)) {
                str = "Visa";
            } else if (v1i.c(str2, t)) {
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
        if (!v1i.d((String) this.j)) {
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
        d57.w();
        try {
            gj2 gj2Var = (gj2) this.d;
            if (!new File((File) ((bi4) gj2Var.c).c, (String) gj2Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public qe1(en4 en4Var, os5 os5Var, w03 w03Var, q83 q83Var, yk ykVar, yk ykVar2, bi4 bi4Var, q03 q03Var, hj8 hj8Var, d57 d57Var) {
        this.b = q83Var;
        en4Var.a();
        this.a = en4Var.a;
        this.g = os5Var;
        this.l = w03Var;
        this.i = ykVar;
        this.j = ykVar2;
        this.h = bi4Var;
        this.k = q03Var;
        this.m = hj8Var;
        this.n = d57Var;
        System.currentTimeMillis();
        this.c = new ey3((byte) 21);
    }
}
