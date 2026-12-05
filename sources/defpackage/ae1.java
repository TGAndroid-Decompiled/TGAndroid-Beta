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
        String replaceAll;
        String str16;
        if (str == null) {
            replaceAll = null;
        } else {
            replaceAll = str.trim().replaceAll("\\s+|-", "");
        }
        this.a = y7f.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = y7f.e(str2);
        this.c = y7f.e(str3);
        this.d = y7f.e(str4);
        this.e = y7f.e(str5);
        this.f = y7f.e(str6);
        this.g = y7f.e(str7);
        this.h = y7f.e(str8);
        this.i = y7f.e(str9);
        this.k = y7f.a(str10) == null ? c() : str10;
        if (y7f.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        y7f.e(str12);
        y7f.b(str13);
        y7f.e(str14);
        this.l = y7f.e(str15);
    }

    public final void a(hd1 hd1Var) {
        z17.y();
        z17.y();
        ((y17) this.d).A();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((ak) this.i).a(new dw2((byte) 3));
                ((u03) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (hd1Var.c().b.a) {
                if (!((u03) this.f).d(hd1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((u03) this.f).j(((TaskCompletionSource) ((AtomicReference) hd1Var.h).get()).getTask());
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

    public final void b(hd1 hd1Var) {
        Future<?> submit = ((e23) ((z17) this.n).b).a.submit(new v03(this, hd1Var, (byte) 1));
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
        if (y7f.d((String) this.k) && !y7f.d(str2)) {
            if (y7f.c(str2, o)) {
                str = "American Express";
            } else if (y7f.c(str2, p)) {
                str = "Discover";
            } else if (y7f.c(str2, q)) {
                str = "JCB";
            } else if (y7f.c(str2, r)) {
                str = "Diners Club";
            } else if (y7f.c(str2, s)) {
                str = "Visa";
            } else if (y7f.c(str2, t)) {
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
        if (!y7f.d((String) this.j)) {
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
        z17.y();
        try {
            y17 y17Var = (y17) this.d;
            if (!new File((File) ((jg4) y17Var.c).c, (String) y17Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public ae1(ml4 ml4Var, bq5 bq5Var, w03 w03Var, o83 o83Var, ak akVar, ak akVar2, jg4 jg4Var, q03 q03Var, mc9 mc9Var, z17 z17Var) {
        this.b = o83Var;
        ml4Var.a();
        this.a = ml4Var.a;
        this.g = bq5Var;
        this.l = w03Var;
        this.i = akVar;
        this.j = akVar2;
        this.h = jg4Var;
        this.k = q03Var;
        this.m = mc9Var;
        this.n = z17Var;
        System.currentTimeMillis();
        this.c = new nm4((byte) 13);
    }
}
