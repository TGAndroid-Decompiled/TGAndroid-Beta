package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class fe1 {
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

    public fe1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = d8f.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = d8f.e(str2);
        this.c = d8f.e(str3);
        this.d = d8f.e(str4);
        this.e = d8f.e(str5);
        this.f = d8f.e(str6);
        this.g = d8f.e(str7);
        this.h = d8f.e(str8);
        this.i = d8f.e(str9);
        this.k = d8f.a(str10) == null ? c() : str10;
        this.j = d8f.e(str11) == null ? d() : str11;
        d8f.e(str12);
        d8f.b(str13);
        d8f.e(str14);
        this.l = d8f.e(str15);
    }

    public final void a(md1 md1Var) {
        f27.u();
        f27.u();
        ((e27) this.d).w();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((gk) this.i).a(new iw2((byte) 3));
                ((z03) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (md1Var.c().b.a) {
                if (!((z03) this.f).d(md1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((z03) this.f).j(((TaskCompletionSource) ((AtomicReference) md1Var.h).get()).getTask());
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

    public final void b(md1 md1Var) {
        Future<?> submit = ((j23) ((f27) this.n).b).a.submit(new a13(this, md1Var, (byte) 1));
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
        if (d8f.d((String) this.k) && !d8f.d(str2)) {
            if (d8f.c(str2, o)) {
                str = "American Express";
            } else if (d8f.c(str2, p)) {
                str = "Discover";
            } else if (d8f.c(str2, q)) {
                str = "JCB";
            } else if (d8f.c(str2, r)) {
                str = "Diners Club";
            } else if (d8f.c(str2, s)) {
                str = "Visa";
            } else if (d8f.c(str2, t)) {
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
        if (!d8f.d((String) this.j)) {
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
        f27.u();
        try {
            e27 e27Var = (e27) this.d;
            if (!new File((File) ((ng4) e27Var.c).c, (String) e27Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public fe1(ol4 ol4Var, iq5 iq5Var, b13 b13Var, t83 t83Var, gk gkVar, gk gkVar2, ng4 ng4Var, v03 v03Var, sg9 sg9Var, f27 f27Var) {
        this.b = t83Var;
        ol4Var.a();
        this.a = ol4Var.a;
        this.g = iq5Var;
        this.l = b13Var;
        this.i = gkVar;
        this.j = gkVar2;
        this.h = ng4Var;
        this.k = v03Var;
        this.m = sg9Var;
        this.n = f27Var;
        System.currentTimeMillis();
        this.c = new xp4();
    }
}
