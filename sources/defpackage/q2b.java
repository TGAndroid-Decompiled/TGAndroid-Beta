package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_account;
public final class q2b extends kh0 {
    public static final q2b[] e = new q2b[4];
    public static volatile long f;
    public static volatile boolean h;
    public final s2b a;
    public volatile TL_account.simBindState b;
    public int c;
    public o2b d;

    public q2b(int i) {
        super(i);
        this.a = new s2b(i);
    }

    public static q2b b(int i) {
        q2b q2bVar;
        q2b[] q2bVarArr = e;
        q2b q2bVar2 = q2bVarArr[i];
        if (q2bVar2 == null) {
            synchronized (q2b.class) {
                q2bVar = q2bVarArr[i];
                if (q2bVar == null) {
                    q2bVar = new q2b(i);
                    q2bVarArr[i] = q2bVar;
                }
            }
            return q2bVar;
        }
        return q2bVar2;
    }

    public static void c() {
        boolean z;
        if (!h) {
            h = true;
            Context context = a.b;
            try {
                z = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
            } catch (Exception unused) {
                z = false;
            }
            if (z) {
                try {
                    ud.w(context, new ts((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                try {
                    SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                    if (subscriptionManager != 0) {
                        ?? onSubscriptionsChangedListener = new SubscriptionManager.OnSubscriptionsChangedListener();
                        onSubscriptionsChangedListener.a = true;
                        if (Build.VERSION.SDK_INT >= 30) {
                            subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), onSubscriptionsChangedListener);
                        } else {
                            subscriptionManager.addOnSubscriptionsChangedListener(onSubscriptionsChangedListener);
                        }
                    }
                } catch (Throwable th2) {
                    pj4.g(th2, true);
                }
            }
        }
    }

    public final TL_account.inputSimBindDiagnosticEvent a(String str) {
        boolean z;
        int i;
        Network network;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = new TL_account.inputSimBindDiagnosticEvent();
        inputsimbinddiagnosticevent.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        inputsimbinddiagnosticevent.trigger = str;
        String str2 = "other";
        TL_account.inputSimInfo inputsiminfo = null;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                network = connectivityManager.getActiveNetwork();
            } else {
                network = null;
            }
            if (network != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            } else {
                networkCapabilities = null;
            }
            if (networkCapabilities == null) {
                str2 = "offline";
            } else if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(3)) {
                if (networkCapabilities.hasTransport(0)) {
                    str2 = "cellular";
                }
            } else {
                str2 = "wifi";
            }
        } catch (Throwable unused) {
        }
        inputsimbinddiagnosticevent.network = str2;
        inputsimbinddiagnosticevent.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        zc8 d = t2b.d(context);
        int[] iArr = new int[1];
        inputsimbinddiagnosticevent.subscriptions = t2b.e(context, iArr);
        inputsimbinddiagnosticevent.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        inputsimbinddiagnosticevent.active_subscription_count = iArr[0];
        inputsimbinddiagnosticevent.flags |= 10;
        byte b = d.b;
        if (b == 1) {
            z = true;
        } else {
            z = false;
        }
        inputsimbinddiagnosticevent.sim_present = z;
        if (b == 1) {
            TL_account.inputSimInfo inputsiminfo2 = new TL_account.inputSimInfo();
            int[] iArr2 = (int[]) d.c;
            if (iArr2.length == 1) {
                inputsiminfo2.subscription_id = iArr2[0];
                inputsiminfo2.flags |= 1;
            } else if (iArr2.length > 1) {
                inputsiminfo2.ambiguous = true;
            }
            String str3 = (String) d.e;
            inputsiminfo2.carrier = str3;
            if ((inputsiminfo2.flags & 1) != 0 || inputsiminfo2.ambiguous || !TextUtils.isEmpty(str3)) {
                inputsiminfo = inputsiminfo2;
            }
            inputsimbinddiagnosticevent.sim = inputsiminfo;
        }
        if (this.b != null && (i = this.c) > 0) {
            inputsimbinddiagnosticevent.cached_state_age_seconds = Math.max(0, Math.min(31536000, inputsimbinddiagnosticevent.client_date - i));
            inputsimbinddiagnosticevent.flags |= 512;
        }
        return inputsimbinddiagnosticevent;
    }

    public final void d(TL_account.updateSimBindState updatesimbindstate) {
        if (updatesimbindstate.state == null) {
            return;
        }
        Utilities.d.b(new gka(this, updatesimbindstate, (byte) 17));
    }
}
