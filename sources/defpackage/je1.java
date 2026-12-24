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
        this.a = eef.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = eef.e(str2);
        this.c = eef.e(str3);
        this.d = eef.e(str4);
        this.e = eef.e(str5);
        this.f = eef.e(str6);
        this.g = eef.e(str7);
        this.h = eef.e(str8);
        this.i = eef.e(str9);
        this.k = eef.a(str10) == null ? c() : str10;
        if (eef.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        eef.e(str12);
        eef.b(str13);
        eef.e(str14);
        this.l = eef.e(str15);
    }

    public final void a(rd1 rd1Var) {
        b57.u();
        b57.u();
        ((vj2) this.d).u();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((mk) this.i).a(new vw2((byte) 3));
                ((l13) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (rd1Var.c().b.a) {
                if (!((l13) this.f).d(rd1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((l13) this.f).j(((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).getTask());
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
        Future<?> submit = ((w23) ((b57) this.n).b).a.submit(new m13(this, rd1Var, (byte) 1));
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
        if (eef.d((String) this.k) && !eef.d(str2)) {
            if (eef.c(str2, o)) {
                str = "American Express";
            } else if (eef.c(str2, p)) {
                str = "Discover";
            } else if (eef.c(str2, q)) {
                str = "JCB";
            } else if (eef.c(str2, r)) {
                str = "Diners Club";
            } else if (eef.c(str2, s)) {
                str = "Visa";
            } else if (eef.c(str2, t)) {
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
        if (!eef.d((String) this.j)) {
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
        b57.u();
        try {
            vj2 vj2Var = (vj2) this.d;
            if (!new File((File) ((eh4) vj2Var.c).c, (String) vj2Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public je1(dm4 dm4Var, ws5 ws5Var, o13 o13Var, f93 f93Var, mk mkVar, mk mkVar2, eh4 eh4Var, h13 h13Var, k59 k59Var, b57 b57Var) {
        this.b = f93Var;
        dm4Var.a();
        this.a = dm4Var.a;
        this.g = ws5Var;
        this.l = o13Var;
        this.i = mkVar;
        this.j = mkVar2;
        this.h = eh4Var;
        this.k = h13Var;
        this.m = k59Var;
        this.n = b57Var;
        System.currentTimeMillis();
        this.c = new fn4((byte) 13);
    }
}
