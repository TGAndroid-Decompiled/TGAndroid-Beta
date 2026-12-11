package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class je1 {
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

    public je1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        String replaceAll;
        String str16;
        if (str == null) {
            replaceAll = null;
        } else {
            replaceAll = str.trim().replaceAll("\\s+|-", "");
        }
        this.a = p8f.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = p8f.e(str2);
        this.c = p8f.e(str3);
        this.d = p8f.e(str4);
        this.e = p8f.e(str5);
        this.f = p8f.e(str6);
        this.g = p8f.e(str7);
        this.h = p8f.e(str8);
        this.i = p8f.e(str9);
        this.k = p8f.a(str10) == null ? c() : str10;
        if (p8f.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        p8f.e(str12);
        p8f.b(str13);
        p8f.e(str14);
        this.l = p8f.e(str15);
    }

    public final void a(rd1 rd1Var) {
        x27.x();
        x27.x();
        ((w27) this.d).r();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((lk) this.i).a(new lw2((byte) 3));
                ((b13) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (rd1Var.c().b.a) {
                if (!((b13) this.f).d(rd1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((b13) this.f).j(((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).getTask());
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

    public final void b(rd1 rd1Var) {
        Future<?> submit = ((m23) ((x27) this.n).b).a.submit(new c13(this, rd1Var, (byte) 1));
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
        if (p8f.d((String) this.k) && !p8f.d(str2)) {
            if (p8f.c(str2, o)) {
                str = "American Express";
            } else if (p8f.c(str2, p)) {
                str = "Discover";
            } else if (p8f.c(str2, q)) {
                str = "JCB";
            } else if (p8f.c(str2, r)) {
                str = "Diners Club";
            } else if (p8f.c(str2, s)) {
                str = "Visa";
            } else if (p8f.c(str2, t)) {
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
        if (!p8f.d((String) this.j)) {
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
        x27.x();
        try {
            w27 w27Var = (w27) this.d;
            if (!new File((File) ((qg4) w27Var.c).c, (String) w27Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public je1(sl4 sl4Var, lr5 lr5Var, e13 e13Var, w83 w83Var, lk lkVar, lk lkVar2, qg4 qg4Var, x03 x03Var, av4 av4Var, x27 x27Var) {
        this.b = w83Var;
        sl4Var.a();
        this.a = sl4Var.a;
        this.g = lr5Var;
        this.l = e13Var;
        this.i = lkVar;
        this.j = lkVar2;
        this.h = qg4Var;
        this.k = x03Var;
        this.m = av4Var;
        this.n = x27Var;
        System.currentTimeMillis();
        this.c = new bq4();
    }
}
