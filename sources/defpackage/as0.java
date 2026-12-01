package defpackage;

import android.animation.AnimatorSet;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.utils.twidget.z;
public final class as0 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public as0(FirebaseMessaging firebaseMessaging, long j) {
        this.a = (byte) 1;
        this.e = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ru7("firebase-iid-executor"));
        this.d = firebaseMessaging;
        this.b = j;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.c = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) ((FirebaseMessaging) this.d).b.getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        try {
            if (((FirebaseMessaging) this.d).a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Token successfully retrieved");
                return true;
            } else {
                return true;
            }
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e.getMessage() == null) {
                    Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                    return false;
                }
                throw e;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override
    public final void run() {
        String str;
        switch (this.a) {
            case 0:
                cs0 cs0Var = (cs0) this.e;
                if (cs0Var.y == ((AnimatorSet) this.c)) {
                    ds0 ds0Var = cs0Var.d;
                    j6d j6dVar = ds0Var.w;
                    if (j6dVar != null && !j6dVar.e()) {
                        z zVar = ds0Var.w.e;
                        if (zVar == null) {
                            str = null;
                        } else {
                            str = zVar.U;
                        }
                        if (str == null && System.currentTimeMillis() - this.b < 250) {
                            gl.e3(this, 16L);
                            return;
                        }
                    }
                    ((hv6) this.d).run();
                    return;
                }
                return;
            default:
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
                rda t = rda.t();
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.d;
                if (t.v(firebaseMessaging.b)) {
                    wakeLock.acquire();
                }
                try {
                    try {
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.k = true;
                        }
                        if (!firebaseMessaging.i.e()) {
                            firebaseMessaging.f(false);
                            if (!rda.t().v(firebaseMessaging.b)) {
                                return;
                            }
                        } else if (rda.t().u(firebaseMessaging.b) && !a()) {
                            slb slbVar = new slb();
                            slbVar.c = this;
                            slbVar.a();
                            if (!rda.t().v(firebaseMessaging.b)) {
                                return;
                            }
                        } else {
                            if (b()) {
                                firebaseMessaging.f(false);
                            } else {
                                firebaseMessaging.i(this.b);
                            }
                            if (!rda.t().v(firebaseMessaging.b)) {
                                return;
                            }
                        }
                    } catch (IOException e) {
                        Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");
                        firebaseMessaging.f(false);
                        if (!rda.t().v(firebaseMessaging.b)) {
                            return;
                        }
                    }
                    wakeLock.release();
                    return;
                } catch (Throwable th) {
                    if (rda.t().v(firebaseMessaging.b)) {
                        wakeLock.release();
                    }
                    throw th;
                }
        }
    }

    public as0(cs0 cs0Var, AnimatorSet animatorSet, long j, hv6 hv6Var) {
        this.a = (byte) 0;
        this.e = cs0Var;
        this.c = animatorSet;
        this.b = j;
        this.d = hv6Var;
    }
}
