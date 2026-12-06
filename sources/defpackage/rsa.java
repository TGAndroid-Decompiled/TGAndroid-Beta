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
public final class rsa extends ug0 {
    public static final rsa[] e = new rsa[4];
    public static volatile long f;
    public static volatile boolean h;
    public final tsa a;
    public volatile TL_account.simBindState b;
    public int c;
    public psa d;

    public rsa(int i) {
        super(i);
        this.a = new tsa(i);
    }

    public static rsa b(int i) {
        rsa rsaVar;
        rsa[] rsaVarArr = e;
        rsa rsaVar2 = rsaVarArr[i];
        if (rsaVar2 == null) {
            synchronized (rsa.class) {
                rsaVar = rsaVarArr[i];
                if (rsaVar == null) {
                    rsaVar = new rsa(i);
                    rsaVarArr[i] = rsaVar;
                }
            }
            return rsaVar;
        }
        return rsaVar2;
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
                    js.n(context, new ls((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
                } catch (Throwable th) {
                    if4.g(th, true);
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
                    if4.g(th2, true);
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
        h48 d = usa.d(context);
        int[] iArr = new int[1];
        inputsimbinddiagnosticevent.subscriptions = usa.e(context, iArr);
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
        Utilities.d.b(new b4a(this, updatesimbindstate, (byte) 24));
    }
}
