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
public final class gr4 implements hr4 {
    public static final Object l = new Object();
    public final yq4 a;
    public final er4 b;
    public final ti4 c;
    public final uhe d;
    public final ff6 e;
    public final Object f;
    public final ExecutorService g;
    public final wqa h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public gr4(yq4 yq4Var, ke9 ke9Var, ExecutorService executorService, wqa wqaVar) {
        yq4Var.a();
        er4 er4Var = new er4(yq4Var.a, ke9Var);
        ti4 ti4Var = new ti4(yq4Var);
        ju7 ju7Var = ju7.H;
        ju7 ju7Var2 = ju7Var;
        if (ju7Var == null) {
            ?? obj = new Object();
            ju7.H = obj;
            ju7Var2 = obj;
        }
        uhe uheVar = uhe.c;
        if (uheVar == null) {
            uheVar = new uhe(ju7Var2);
            uhe.c = uheVar;
        }
        ff6 ff6Var = new ff6(new dv2(yq4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = yq4Var;
        this.b = er4Var;
        this.c = ti4Var;
        this.d = uheVar;
        this.e = ff6Var;
        this.g = executorService;
        this.h = wqaVar;
    }

    public final void a(vjb vjbVar) {
        synchronized (this.f) {
            this.k.add(vjbVar);
        }
    }

    public final synchronized void b(ad0 ad0Var, ad0 ad0Var2) {
        boolean z;
        boolean z2 = false;
        if (ad0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = ad0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(ad0Var.a, str)) {
                z2 = true;
            } else {
                if (ad0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((kr4) it.next()).a;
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
        ad0 x;
        synchronized (l) {
            yq4 yq4Var = this.a;
            yq4Var.a();
            sa7 a = sa7.a(yq4Var.a);
            x = this.c.x();
            int i = x.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(x);
                ti4 ti4Var = this.c;
                zc0 a2 = x.a();
                a2.a = i2;
                a2.b = 3;
                x = a2.a();
                ti4Var.q(x);
            }
            if (a != null) {
                a.F();
            }
        }
        l(x);
        this.h.execute(new fr4(this, (byte) 2));
    }

    public final ad0 d(ad0 ad0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        kd0 kd0Var;
        yq4 yq4Var = this.a;
        yq4Var.a();
        String str2 = yq4Var.c.a;
        String str3 = ad0Var.a;
        yq4Var.a();
        String str4 = yq4Var.c.h;
        String str5 = ad0Var.d;
        er4 er4Var = this.b;
        qg1 qg1Var = er4Var.c;
        if (qg1Var.c()) {
            URL a = er4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = er4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    er4.h(c);
                    responseCode = c.getResponseCode();
                    qg1Var.e(responseCode);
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
                    kd0Var = er4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    er4.b(c, null, str2, str4);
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
                                    kd0 kd0Var2 = new kd0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    kd0Var = kd0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new n60("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        kd0 kd0Var3 = new kd0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        kd0Var = kd0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = g19.F(kd0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            zc0 a2 = ad0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new n60("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    zc0 a3 = ad0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = kd0Var.a;
                long j = kd0Var.b;
                this.d.a.getClass();
                zc0 a4 = ad0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new n60("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new n60("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new w45(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new fr4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new n45(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new fr4(this, (byte) 1));
        return task;
    }

    public final void g(ad0 ad0Var) {
        synchronized (l) {
            yq4 yq4Var = this.a;
            yq4Var.a();
            sa7 a = sa7.a(yq4Var.a);
            this.c.q(ad0Var);
            if (a != null) {
                a.F();
            }
        }
    }

    public final void h() {
        yq4 yq4Var = this.a;
        yq4Var.a();
        g4h.g(yq4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        yq4Var.a();
        g4h.g(yq4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        yq4Var.a();
        g4h.g(yq4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        yq4Var.a();
        String str = yq4Var.c.b;
        Pattern pattern = uhe.b;
        g4h.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        yq4Var.a();
        g4h.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", uhe.b.matcher(yq4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.ad0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr4.i(ad0):java.lang.String");
    }

    public final ad0 j(ad0 ad0Var) {
        int responseCode;
        boolean z;
        qc0 e;
        String str = ad0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            fy5 fy5Var = (fy5) this.e.get();
            fy5Var.getClass();
            String[] strArr = fy5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) fy5Var.a.b(new x09(qz6.o("|T|", fy5Var.b, "|", strArr[i])), null);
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
        yq4 yq4Var = this.a;
        yq4Var.a();
        String str4 = yq4Var.c.a;
        yq4Var.a();
        String str5 = yq4Var.c.h;
        yq4Var.a();
        String str6 = yq4Var.c.b;
        er4 er4Var = this.b;
        qg1 qg1Var = er4Var.c;
        if (qg1Var.c()) {
            URL a = er4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = er4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    er4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    qg1Var.e(responseCode);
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
                    e = er4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    er4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            qc0 qc0Var = new qc0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = qc0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new n60("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = g19.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        zc0 a2 = ad0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new n60("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                kd0 kd0Var = e.d;
                String str9 = kd0Var.a;
                long j = kd0Var.b;
                zc0 a3 = ad0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new n60("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new n60("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((vjb) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ad0 ad0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((vjb) it.next()).b(ad0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
