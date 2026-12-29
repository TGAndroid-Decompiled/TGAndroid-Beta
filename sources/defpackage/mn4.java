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
public final class mn4 implements nn4 {
    public static final Object l = new Object();
    public final en4 a;
    public final kn4 b;
    public final kf4 c;
    public final ybf d;
    public final h96 e;
    public final Object f;
    public final ExecutorService g;
    public final nia h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public mn4(en4 en4Var, f79 f79Var, ExecutorService executorService, nia niaVar) {
        en4Var.a();
        kn4 kn4Var = new kn4(en4Var.a, f79Var);
        kf4 kf4Var = new kf4(en4Var);
        d8i d8iVar = d8i.J;
        if (d8iVar == null) {
            d8iVar = new d8i((byte) 28);
            d8i.J = d8iVar;
        }
        ybf ybfVar = ybf.c;
        if (ybfVar == null) {
            ybfVar = new ybf(d8iVar);
            ybf.c = ybfVar;
        }
        h96 h96Var = new h96(new ps2(en4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = en4Var;
        this.b = kn4Var;
        this.c = kf4Var;
        this.d = ybfVar;
        this.e = h96Var;
        this.g = executorService;
        this.h = niaVar;
    }

    public final void a(kab kabVar) {
        synchronized (this.f) {
            this.k.add(kabVar);
        }
    }

    public final synchronized void b(kc0 kc0Var, kc0 kc0Var2) {
        boolean z;
        boolean z2 = false;
        if (kc0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = kc0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(kc0Var.a, str)) {
                z2 = true;
            } else {
                if (kc0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((qn4) it.next()).a;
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
        kc0 S;
        synchronized (l) {
            en4 en4Var = this.a;
            en4Var.a();
            gj2 a = gj2.a(en4Var.a);
            S = this.c.S();
            int i = S.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(S);
                kf4 kf4Var = this.c;
                jc0 a2 = S.a();
                a2.a = i2;
                a2.b = 3;
                S = a2.a();
                kf4Var.N(S);
            }
            if (a != null) {
                a.g0();
            }
        }
        l(S);
        this.h.execute(new ln4(this, (byte) 2));
    }

    public final kc0 d(kc0 kc0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        uc0 uc0Var;
        en4 en4Var = this.a;
        en4Var.a();
        String str2 = en4Var.c.a;
        String str3 = kc0Var.a;
        en4Var.a();
        String str4 = en4Var.c.h;
        String str5 = kc0Var.d;
        kn4 kn4Var = this.b;
        if1 if1Var = kn4Var.c;
        if (if1Var.c()) {
            URL a = kn4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = kn4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    kn4.h(c);
                    responseCode = c.getResponseCode();
                    if1Var.e(responseCode);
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
                    uc0Var = kn4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    kn4.b(c, null, str2, str4);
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
                                    uc0 uc0Var2 = new uc0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    uc0Var = uc0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new y50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        uc0 uc0Var3 = new uc0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        uc0Var = uc0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = nu8.F(uc0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            jc0 a2 = kc0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new y50("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    jc0 a3 = kc0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = uc0Var.a;
                long j = uc0Var.b;
                this.d.a.getClass();
                jc0 a4 = kc0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new y50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new y50("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new w05(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new ln4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new n05(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new ln4(this, (byte) 1));
        return task;
    }

    public final void g(kc0 kc0Var) {
        synchronized (l) {
            en4 en4Var = this.a;
            en4Var.a();
            gj2 a = gj2.a(en4Var.a);
            this.c.N(kc0Var);
            if (a != null) {
                a.g0();
            }
        }
    }

    public final void h() {
        en4 en4Var = this.a;
        en4Var.a();
        ryh.g(en4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        en4Var.a();
        ryh.g(en4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        en4Var.a();
        ryh.g(en4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        en4Var.a();
        String str = en4Var.c.b;
        Pattern pattern = ybf.b;
        ryh.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        en4Var.a();
        ryh.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", ybf.b.matcher(en4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.kc0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn4.i(kc0):java.lang.String");
    }

    public final kc0 j(kc0 kc0Var) {
        int responseCode;
        boolean z;
        ac0 e;
        String str = kc0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            ss5 ss5Var = (ss5) this.e.get();
            ss5Var.getClass();
            String[] strArr = ss5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) ss5Var.a.b(new eu8(zt6.p("|T|", ss5Var.b, "|", strArr[i])), null);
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
        en4 en4Var = this.a;
        en4Var.a();
        String str4 = en4Var.c.a;
        en4Var.a();
        String str5 = en4Var.c.h;
        en4Var.a();
        String str6 = en4Var.c.b;
        kn4 kn4Var = this.b;
        if1 if1Var = kn4Var.c;
        if (if1Var.c()) {
            URL a = kn4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = kn4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    kn4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    if1Var.e(responseCode);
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
                    e = kn4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    kn4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            ac0 ac0Var = new ac0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = ac0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new y50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = nu8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        jc0 a2 = kc0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new y50("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                uc0 uc0Var = e.d;
                String str9 = uc0Var.a;
                long j = uc0Var.b;
                jc0 a3 = kc0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new y50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new y50("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((kab) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(kc0 kc0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((kab) it.next()).b(kc0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
