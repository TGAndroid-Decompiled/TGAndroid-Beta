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
public final class jl4 implements kl4 {
    public static final Object l = new Object();
    public final bl4 a;
    public final hl4 b;
    public final dm4 c;
    public final tic d;
    public final e66 e;
    public final Object f;
    public final ExecutorService g;
    public final zda h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public jl4(bl4 bl4Var, e29 e29Var, ExecutorService executorService, zda zdaVar) {
        bl4Var.a();
        hl4 hl4Var = new hl4(bl4Var.a, e29Var);
        dm4 dm4Var = new dm4(bl4Var);
        khe kheVar = khe.E;
        khe kheVar2 = kheVar;
        if (kheVar == null) {
            ?? obj = new Object();
            khe.E = obj;
            kheVar2 = obj;
        }
        tic ticVar = tic.c;
        if (ticVar == null) {
            ticVar = new tic(kheVar2);
            tic.c = ticVar;
        }
        e66 e66Var = new e66(new is2(bl4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = bl4Var;
        this.b = hl4Var;
        this.c = dm4Var;
        this.d = ticVar;
        this.e = e66Var;
        this.g = executorService;
        this.h = zdaVar;
    }

    public final void a(d6b d6bVar) {
        synchronized (this.f) {
            this.k.add(d6bVar);
        }
    }

    public final synchronized void b(fb0 fb0Var, fb0 fb0Var2) {
        boolean z;
        boolean z2 = false;
        if (fb0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = fb0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(fb0Var.a, str)) {
                z2 = true;
            } else {
                if (fb0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((nl4) it.next()).a;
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
        fb0 z;
        synchronized (l) {
            bl4 bl4Var = this.a;
            bl4Var.a();
            m17 e = m17.e(bl4Var.a);
            z = this.c.z();
            int i = z.b;
            boolean z2 = true;
            if (i != 2 && i != 1) {
                z2 = false;
            }
            if (z2) {
                String i2 = i(z);
                dm4 dm4Var = this.c;
                eb0 a = z.a();
                a.a = i2;
                a.b = 3;
                z = a.a();
                dm4Var.r(z);
            }
            if (e != null) {
                e.P();
            }
        }
        l(z);
        this.h.execute(new il4(this, (byte) 2));
    }

    public final fb0 d(fb0 fb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        pb0 pb0Var;
        bl4 bl4Var = this.a;
        bl4Var.a();
        String str2 = bl4Var.c.a;
        String str3 = fb0Var.a;
        bl4Var.a();
        String str4 = bl4Var.c.h;
        String str5 = fb0Var.d;
        hl4 hl4Var = this.b;
        se1 se1Var = hl4Var.c;
        if (se1Var.c()) {
            URL a = hl4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = hl4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    hl4.h(c);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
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
                    pb0Var = hl4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    hl4.b(c, null, str2, str4);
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
                                    pb0 pb0Var2 = new pb0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    pb0Var = pb0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new s40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        pb0 pb0Var3 = new pb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        pb0Var = pb0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = np8.F(pb0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            eb0 a2 = fb0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new s40("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    eb0 a3 = fb0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = pb0Var.a;
                long j = pb0Var.b;
                this.d.a.getClass();
                eb0 a4 = fb0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new s40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new s40("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new ly4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new il4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new cy4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new il4(this, (byte) 1));
        return task;
    }

    public final void g(fb0 fb0Var) {
        synchronized (l) {
            bl4 bl4Var = this.a;
            bl4Var.a();
            m17 e = m17.e(bl4Var.a);
            this.c.r(fb0Var);
            if (e != null) {
                e.P();
            }
        }
    }

    public final void h() {
        bl4 bl4Var = this.a;
        bl4Var.a();
        u2f.g(bl4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        bl4Var.a();
        u2f.g(bl4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        bl4Var.a();
        u2f.g(bl4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        bl4Var.a();
        String str = bl4Var.c.b;
        Pattern pattern = tic.b;
        u2f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        bl4Var.a();
        u2f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", tic.b.matcher(bl4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.fb0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl4.i(fb0):java.lang.String");
    }

    public final fb0 j(fb0 fb0Var) {
        int responseCode;
        boolean z;
        va0 e;
        String str = fb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            wp5 wp5Var = (wp5) this.e.get();
            wp5Var.getClass();
            String[] strArr = wp5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) wp5Var.a.b(new ep8(ig4.q("|T|", wp5Var.b, "|", strArr[i])), null);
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
        bl4 bl4Var = this.a;
        bl4Var.a();
        String str4 = bl4Var.c.a;
        bl4Var.a();
        String str5 = bl4Var.c.h;
        bl4Var.a();
        String str6 = bl4Var.c.b;
        hl4 hl4Var = this.b;
        se1 se1Var = hl4Var.c;
        if (se1Var.c()) {
            URL a = hl4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = hl4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    hl4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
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
                    e = hl4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    hl4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            va0 va0Var = new va0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = va0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new s40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = np8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        eb0 a2 = fb0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new s40("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                pb0 pb0Var = e.d;
                String str9 = pb0Var.a;
                long j = pb0Var.b;
                eb0 a3 = fb0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new s40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new s40("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((d6b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(fb0 fb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((d6b) it.next()).b(fb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
