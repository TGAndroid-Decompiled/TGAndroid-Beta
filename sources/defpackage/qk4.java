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
public final class qk4 implements rk4 {
    public static final Object l = new Object();
    public final ik4 a;
    public final ok4 b;
    public final jl4 c;
    public final thc d;
    public final k56 e;
    public final Object f;
    public final ExecutorService g;
    public final hda h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public qk4(ik4 ik4Var, k19 k19Var, ExecutorService executorService, hda hdaVar) {
        ik4Var.a();
        ok4 ok4Var = new ok4(ik4Var.a, k19Var);
        jl4 jl4Var = new jl4(ik4Var);
        jge jgeVar = jge.E;
        jge jgeVar2 = jgeVar;
        if (jgeVar == null) {
            ?? obj = new Object();
            jge.E = obj;
            jgeVar2 = obj;
        }
        thc thcVar = thc.c;
        if (thcVar == null) {
            thcVar = new thc(jgeVar2);
            thc.c = thcVar;
        }
        k56 k56Var = new k56(new vr2(ik4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = ik4Var;
        this.b = ok4Var;
        this.c = jl4Var;
        this.d = thcVar;
        this.e = k56Var;
        this.g = executorService;
        this.h = hdaVar;
    }

    public final void a(h5b h5bVar) {
        synchronized (this.f) {
            this.k.add(h5bVar);
        }
    }

    public final synchronized void b(sa0 sa0Var, sa0 sa0Var2) {
        boolean z;
        boolean z2 = false;
        if (sa0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = sa0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(sa0Var.a, str)) {
                z2 = true;
            } else {
                if (sa0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((uk4) it.next()).a;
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
        sa0 y;
        synchronized (l) {
            ik4 ik4Var = this.a;
            ik4Var.a();
            t07 s = t07.s(ik4Var.a);
            y = this.c.y();
            int i = y.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(y);
                jl4 jl4Var = this.c;
                ra0 a = y.a();
                a.a = i2;
                a.b = 3;
                y = a.a();
                jl4Var.q(y);
            }
            if (s != null) {
                s.Q();
            }
        }
        l(y);
        this.h.execute(new pk4(this, (byte) 2));
    }

    public final sa0 d(sa0 sa0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        cb0 cb0Var;
        ik4 ik4Var = this.a;
        ik4Var.a();
        String str2 = ik4Var.c.a;
        String str3 = sa0Var.a;
        ik4Var.a();
        String str4 = ik4Var.c.h;
        String str5 = sa0Var.d;
        ok4 ok4Var = this.b;
        ge1 ge1Var = ok4Var.c;
        if (ge1Var.c()) {
            URL a = ok4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = ok4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    ok4.h(c);
                    responseCode = c.getResponseCode();
                    ge1Var.e(responseCode);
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
                    cb0Var = ok4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    ok4.b(c, null, str2, str4);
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
                                    cb0 cb0Var2 = new cb0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    cb0Var = cb0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new f40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        cb0 cb0Var3 = new cb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        cb0Var = cb0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = vo8.F(cb0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            ra0 a2 = sa0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new f40("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    ra0 a3 = sa0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = cb0Var.a;
                long j = cb0Var.b;
                this.d.a.getClass();
                ra0 a4 = sa0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new f40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new f40("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new rx4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new pk4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new ix4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new pk4(this, (byte) 1));
        return task;
    }

    public final void g(sa0 sa0Var) {
        synchronized (l) {
            ik4 ik4Var = this.a;
            ik4Var.a();
            t07 s = t07.s(ik4Var.a);
            this.c.q(sa0Var);
            if (s != null) {
                s.Q();
            }
        }
    }

    public final void h() {
        ik4 ik4Var = this.a;
        ik4Var.a();
        t1f.g(ik4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ik4Var.a();
        t1f.g(ik4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ik4Var.a();
        t1f.g(ik4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ik4Var.a();
        String str = ik4Var.c.b;
        Pattern pattern = thc.b;
        t1f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        ik4Var.a();
        t1f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", thc.b.matcher(ik4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.sa0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk4.i(sa0):java.lang.String");
    }

    public final sa0 j(sa0 sa0Var) {
        int responseCode;
        boolean z;
        ia0 e;
        String str = sa0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            cp5 cp5Var = (cp5) this.e.get();
            cp5Var.getClass();
            String[] strArr = cp5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) cp5Var.a.b(new mo8(nf4.r("|T|", cp5Var.b, "|", strArr[i])), null);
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
        ik4 ik4Var = this.a;
        ik4Var.a();
        String str4 = ik4Var.c.a;
        ik4Var.a();
        String str5 = ik4Var.c.h;
        ik4Var.a();
        String str6 = ik4Var.c.b;
        ok4 ok4Var = this.b;
        ge1 ge1Var = ok4Var.c;
        if (ge1Var.c()) {
            URL a = ok4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = ok4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    ok4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    ge1Var.e(responseCode);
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
                    e = ok4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    ok4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            ia0 ia0Var = new ia0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = ia0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new f40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = vo8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        ra0 a2 = sa0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new f40("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                cb0 cb0Var = e.d;
                String str9 = cb0Var.a;
                long j = cb0Var.b;
                ra0 a3 = sa0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new f40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new f40("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((h5b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(sa0 sa0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((h5b) it.next()).b(sa0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
