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
public final class nj4 implements oj4 {
    public static final Object l = new Object();
    public final gj4 a;
    public final lj4 b;
    public final vn4 c;
    public final kfc d;
    public final k36 e;
    public final Object f;
    public final ExecutorService g;
    public final aba h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public nj4(gj4 gj4Var, bz8 bz8Var, ExecutorService executorService, aba abaVar) {
        gj4Var.a();
        lj4 lj4Var = new lj4(gj4Var.a, bz8Var);
        vn4 vn4Var = new vn4(gj4Var);
        pde pdeVar = pde.E;
        pde pdeVar2 = pdeVar;
        if (pdeVar == null) {
            ?? obj = new Object();
            pde.E = obj;
            pdeVar2 = obj;
        }
        kfc kfcVar = kfc.c;
        if (kfcVar == null) {
            kfcVar = new kfc(pdeVar2);
            kfc.c = kfcVar;
        }
        k36 k36Var = new k36(new br2(gj4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = gj4Var;
        this.b = lj4Var;
        this.c = vn4Var;
        this.d = kfcVar;
        this.e = k36Var;
        this.g = executorService;
        this.h = abaVar;
    }

    public final void a(a3b a3bVar) {
        synchronized (this.f) {
            this.k.add(a3bVar);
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
                FirebaseMessaging firebaseMessaging = ((rj4) it.next()).a;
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
        ia0 F0;
        synchronized (l) {
            gj4 gj4Var = this.a;
            gj4Var.a();
            th2 e = th2.e(gj4Var.a);
            F0 = this.c.F0();
            int i = F0.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(F0);
                vn4 vn4Var = this.c;
                ha0 a = F0.a();
                a.a = i2;
                a.b = 3;
                F0 = a.a();
                vn4Var.J(F0);
            }
            if (e != null) {
                e.Q();
            }
        }
        l(F0);
        this.h.execute(new mj4(this, (byte) 2));
    }

    public final ia0 d(ia0 ia0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        sa0 sa0Var;
        gj4 gj4Var = this.a;
        gj4Var.a();
        String str2 = gj4Var.c.a;
        String str3 = ia0Var.a;
        gj4Var.a();
        String str4 = gj4Var.c.h;
        String str5 = ia0Var.d;
        lj4 lj4Var = this.b;
        ud1 ud1Var = lj4Var.c;
        if (ud1Var.c()) {
            URL a = lj4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = lj4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    lj4.h(c);
                    responseCode = c.getResponseCode();
                    ud1Var.e(responseCode);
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
                    sa0Var = lj4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    lj4.b(c, null, str2, str4);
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
                int F = km8.F(sa0Var.c);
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
        a(new aw4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new mj4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new rv4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new mj4(this, (byte) 1));
        return task;
    }

    public final void g(ia0 ia0Var) {
        synchronized (l) {
            gj4 gj4Var = this.a;
            gj4Var.a();
            th2 e = th2.e(gj4Var.a);
            this.c.J(ia0Var);
            if (e != null) {
                e.Q();
            }
        }
    }

    public final void h() {
        gj4 gj4Var = this.a;
        gj4Var.a();
        vye.g(gj4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gj4Var.a();
        vye.g(gj4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gj4Var.a();
        vye.g(gj4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gj4Var.a();
        String str = gj4Var.c.b;
        Pattern pattern = kfc.b;
        vye.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        gj4Var.a();
        vye.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", kfc.b.matcher(gj4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.ia0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj4.i(ia0):java.lang.String");
    }

    public final ia0 j(ia0 ia0Var) {
        int responseCode;
        boolean z;
        y90 e;
        String str = ia0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            cn5 cn5Var = (cn5) this.e.get();
            cn5Var.getClass();
            String[] strArr = cn5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) cn5Var.a.b(new bm8(me4.q("|T|", cn5Var.b, "|", strArr[i])), null);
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
        gj4 gj4Var = this.a;
        gj4Var.a();
        String str4 = gj4Var.c.a;
        gj4Var.a();
        String str5 = gj4Var.c.h;
        gj4Var.a();
        String str6 = gj4Var.c.b;
        lj4 lj4Var = this.b;
        ud1 ud1Var = lj4Var.c;
        if (ud1Var.c()) {
            URL a = lj4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = lj4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    lj4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    ud1Var.e(responseCode);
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
                    e = lj4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    lj4.b(c, str6, str4, str5);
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
                int F = km8.F(e.e);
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
                if (((a3b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ia0 ia0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((a3b) it.next()).b(ia0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
