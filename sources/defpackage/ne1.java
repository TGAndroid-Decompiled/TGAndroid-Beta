package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class ne1 {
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

    public ne1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = uaf.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = uaf.e(str2);
        this.c = uaf.e(str3);
        this.d = uaf.e(str4);
        this.e = uaf.e(str5);
        this.f = uaf.e(str6);
        this.g = uaf.e(str7);
        this.h = uaf.e(str8);
        this.i = uaf.e(str9);
        this.k = uaf.a(str10) == null ? c() : str10;
        this.j = uaf.e(str11) == null ? d() : str11;
        uaf.e(str12);
        uaf.b(str13);
        uaf.e(str14);
        this.l = uaf.e(str15);
    }

    public final void a(ud1 ud1Var) {
        v37.v();
        v37.v();
        ((u37) this.d).v();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((mk) this.i).a(new yw2((byte) 3));
                ((o13) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (ud1Var.c().b.a) {
                if (!((o13) this.f).d(ud1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((o13) this.f).j(((TaskCompletionSource) ((AtomicReference) ud1Var.h).get()).getTask());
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

    public final void b(ud1 ud1Var) {
        Future<?> submit = ((y23) ((v37) this.n).b).a.submit(new p13(this, ud1Var, (byte) 1));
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
        if (uaf.d((String) this.k) && !uaf.d(str2)) {
            if (uaf.c(str2, o)) {
                str = "American Express";
            } else if (uaf.c(str2, p)) {
                str = "Discover";
            } else if (uaf.c(str2, q)) {
                str = "JCB";
            } else if (uaf.c(str2, r)) {
                str = "Diners Club";
            } else if (uaf.c(str2, s)) {
                str = "Visa";
            } else if (uaf.c(str2, t)) {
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
        if (!uaf.d((String) this.j)) {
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
        v37.v();
        try {
            u37 u37Var = (u37) this.d;
            if (!new File((File) ((gh4) u37Var.c).c, (String) u37Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public ne1(im4 im4Var, is5 is5Var, q13 q13Var, k93 k93Var, mk mkVar, mk mkVar2, gh4 gh4Var, k13 k13Var, r89 r89Var, v37 v37Var) {
        this.b = k93Var;
        im4Var.a();
        this.a = im4Var.a;
        this.g = is5Var;
        this.l = q13Var;
        this.i = mkVar;
        this.j = mkVar2;
        this.h = gh4Var;
        this.k = k13Var;
        this.m = r89Var;
        this.n = v37Var;
        System.currentTimeMillis();
        this.c = new qq4();
    }
}
