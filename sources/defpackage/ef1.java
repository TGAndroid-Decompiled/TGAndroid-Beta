package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class ef1 {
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

    public ef1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        String replaceAll;
        String str16;
        if (str == null) {
            replaceAll = null;
        } else {
            replaceAll = str.trim().replaceAll("\\s+|-", "");
        }
        this.a = nlf.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = nlf.e(str2);
        this.c = nlf.e(str3);
        this.d = nlf.e(str4);
        this.e = nlf.e(str5);
        this.f = nlf.e(str6);
        this.g = nlf.e(str7);
        this.h = nlf.e(str8);
        this.i = nlf.e(str9);
        this.k = nlf.a(str10) == null ? c() : str10;
        if (nlf.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        nlf.e(str12);
        nlf.b(str13);
        nlf.e(str14);
        this.l = nlf.e(str15);
    }

    public final void a(le1 le1Var) {
        p97.s();
        p97.s();
        ((yk2) this.d).h();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((nk) this.i).a(new dr2((byte) 6));
                ((t23) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (le1Var.c().b.a) {
                if (!((t23) this.f).d(le1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((t23) this.f).j(((TaskCompletionSource) ((AtomicReference) le1Var.h).get()).getTask());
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

    public final void b(le1 le1Var) {
        Future<?> submit = ((d43) ((p97) this.n).b).a.submit(new u23(this, le1Var, (byte) 1));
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
        if (nlf.d((String) this.k) && !nlf.d(str2)) {
            if (nlf.c(str2, o)) {
                str = "American Express";
            } else if (nlf.c(str2, p)) {
                str = "Discover";
            } else if (nlf.c(str2, q)) {
                str = "JCB";
            } else if (nlf.c(str2, r)) {
                str = "Diners Club";
            } else if (nlf.c(str2, s)) {
                str = "Visa";
            } else if (nlf.c(str2, t)) {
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
        if (!nlf.d((String) this.j)) {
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
        p97.s();
        try {
            yk2 yk2Var = (yk2) this.d;
            if (!new File((File) ((wk4) yk2Var.c).c, (String) yk2Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public ef1(aq4 aq4Var, dx5 dx5Var, v23 v23Var, qa3 qa3Var, nk nkVar, nk nkVar2, wk4 wk4Var, p23 p23Var, pf9 pf9Var, p97 p97Var) {
        this.b = qa3Var;
        aq4Var.a();
        this.a = aq4Var.a;
        this.g = dx5Var;
        this.l = v23Var;
        this.i = nkVar;
        this.j = nkVar2;
        this.h = wk4Var;
        this.k = p23Var;
        this.m = pf9Var;
        this.n = p97Var;
        System.currentTimeMillis();
        this.c = new bb4((byte) 17);
    }
}
