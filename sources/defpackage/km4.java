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
public final class km4 implements lm4 {
    public static final Object l = new Object();
    public final dm4 a;
    public final im4 b;
    public final fn4 c;
    public final gqc d;
    public final m96 e;
    public final Object f;
    public final ExecutorService g;
    public final mja h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public km4(dm4 dm4Var, x79 x79Var, ExecutorService executorService, mja mjaVar) {
        dm4Var.a();
        im4 im4Var = new im4(dm4Var.a, x79Var);
        fn4 fn4Var = new fn4(dm4Var);
        gpe gpeVar = gpe.E;
        gpe gpeVar2 = gpeVar;
        if (gpeVar == null) {
            ?? obj = new Object();
            gpe.E = obj;
            gpeVar2 = obj;
        }
        gqc gqcVar = gqc.c;
        if (gqcVar == null) {
            gqcVar = new gqc(gpeVar2);
            gqc.c = gqcVar;
        }
        m96 m96Var = new m96(new bt2(dm4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = dm4Var;
        this.b = im4Var;
        this.c = fn4Var;
        this.d = gqcVar;
        this.e = m96Var;
        this.g = executorService;
        this.h = mjaVar;
    }

    public final void a(ecb ecbVar) {
        synchronized (this.f) {
            this.k.add(ecbVar);
        }
    }

    public final synchronized void b(rb0 rb0Var, rb0 rb0Var2) {
        boolean z;
        boolean z2 = false;
        if (rb0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = rb0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(rb0Var.a, str)) {
                z2 = true;
            } else {
                if (rb0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((pm4) it.next()).a;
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
        rb0 B;
        synchronized (l) {
            dm4 dm4Var = this.a;
            dm4Var.a();
            vj2 b = vj2.b(dm4Var.a);
            B = this.c.B();
            int i = B.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(B);
                fn4 fn4Var = this.c;
                qb0 a = B.a();
                a.a = i2;
                a.b = 3;
                B = a.a();
                fn4Var.u(B);
            }
            if (b != null) {
                b.Y();
            }
        }
        l(B);
        this.h.execute(new jm4(this, (byte) 2));
    }

    public final rb0 d(rb0 rb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        bc0 bc0Var;
        dm4 dm4Var = this.a;
        dm4Var.a();
        String str2 = dm4Var.c.a;
        String str3 = rb0Var.a;
        dm4Var.a();
        String str4 = dm4Var.c.h;
        String str5 = rb0Var.d;
        im4 im4Var = this.b;
        cf1 cf1Var = im4Var.c;
        if (cf1Var.c()) {
            URL a = im4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = im4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    im4.h(c);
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
                    bc0Var = im4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    im4.b(c, null, str2, str4);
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
                                    bc0 bc0Var2 = new bc0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    bc0Var = bc0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new e50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        bc0 bc0Var3 = new bc0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        bc0Var = bc0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = vu8.F(bc0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            qb0 a2 = rb0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new e50("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    qb0 a3 = rb0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = bc0Var.a;
                long j = bc0Var.b;
                this.d.a.getClass();
                qb0 a4 = rb0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new e50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new e50("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new a05(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new jm4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new rz4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new jm4(this, (byte) 1));
        return task;
    }

    public final void g(rb0 rb0Var) {
        synchronized (l) {
            dm4 dm4Var = this.a;
            dm4Var.a();
            vj2 b = vj2.b(dm4Var.a);
            this.c.u(rb0Var);
            if (b != null) {
                b.Y();
            }
        }
    }

    public final void h() {
        dm4 dm4Var = this.a;
        dm4Var.a();
        raf.g(dm4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dm4Var.a();
        raf.g(dm4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dm4Var.a();
        raf.g(dm4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dm4Var.a();
        String str = dm4Var.c.b;
        Pattern pattern = gqc.b;
        raf.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        dm4Var.a();
        raf.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", gqc.b.matcher(dm4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.rb0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km4.i(rb0):java.lang.String");
    }

    public final rb0 j(rb0 rb0Var) {
        int responseCode;
        boolean z;
        hb0 e;
        String str = rb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            at5 at5Var = (at5) this.e.get();
            at5Var.getClass();
            String[] strArr = at5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) at5Var.a.b(new mu8(ho4.q("|T|", at5Var.b, "|", strArr[i])), null);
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
        dm4 dm4Var = this.a;
        dm4Var.a();
        String str4 = dm4Var.c.a;
        dm4Var.a();
        String str5 = dm4Var.c.h;
        dm4Var.a();
        String str6 = dm4Var.c.b;
        im4 im4Var = this.b;
        cf1 cf1Var = im4Var.c;
        if (cf1Var.c()) {
            URL a = im4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = im4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    im4.g(c, str, str6);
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
                    e = im4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    im4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            hb0 hb0Var = new hb0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = hb0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new e50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = vu8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        qb0 a2 = rb0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new e50("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                bc0 bc0Var = e.d;
                String str9 = bc0Var.a;
                long j = bc0Var.b;
                qb0 a3 = rb0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new e50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new e50("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((ecb) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(rb0 rb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((ecb) it.next()).b(rb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
