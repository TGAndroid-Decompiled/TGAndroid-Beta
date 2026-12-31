package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class hoa extends jh0 {
    public static final hoa[] a0 = new hoa[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public pv6 J;
    public long K;
    public yjf L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final joa R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public coa W;
    public String X;
    public j6c Y;
    public l6c Z;
    public volatile boolean a;
    public boolean b;
    public volatile hfd c;
    public int d;
    public long e;
    public final ArrayList f;
    public int h;
    public String n;
    public int r;
    public int s;
    public int w;
    public boolean x;
    public boolean y;

    public hoa(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.<init>(int):void");
    }

    public static String C(l6c l6cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(l6cVar.status);
        sb.append(':');
        sb.append(l6cVar.matched_subscription_id);
        sb.append(':');
        sb.append(l6cVar.ambiguous);
        sb.append(':');
        sb.append(l6cVar.active_subscription_count);
        ArrayList<k6c> arrayList = l6cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                k6c k6cVar = arrayList.get(i);
                i++;
                k6c k6cVar2 = k6cVar;
                sb.append('/');
                sb.append(k6cVar2.slot_index);
                sb.append(',');
                sb.append(k6cVar2.subscription_id);
                sb.append(',');
                sb.append(k6cVar2.number_readable);
                sb.append(',');
                sb.append(k6cVar2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(l6c l6cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(l6cVar.status);
        sb.append(" seq=");
        sb.append(l6cVar.seq);
        sb.append(" matched=");
        sb.append(l6cVar.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(l6cVar.ambiguous);
        sb.append(" count=");
        sb.append(l6cVar.active_subscription_count);
        ArrayList<k6c> arrayList = l6cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                k6c k6cVar = arrayList.get(i);
                i++;
                k6c k6cVar2 = k6cVar;
                sb.append(" [slot ");
                sb.append(k6cVar2.slot_index);
                sb.append(" sub=");
                sb.append(k6cVar2.subscription_id);
                sb.append(" readable=");
                sb.append(k6cVar2.number_readable);
                sb.append(" matches=");
                sb.append(k6cVar2.number_matches);
                sb.append(" mcc=");
                sb.append(k6cVar2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (l6cVar.env != null) {
            sb.append(" env wifi=");
            sb.append(l6cVar.env.wifi);
            sb.append(" cell=");
            sb.append(l6cVar.env.cellular);
            sb.append(" vpn=");
            sb.append(l6cVar.env.vpn);
            sb.append(" airplane=");
            sb.append(l6cVar.env.airplane);
        }
        return sb.toString();
    }

    public static String g(hfd hfdVar) {
        if (hfdVar == null) {
            return "null";
        }
        return "bound=" + hfdVar.bound + " primary=" + hfdVar.primary + " weak=" + hfdVar.weak + " required=" + hfdVar.required + " restricted=" + hfdVar.restricted + " limited=" + hfdVar.limited + " until=" + hfdVar.until_date + " prompt=" + hfdVar.prompt + " next_check=" + hfdVar.next_check + " last_seq=" + hfdVar.last_seq;
    }

    public static hoa n(int i) {
        hoa hoaVar;
        hoa[] hoaVarArr = a0;
        hoa hoaVar2 = hoaVarArr[i];
        if (hoaVar2 == null) {
            synchronized (hoa.class) {
                hoaVar = hoaVarArr[i];
                if (hoaVar == null) {
                    hoaVar = new hoa(i);
                    hoaVarArr[i] = hoaVar;
                }
            }
            return hoaVar;
        }
        return hoaVar2;
    }

    public static boolean o(int i) {
        return n(i).a;
    }

    public static void t() {
        if (!c0) {
            c0 = true;
            Context context = a.b;
            if (w4.o(context)) {
                try {
                    re.w(context, new gt((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
                } catch (Throwable th) {
                    qe4.g(th, true);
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
                    qe4.g(th2, true);
                }
            }
        }
    }

    public final void A(d7d d7dVar) {
        if (d7dVar.state == null) {
            return;
        }
        Utilities.d.b(new s2a(this, d7dVar, (byte) 21));
    }

    public final int B() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.B():int");
    }

    public final void D() {
        String encodeToString;
        SharedPreferences.Editor edit = z().edit();
        edit.putBoolean("simb_frozen", this.a);
        hfd hfdVar = this.c;
        if (hfdVar == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(hfdVar.getObjectSize());
            hfdVar.serializeToStream(serializedData);
            encodeToString = Base64.encodeToString(serializedData.toByteArray(), 2);
            serializedData.cleanup();
        }
        edit.putString("simb_state", encodeToString);
        edit.putInt("simb_anchor", this.d);
        edit.putInt("simb_last_report", this.h);
        edit.putInt("simb_next_check_done", this.r);
        edit.putString("simb_outcome", this.S);
        edit.putInt("simb_state_time", this.T);
        edit.putString("simb_corr", this.U);
        if (this.f.isEmpty()) {
            edit.remove("simb_outbox");
        } else {
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeInt32(this.f.size());
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((l6c) obj).serializeToStream(serializedData2);
            }
            edit.putString("simb_outbox", Base64.encodeToString(serializedData2.toByteArray(), 2));
            serializedData2.cleanup();
        }
        edit.apply();
    }

    public final void E(long j, String str, boolean z) {
        if (this.J != null) {
            Utilities.d.a(this.J);
        }
        this.J = new pv6(this, str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            pm.h3(new coa(this, (byte) 4));
            if (!z) {
                v("unfrozen");
                pm.h3(new coa(this, (byte) 3));
            }
        }
    }

    public final String a() {
        s8d f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(g8d g8dVar, String str) {
        ArrayList z0 = gg7.z0(g8dVar, d7d.class);
        if (!z0.isEmpty()) {
            c(((d7d) c50.g(1, z0)).state, str);
        }
        getMessagesController().d4(g8dVar, false);
    }

    public final void c(hfd hfdVar, String str) {
        boolean z;
        awc awcVar;
        String str2;
        int i;
        awc awcVar2 = awc.simBindPromptWarning;
        StringBuilder p = qp8.p("state from ", str, ": ");
        p.append(g(hfdVar));
        v(p.toString());
        hfd hfdVar2 = this.c;
        this.c = hfdVar;
        this.T = (int) (System.currentTimeMillis() / 1000);
        if (hfdVar.bound && hfdVar.primary) {
            pm.h3(new doa((byte) 0));
        }
        if ((hfdVar2 != null && hfdVar2.primary && !hfdVar.primary) || !hfdVar.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (hfdVar.bound && hfdVar.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        pm.h3(new coa(this, (byte) 4));
        if (hfdVar.restricted != this.a) {
            F(hfdVar.restricted);
        }
        if (this.U != null && !this.a && !p() && (awcVar = hfdVar.prompt) != awc.simBindPromptBind && awcVar != awc.simBindPromptPermission) {
            if (this.V) {
                str2 = "cleared_tap";
            } else {
                str2 = "cleared_auto";
            }
            h("recovery", str2, this.U);
            this.U = null;
            D();
        }
        if (hfdVar2 != null && hfdVar2.prompt == awcVar2) {
            z = true;
        } else {
            z = false;
        }
        if (hfdVar.prompt == awcVar2 && !z && r() && e()) {
            E(0L, "resume", false);
        }
        y();
    }

    public final long d(String str, boolean z) {
        boolean z2;
        if (r()) {
            if (!"recovery".equals(str) && !"permission_result".equals(str)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 || e()) {
                t41 m = v4.m(this.d, a.b, a());
                if (m.b) {
                    v("check (" + str + "): transitional SIM state");
                    int i = this.I;
                    this.I = i + 1;
                    if (i < 6) {
                        E(10000L, str, z);
                        return 0L;
                    }
                } else {
                    this.I = 0;
                    String C = C((l6c) m.c);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        l6c l6cVar = (l6c) m.c;
                        l6cVar.trigger = str;
                        l6cVar.seq = w();
                        l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        l6cVar.fresh = true;
                        this.n = C;
                        StringBuilder p = qp8.p("check (", str, "): ");
                        p.append(f(l6cVar));
                        v(p.toString());
                        k(l6cVar, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return l6cVar.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        hfd hfdVar = this.c;
        if (!getMessagesController().r4.C.f) {
            if (hfdVar == null || !hfdVar.required) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void h(String str, String str2, String str3) {
        joa joaVar = this.R;
        if (!joaVar.f()) {
            return;
        }
        g6c j = j(str);
        j.ui_event = str2;
        j.correlation_id = str3;
        joaVar.a(j);
    }

    public final void i(String str, String str2) {
        if (!this.R.f()) {
            return;
        }
        g6c j = j("bind");
        j.correlation_id = str2;
        j.code_entry = str;
        if (!"none".equals(str)) {
            if (!SmsReceiver.d) {
                j.retriever_result = "not_started";
            } else {
                j.retriever_result = SmsReceiver.b;
                j.retriever_error = SmsReceiver.c;
            }
        }
        this.R.a(j);
    }

    public final g6c j(String str) {
        String str2;
        boolean z;
        int i;
        int i2;
        String str3;
        boolean z2;
        Network network;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        ?? tLObject = new TLObject();
        tLObject.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        tLObject.trigger = str;
        String str4 = "other";
        j6c j6cVar = null;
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
        } catch (Throwable unused) {
        }
        if (networkCapabilities == null) {
            str2 = "offline";
        } else if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(3)) {
            if (networkCapabilities.hasTransport(0)) {
                str2 = "cellular";
            }
            str2 = "other";
        } else {
            str2 = "wifi";
        }
        tLObject.network = str2;
        tLObject.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        x38 q = w4.q(context);
        int[] iArr = new int[1];
        tLObject.subscriptions = w4.r(context, iArr);
        tLObject.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        tLObject.active_subscription_count = iArr[0];
        tLObject.flags |= 10;
        hfd hfdVar = this.c;
        if (hfdVar != null && hfdVar.bound && hfdVar.primary) {
            byte b = q.b;
            if (b != 1) {
                if (b == 2) {
                    str4 = "no_subscription";
                }
            } else if (((int[]) q.c).length == 0) {
                if (Build.VERSION.SDK_INT < 29 && context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
                    str4 = "permission_missing";
                }
            } else {
                int i3 = this.d;
                str4 = i3 <= 0 ? "bound_missing" : q.b(i3) ? "bound_ready" : "different_subscription";
            }
            tLObject.reason = str4;
            int i4 = this.d;
            if (i4 > 0 && ((int[]) q.c).length > 0 && !q.b(i4)) {
                z2 = true;
            } else {
                z2 = false;
            }
            tLObject.sim_changed = z2;
        }
        byte b2 = q.b;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        tLObject.sim_present = z;
        if (b2 == 1) {
            ?? tLObject2 = new TLObject();
            int i5 = this.d;
            if (i5 > 0 && q.b(i5)) {
                i2 = this.d;
            } else {
                i2 = -1;
            }
            if (i2 < 0) {
                int[] iArr2 = (int[]) q.c;
                if (iArr2.length == 1) {
                    i2 = iArr2[0];
                }
            }
            if (i2 > 0) {
                tLObject2.subscription_id = i2;
                tLObject2.flags |= 1;
            } else if (((int[]) q.c).length > 1) {
                tLObject2.ambiguous = true;
            }
            if (i2 > 0) {
                int i6 = 0;
                while (true) {
                    int[] iArr3 = (int[]) q.c;
                    if (i6 < iArr3.length) {
                        if (iArr3[i6] == i2) {
                            str3 = ((String[]) q.d)[i6];
                            break;
                        }
                        i6++;
                    } else {
                        str3 = null;
                        break;
                    }
                }
            } else {
                str3 = (String) q.e;
            }
            tLObject2.carrier = str3;
            if ((tLObject2.flags & 1) != 0 || tLObject2.ambiguous || !TextUtils.isEmpty(str3)) {
                j6cVar = tLObject2;
            }
            tLObject.sim = j6cVar;
        }
        int i7 = this.d;
        if (i7 > 0) {
            tLObject.local_bound_subscription_id = i7;
            tLObject.flags |= 64;
        }
        if (hfdVar != null && (i = this.T) > 0) {
            tLObject.cached_state_age_seconds = Math.max(0, Math.min(31536000, tLObject.client_date - i));
            tLObject.flags |= 512;
        }
        tLObject.last_server_outcome = this.S;
        return tLObject;
    }

    public final void k(l6c l6cVar, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((l6c) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(l6cVar);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, yjf yjfVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        pm.h3(new hw1(yjfVar, i, (byte) 5));
    }

    public final void m() {
        int currentTime;
        if (!this.y) {
            ArrayList arrayList = this.f;
            if (!arrayList.isEmpty() && (currentTime = getConnectionsManager().getCurrentTime()) >= this.s && currentTime >= this.w) {
                this.y = true;
                l6c l6cVar = (l6c) arrayList.get(0);
                ?? tLMethod = new TLMethod();
                tLMethod.status = l6cVar;
                getConnectionsManager().sendRequest(tLMethod, new boa(this, l6cVar, (byte) 0), 2);
            }
        }
    }

    public final boolean p() {
        hfd hfdVar = this.c;
        if (hfdVar != null && hfdVar.limited && !this.a) {
            return true;
        }
        return false;
    }

    public final boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : (Set) getMessagesController().r4.E.g) {
            if (!str2.isEmpty() && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        hfd hfdVar = this.c;
        if (hfdVar != null && hfdVar.bound && hfdVar.primary) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        hfd hfdVar = this.c;
        if (hfdVar != null && hfdVar.bound && !hfdVar.primary) {
            return true;
        }
        return false;
    }

    public final void u(coa coaVar) {
        Utilities.d.b(new s2a(this, coaVar, (byte) 25));
    }

    public final void v(String str) {
        if (n21.a) {
            qe4.b("simbind" + this.currentAccount + ": " + str);
        }
    }

    public final synchronized long w() {
        long currentTimeMillis;
        long j = this.e;
        if (j > 0) {
            currentTimeMillis = j + 1;
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        hfd hfdVar = this.c;
        if (hfdVar != null) {
            long j2 = hfdVar.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new coa(this, (byte) 11));
    }

    public final void y() {
        if (!p() && B() < 0) {
            return;
        }
        pm.h3(new coa(this, (byte) 5));
    }

    public final SharedPreferences z() {
        return gg7.w1(this.currentAccount).d4;
    }
}
