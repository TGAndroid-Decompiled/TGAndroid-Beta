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
public final class uj4 implements vj4 {
    public static final Object l = new Object();
    public final mj4 a;
    public final sj4 b;
    public final ao4 c;
    public final rgc d;
    public final n46 e;
    public final Object f;
    public final ExecutorService g;
    public final gca h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public uj4(mj4 mj4Var, k09 k09Var, ExecutorService executorService, gca gcaVar) {
        mj4Var.a();
        sj4 sj4Var = new sj4(mj4Var.a, k09Var);
        ao4 ao4Var = new ao4(mj4Var);
        jfe jfeVar = jfe.E;
        jfe jfeVar2 = jfeVar;
        if (jfeVar == null) {
            ?? obj = new Object();
            jfe.E = obj;
            jfeVar2 = obj;
        }
        rgc rgcVar = rgc.c;
        if (rgcVar == null) {
            rgcVar = new rgc(jfeVar2);
            rgc.c = rgcVar;
        }
        n46 n46Var = new n46(new cr2(mj4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = mj4Var;
        this.b = sj4Var;
        this.c = ao4Var;
        this.d = rgcVar;
        this.e = n46Var;
        this.g = executorService;
        this.h = gcaVar;
    }

    public final void a(g4b g4bVar) {
        synchronized (this.f) {
            this.k.add(g4bVar);
        }
    }

    public final synchronized void b(ia0 ia0Var, ia0 ia0Var2) {
        boolean z;
        boolean z2 = false;
        if (ia0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = ia0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(ia0Var.a, str)) {
                z2 = true;
            } else {
                if (ia0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((yj4) it.next()).a;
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
        ia0 B0;
        synchronized (l) {
            mj4 mj4Var = this.a;
            mj4Var.a();
            uh2 k = uh2.k(mj4Var.a);
            B0 = this.c.B0();
            int i = B0.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(B0);
                ao4 ao4Var = this.c;
                ha0 a = B0.a();
                a.a = i2;
                a.b = 3;
                B0 = a.a();
                ao4Var.V(B0);
            }
            if (k != null) {
                k.U();
            }
        }
        l(B0);
        this.h.execute(new tj4(this, (byte) 2));
    }

    public final ia0 d(ia0 ia0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        sa0 sa0Var;
        mj4 mj4Var = this.a;
        mj4Var.a();
        String str2 = mj4Var.c.a;
        String str3 = ia0Var.a;
        mj4Var.a();
        String str4 = mj4Var.c.h;
        String str5 = ia0Var.d;
        sj4 sj4Var = this.b;
        td1 td1Var = sj4Var.c;
        if (td1Var.c()) {
            URL a = sj4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = sj4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    sj4.h(c);
                    responseCode = c.getResponseCode();
                    td1Var.e(responseCode);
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
                    sa0Var = sj4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    sj4.b(c, null, str2, str4);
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
                                    sa0 sa0Var2 = new sa0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    sa0Var = sa0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new v30("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        sa0 sa0Var3 = new sa0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        sa0Var = sa0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = tn8.F(sa0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            ha0 a2 = ia0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new v30("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    ha0 a3 = ia0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = sa0Var.a;
                long j = sa0Var.b;
                this.d.a.getClass();
                ha0 a4 = ia0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new v30("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new v30("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new vw4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new tj4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new mw4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new tj4(this, (byte) 1));
        return task;
    }

    public final void g(ia0 ia0Var) {
        synchronized (l) {
            mj4 mj4Var = this.a;
            mj4Var.a();
            uh2 k = uh2.k(mj4Var.a);
            this.c.V(ia0Var);
            if (k != null) {
                k.U();
            }
        }
    }

    public final void h() {
        mj4 mj4Var = this.a;
        mj4Var.a();
        r0f.g(mj4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        mj4Var.a();
        r0f.g(mj4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        mj4Var.a();
        r0f.g(mj4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        mj4Var.a();
        String str = mj4Var.c.b;
        Pattern pattern = rgc.b;
        r0f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        mj4Var.a();
        r0f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", rgc.b.matcher(mj4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.ia0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj4.i(ia0):java.lang.String");
    }

    public final ia0 j(ia0 ia0Var) {
        int responseCode;
        boolean z;
        y90 e;
        String str = ia0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            go5 go5Var = (go5) this.e.get();
            go5Var.getClass();
            String[] strArr = go5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) go5Var.a.b(new kn8(se4.r("|T|", go5Var.b, "|", strArr[i])), null);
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
        mj4 mj4Var = this.a;
        mj4Var.a();
        String str4 = mj4Var.c.a;
        mj4Var.a();
        String str5 = mj4Var.c.h;
        mj4Var.a();
        String str6 = mj4Var.c.b;
        sj4 sj4Var = this.b;
        td1 td1Var = sj4Var.c;
        if (td1Var.c()) {
            URL a = sj4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = sj4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    sj4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    td1Var.e(responseCode);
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
                    e = sj4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    sj4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            y90 y90Var = new y90(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = y90Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new v30("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = tn8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        ha0 a2 = ia0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new v30("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                sa0 sa0Var = e.d;
                String str9 = sa0Var.a;
                long j = sa0Var.b;
                ha0 a3 = ia0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new v30("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new v30("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g4b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ia0 ia0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g4b) it.next()).b(ia0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
