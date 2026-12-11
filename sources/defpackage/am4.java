package defpackage;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
public final class am4 implements bm4 {
    public static final Object l = new Object();
    public final sl4 a;
    public final yl4 b;
    public final bq4 c;
    public final blc d;
    public final z76 e;
    public final Object f;
    public final ExecutorService g;
    public final fga h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public am4(sl4 sl4Var, v49 v49Var, ExecutorService executorService, fga fgaVar) {
        sl4Var.a();
        yl4 yl4Var = new yl4(sl4Var.a, v49Var);
        bq4 bq4Var = new bq4(sl4Var);
        rje rjeVar = rje.E;
        rje rjeVar2 = rjeVar;
        if (rjeVar == null) {
            ?? obj = new Object();
            rje.E = obj;
            rjeVar2 = obj;
        }
        blc blcVar = blc.c;
        if (blcVar == null) {
            blcVar = new blc(rjeVar2);
            blc.c = blcVar;
        }
        z76 z76Var = new z76(new rs2(sl4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = sl4Var;
        this.b = yl4Var;
        this.c = bq4Var;
        this.d = blcVar;
        this.e = z76Var;
        this.g = executorService;
        this.h = fgaVar;
    }

    public final void a(s8b s8bVar) {
        synchronized (this.f) {
            this.k.add(s8bVar);
        }
    }

    public final synchronized void b(qb0 qb0Var, qb0 qb0Var2) {
        boolean z;
        boolean z2 = false;
        if (qb0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = qb0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(qb0Var.a, str)) {
                z2 = true;
            } else {
                if (qb0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((em4) it.next()).a;
                if (firebaseMessaging.d() != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "FID Change detected! Triggering re-sync");
                    }
                    firebaseMessaging.h();
                }
            }
        }
    }

    public final void c() {
        qb0 D;
        synchronized (l) {
            sl4 sl4Var = this.a;
            sl4Var.a();
            w27 d = w27.d(sl4Var.a);
            D = this.c.D();
            int i = D.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(D);
                bq4 bq4Var = this.c;
                pb0 a = D.a();
                a.a = i2;
                a.b = 3;
                D = a.a();
                bq4Var.v(D);
            }
            if (d != null) {
                d.N();
            }
        }
        l(D);
        this.h.execute(new zl4(this, (byte) 2));
    }

    public final qb0 d(qb0 qb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        ac0 ac0Var;
        sl4 sl4Var = this.a;
        sl4Var.a();
        String str2 = sl4Var.c.a;
        String str3 = qb0Var.a;
        sl4Var.a();
        String str4 = sl4Var.c.h;
        String str5 = qb0Var.d;
        yl4 yl4Var = this.b;
        cf1 cf1Var = yl4Var.c;
        if (cf1Var.c()) {
            URL a = yl4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = yl4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    yl4.h(c);
                    responseCode = c.getResponseCode();
                    cf1Var.e(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (IOException | AssertionError unused) {
                    httpURLConnection = c;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
                if (z) {
                    ac0Var = yl4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    yl4.b(c, null, str2, str4);
                    httpURLConnection = c;
                    try {
                    } catch (IOException | AssertionError unused2) {
                        continue;
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        throw th;
                    }
                    if (responseCode != 401 && responseCode != 404) {
                        if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                if (((byte) (0 | 1)) == 1) {
                                    ac0 ac0Var2 = new ac0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    ac0Var = ac0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new d50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        ac0 ac0Var3 = new ac0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        ac0Var = ac0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = zr8.F(ac0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            pb0 a2 = qb0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new d50("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    pb0 a3 = qb0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = ac0Var.a;
                long j = ac0Var.b;
                this.d.a.getClass();
                pb0 a4 = qb0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new d50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new d50("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final Task e() {
        String str;
        h();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new dz4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new zl4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new uy4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new zl4(this, (byte) 1));
        return task;
    }

    public final void g(qb0 qb0Var) {
        synchronized (l) {
            sl4 sl4Var = this.a;
            sl4Var.a();
            w27 d = w27.d(sl4Var.a);
            this.c.v(qb0Var);
            if (d != null) {
                d.N();
            }
        }
    }

    public final void h() {
        sl4 sl4Var = this.a;
        sl4Var.a();
        f5f.g(sl4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        sl4Var.a();
        f5f.g(sl4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        sl4Var.a();
        f5f.g(sl4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        sl4Var.a();
        String str = sl4Var.c.b;
        Pattern pattern = blc.b;
        f5f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        sl4Var.a();
        f5f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", blc.b.matcher(sl4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.qb0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am4.i(qb0):java.lang.String");
    }

    public final qb0 j(qb0 qb0Var) {
        int responseCode;
        boolean z;
        gb0 e;
        String str = qb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            pr5 pr5Var = (pr5) this.e.get();
            pr5Var.getClass();
            String[] strArr = pr5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) pr5Var.a.b(new qr8(ah4.q("|T|", pr5Var.b, "|", strArr[i])), null);
                if (str3 != null && !str3.isEmpty()) {
                    if (str3.startsWith("{")) {
                        try {
                            str2 = new JSONObject(str3).getString("token");
                        } catch (JSONException unused) {
                        }
                    } else {
                        str2 = str3;
                    }
                } else {
                    i++;
                }
            }
        }
        sl4 sl4Var = this.a;
        sl4Var.a();
        String str4 = sl4Var.c.a;
        sl4Var.a();
        String str5 = sl4Var.c.h;
        sl4Var.a();
        String str6 = sl4Var.c.b;
        yl4 yl4Var = this.b;
        cf1 cf1Var = yl4Var.c;
        if (cf1Var.c()) {
            URL a = yl4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = yl4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    yl4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    cf1Var.e(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (IOException | AssertionError unused2) {
                } catch (Throwable th) {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
                if (z) {
                    e = yl4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    yl4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            gb0 gb0Var = new gb0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = gb0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new d50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = zr8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        pb0 a2 = qb0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new d50("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                ac0 ac0Var = e.d;
                String str9 = ac0Var.a;
                long j = ac0Var.b;
                pb0 a3 = qb0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new d50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new d50("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((s8b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(qb0 qb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((s8b) it.next()).b(qb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
