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
public final class om4 implements pm4 {
    public static final Object l = new Object();
    public final gm4 a;
    public final mm4 b;
    public final oq4 c;
    public final umc d;
    public final v86 e;
    public final Object f;
    public final ExecutorService g;
    public final kha h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public om4(gm4 gm4Var, x59 x59Var, ExecutorService executorService, kha khaVar) {
        gm4Var.a();
        mm4 mm4Var = new mm4(gm4Var.a, x59Var);
        oq4 oq4Var = new oq4(gm4Var);
        kle kleVar = kle.E;
        kle kleVar2 = kleVar;
        if (kleVar == null) {
            ?? obj = new Object();
            kle.E = obj;
            kleVar2 = obj;
        }
        umc umcVar = umc.c;
        if (umcVar == null) {
            umcVar = new umc(kleVar2);
            umc.c = umcVar;
        }
        v86 v86Var = new v86(new dt2(gm4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = gm4Var;
        this.b = mm4Var;
        this.c = oq4Var;
        this.d = umcVar;
        this.e = v86Var;
        this.g = executorService;
        this.h = khaVar;
    }

    public final void a(fab fabVar) {
        synchronized (this.f) {
            this.k.add(fabVar);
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
                FirebaseMessaging firebaseMessaging = ((sm4) it.next()).a;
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
        rb0 y;
        synchronized (l) {
            gm4 gm4Var = this.a;
            gm4Var.a();
            r37 d = r37.d(gm4Var.a);
            y = this.c.y();
            int i = y.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(y);
                oq4 oq4Var = this.c;
                qb0 a = y.a();
                a.a = i2;
                a.b = 3;
                y = a.a();
                oq4Var.w(y);
            }
            if (d != null) {
                d.O();
            }
        }
        l(y);
        this.h.execute(new nm4(this, (byte) 2));
    }

    public final rb0 d(rb0 rb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        bc0 bc0Var;
        gm4 gm4Var = this.a;
        gm4Var.a();
        String str2 = gm4Var.c.a;
        String str3 = rb0Var.a;
        gm4Var.a();
        String str4 = gm4Var.c.h;
        String str5 = rb0Var.d;
        mm4 mm4Var = this.b;
        gf1 gf1Var = mm4Var.c;
        if (gf1Var.c()) {
            URL a = mm4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = mm4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    mm4.h(c);
                    responseCode = c.getResponseCode();
                    gf1Var.e(responseCode);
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
                    bc0Var = mm4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    mm4.b(c, null, str2, str4);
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
                int F = zs8.F(bc0Var.c);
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
        a(new rz4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new nm4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new iz4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new nm4(this, (byte) 1));
        return task;
    }

    public final void g(rb0 rb0Var) {
        synchronized (l) {
            gm4 gm4Var = this.a;
            gm4Var.a();
            r37 d = r37.d(gm4Var.a);
            this.c.w(rb0Var);
            if (d != null) {
                d.O();
            }
        }
    }

    public final void h() {
        gm4 gm4Var = this.a;
        gm4Var.a();
        z6f.g(gm4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gm4Var.a();
        z6f.g(gm4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gm4Var.a();
        z6f.g(gm4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gm4Var.a();
        String str = gm4Var.c.b;
        Pattern pattern = umc.b;
        z6f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        gm4Var.a();
        z6f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", umc.b.matcher(gm4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.rb0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om4.i(rb0):java.lang.String");
    }

    public final rb0 j(rb0 rb0Var) {
        int responseCode;
        boolean z;
        hb0 e;
        String str = rb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            ks5 ks5Var = (ks5) this.e.get();
            ks5Var.getClass();
            String[] strArr = ks5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) ks5Var.a.b(new qs8(go4.q("|T|", ks5Var.b, "|", strArr[i])), null);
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
        gm4 gm4Var = this.a;
        gm4Var.a();
        String str4 = gm4Var.c.a;
        gm4Var.a();
        String str5 = gm4Var.c.h;
        gm4Var.a();
        String str6 = gm4Var.c.b;
        mm4 mm4Var = this.b;
        gf1 gf1Var = mm4Var.c;
        if (gf1Var.c()) {
            URL a = mm4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = mm4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    mm4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    gf1Var.e(responseCode);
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
                    e = mm4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    mm4.b(c, str6, str4, str5);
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
                int F = zs8.F(e.e);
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
                if (((fab) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(rb0 rb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((fab) it.next()).b(rb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
