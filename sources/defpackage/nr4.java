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
public final class nr4 implements or4 {
    public static final Object l = new Object();
    public final fr4 a;
    public final lr4 b;
    public final yi4 c;
    public final gxc d;
    public final kf6 e;
    public final Object f;
    public final ExecutorService g;
    public final eqa h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public nr4(fr4 fr4Var, od9 od9Var, ExecutorService executorService, eqa eqaVar) {
        fr4Var.a();
        lr4 lr4Var = new lr4(fr4Var.a, od9Var);
        yi4 yi4Var = new yi4(fr4Var);
        zt7 zt7Var = zt7.H;
        zt7 zt7Var2 = zt7Var;
        if (zt7Var == null) {
            ?? obj = new Object();
            zt7.H = obj;
            zt7Var2 = obj;
        }
        gxc gxcVar = gxc.c;
        if (gxcVar == null) {
            gxcVar = new gxc(zt7Var2);
            gxc.c = gxcVar;
        }
        kf6 kf6Var = new kf6(new jv2(fr4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = fr4Var;
        this.b = lr4Var;
        this.c = yi4Var;
        this.d = gxcVar;
        this.e = kf6Var;
        this.g = executorService;
        this.h = eqaVar;
    }

    public final void a(djb djbVar) {
        synchronized (this.f) {
            this.k.add(djbVar);
        }
    }

    public final synchronized void b(cd0 cd0Var, cd0 cd0Var2) {
        boolean z;
        boolean z2 = false;
        if (cd0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = cd0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(cd0Var.a, str)) {
                z2 = true;
            } else {
                if (cd0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((rr4) it.next()).a;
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
        cd0 x;
        synchronized (l) {
            fr4 fr4Var = this.a;
            fr4Var.a();
            la7 b = la7.b(fr4Var.a);
            x = this.c.x();
            int i = x.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(x);
                yi4 yi4Var = this.c;
                bd0 a = x.a();
                a.a = i2;
                a.b = 3;
                x = a.a();
                yi4Var.q(x);
            }
            if (b != null) {
                b.M();
            }
        }
        l(x);
        this.h.execute(new mr4(this, (byte) 2));
    }

    public final cd0 d(cd0 cd0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        md0 md0Var;
        fr4 fr4Var = this.a;
        fr4Var.a();
        String str2 = fr4Var.c.a;
        String str3 = cd0Var.a;
        fr4Var.a();
        String str4 = fr4Var.c.h;
        String str5 = cd0Var.d;
        lr4 lr4Var = this.b;
        ug1 ug1Var = lr4Var.c;
        if (ug1Var.c()) {
            URL a = lr4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = lr4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    lr4.h(c);
                    responseCode = c.getResponseCode();
                    ug1Var.e(responseCode);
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
                    md0Var = lr4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    lr4.b(c, null, str2, str4);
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
                                    md0 md0Var2 = new md0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    md0Var = md0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new p60("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        md0 md0Var3 = new md0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        md0Var = md0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = k09.F(md0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            bd0 a2 = cd0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new p60("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    bd0 a3 = cd0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = md0Var.a;
                long j = md0Var.b;
                this.d.a.getClass();
                bd0 a4 = cd0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new p60("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new p60("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new z45(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new mr4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new q45(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new mr4(this, (byte) 1));
        return task;
    }

    public final void g(cd0 cd0Var) {
        synchronized (l) {
            fr4 fr4Var = this.a;
            fr4Var.a();
            la7 b = la7.b(fr4Var.a);
            this.c.q(cd0Var);
            if (b != null) {
                b.M();
            }
        }
    }

    public final void h() {
        fr4 fr4Var = this.a;
        fr4Var.a();
        rjf.g(fr4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fr4Var.a();
        rjf.g(fr4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fr4Var.a();
        rjf.g(fr4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fr4Var.a();
        String str = fr4Var.c.b;
        Pattern pattern = gxc.b;
        rjf.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        fr4Var.a();
        rjf.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", gxc.b.matcher(fr4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.cd0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr4.i(cd0):java.lang.String");
    }

    public final cd0 j(cd0 cd0Var) {
        int responseCode;
        boolean z;
        sc0 e;
        String str = cd0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            ky5 ky5Var = (ky5) this.e.get();
            ky5Var.getClass();
            String[] strArr = ky5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) ky5Var.a.b(new b09(jz6.o("|T|", ky5Var.b, "|", strArr[i])), null);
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
        fr4 fr4Var = this.a;
        fr4Var.a();
        String str4 = fr4Var.c.a;
        fr4Var.a();
        String str5 = fr4Var.c.h;
        fr4Var.a();
        String str6 = fr4Var.c.b;
        lr4 lr4Var = this.b;
        ug1 ug1Var = lr4Var.c;
        if (ug1Var.c()) {
            URL a = lr4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = lr4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    lr4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    ug1Var.e(responseCode);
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
                    e = lr4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    lr4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            sc0 sc0Var = new sc0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = sc0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new p60("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = k09.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        bd0 a2 = cd0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new p60("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                md0 md0Var = e.d;
                String str9 = md0Var.a;
                long j = md0Var.b;
                bd0 a3 = cd0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new p60("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new p60("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((djb) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(cd0 cd0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((djb) it.next()).b(cd0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
