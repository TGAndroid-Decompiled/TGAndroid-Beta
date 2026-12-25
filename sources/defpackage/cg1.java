package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class cg1 {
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

    public cg1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = smf.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = smf.e(str2);
        this.c = smf.e(str3);
        this.d = smf.e(str4);
        this.e = smf.e(str5);
        this.f = smf.e(str6);
        this.g = smf.e(str7);
        this.h = smf.e(str8);
        this.i = smf.e(str9);
        this.k = smf.a(str10) == null ? c() : str10;
        this.j = smf.e(str11) == null ? d() : str11;
        smf.e(str12);
        smf.b(str13);
        smf.e(str14);
        this.l = smf.e(str15);
    }

    public final void a(jf1 jf1Var) {
        ma7.q();
        ma7.q();
        ((la7) this.d).g();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((nl) this.i).a(new es2((byte) 6));
                ((t33) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (jf1Var.c().b.a) {
                if (!((t33) this.f).d(jf1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((t33) this.f).j(((TaskCompletionSource) ((AtomicReference) jf1Var.h).get()).getTask());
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

    public final void b(jf1 jf1Var) {
        Future<?> submit = ((e53) ((ma7) this.n).b).a.submit(new u33(this, jf1Var, (byte) 1));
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
        if (smf.d((String) this.k) && !smf.d(str2)) {
            if (smf.c(str2, o)) {
                str = "American Express";
            } else if (smf.c(str2, p)) {
                str = "Discover";
            } else if (smf.c(str2, q)) {
                str = "JCB";
            } else if (smf.c(str2, r)) {
                str = "Diners Club";
            } else if (smf.c(str2, s)) {
                str = "Visa";
            } else if (smf.c(str2, t)) {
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
        if (!smf.d((String) this.j)) {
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
        ma7.q();
        try {
            la7 la7Var = (la7) this.d;
            if (!new File((File) ((yl4) la7Var.c).c, (String) la7Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public cg1(fr4 fr4Var, gy5 gy5Var, w33 w33Var, sb3 sb3Var, nl nlVar, nl nlVar2, yl4 yl4Var, p33 p33Var, ap8 ap8Var, ma7 ma7Var) {
        this.b = sb3Var;
        fr4Var.a();
        this.a = fr4Var.a;
        this.g = gy5Var;
        this.l = w33Var;
        this.i = nlVar;
        this.j = nlVar2;
        this.h = yl4Var;
        this.k = p33Var;
        this.m = ap8Var;
        this.n = ma7Var;
        System.currentTimeMillis();
        this.c = new yi4((byte) 16);
    }
}
