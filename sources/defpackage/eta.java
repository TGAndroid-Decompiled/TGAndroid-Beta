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
public final class eta extends ph0 {
    public static final eta[] a0 = new eta[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public dy6 J;
    public long K;
    public d8f L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final gta R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public zsa W;
    public String X;
    public q7c Y;
    public s7c Z;
    public volatile boolean a;
    public boolean b;
    public volatile l4d c;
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

    public eta(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eta.<init>(int):void");
    }

    public static String C(s7c s7cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(s7cVar.status);
        sb.append(':');
        sb.append(s7cVar.matched_subscription_id);
        sb.append(':');
        sb.append(s7cVar.ambiguous);
        sb.append(':');
        sb.append(s7cVar.active_subscription_count);
        ArrayList<r7c> arrayList = s7cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                r7c r7cVar = arrayList.get(i);
                i++;
                r7c r7cVar2 = r7cVar;
                sb.append('/');
                sb.append(r7cVar2.slot_index);
                sb.append(',');
                sb.append(r7cVar2.subscription_id);
                sb.append(',');
                sb.append(r7cVar2.number_readable);
                sb.append(',');
                sb.append(r7cVar2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(s7c s7cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(s7cVar.status);
        sb.append(" seq=");
        sb.append(s7cVar.seq);
        sb.append(" matched=");
        sb.append(s7cVar.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(s7cVar.ambiguous);
        sb.append(" count=");
        sb.append(s7cVar.active_subscription_count);
        ArrayList<r7c> arrayList = s7cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                r7c r7cVar = arrayList.get(i);
                i++;
                r7c r7cVar2 = r7cVar;
                sb.append(" [slot ");
                sb.append(r7cVar2.slot_index);
                sb.append(" sub=");
                sb.append(r7cVar2.subscription_id);
                sb.append(" readable=");
                sb.append(r7cVar2.number_readable);
                sb.append(" matches=");
                sb.append(r7cVar2.number_matches);
                sb.append(" mcc=");
                sb.append(r7cVar2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (s7cVar.env != null) {
            sb.append(" env wifi=");
            sb.append(s7cVar.env.wifi);
            sb.append(" cell=");
            sb.append(s7cVar.env.cellular);
            sb.append(" vpn=");
            sb.append(s7cVar.env.vpn);
            sb.append(" airplane=");
            sb.append(s7cVar.env.airplane);
        }
        return sb.toString();
    }

    public static String g(l4d l4dVar) {
        if (l4dVar == null) {
            return "null";
        }
        return "bound=" + l4dVar.bound + " primary=" + l4dVar.primary + " weak=" + l4dVar.weak + " required=" + l4dVar.required + " restricted=" + l4dVar.restricted + " limited=" + l4dVar.limited + " until=" + l4dVar.until_date + " prompt=" + l4dVar.prompt + " next_check=" + l4dVar.next_check + " last_seq=" + l4dVar.last_seq;
    }

    public static eta n(int i) {
        eta etaVar;
        eta[] etaVarArr = a0;
        eta etaVar2 = etaVarArr[i];
        if (etaVar2 == null) {
            synchronized (eta.class) {
                etaVar = etaVarArr[i];
                if (etaVar == null) {
                    etaVar = new eta(i);
                    etaVarArr[i] = etaVar;
                }
            }
            return etaVar;
        }
        return etaVar2;
    }

    public static boolean o(int i) {
        return n(i).a;
    }

    public static void t() {
        if (!c0) {
            c0 = true;
            Context context = a.b;
            if (u4.o(context)) {
                try {
                    pe.w(context, new et((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
                } catch (Throwable th) {
                    tg4.g(th, true);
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
                    tg4.g(th2, true);
                }
            }
        }
    }

    public final void A(cyc cycVar) {
        if (cycVar.state == null) {
            return;
        }
        Utilities.d.b(new mda(this, cycVar, (byte) 16));
    }

    public final int B() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eta.B():int");
    }

    public final void D() {
        String encodeToString;
        SharedPreferences.Editor edit = z().edit();
        edit.putBoolean("simb_frozen", this.a);
        l4d l4dVar = this.c;
        if (l4dVar == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(l4dVar.getObjectSize());
            l4dVar.serializeToStream(serializedData);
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
                ((s7c) obj).serializeToStream(serializedData2);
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
        this.J = new dy6(this, str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            nm.h3(new zsa(this, (byte) 4));
            if (!z) {
                v("unfrozen");
                nm.h3(new zsa(this, (byte) 3));
            }
        }
    }

    public final String a() {
        qzc f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(ezc ezcVar, String str) {
        ArrayList z0 = gj7.z0(ezcVar, cyc.class);
        if (!z0.isEmpty()) {
            c(((cyc) h50.g(1, z0)).state, str);
        }
        getMessagesController().f4(ezcVar, false);
    }

    public final void c(l4d l4dVar, String str) {
        boolean z;
        zoc zocVar;
        String str2;
        int i;
        zoc zocVar2 = zoc.simBindPromptWarning;
        StringBuilder p = vs8.p("state from ", str, ": ");
        p.append(g(l4dVar));
        v(p.toString());
        l4d l4dVar2 = this.c;
        this.c = l4dVar;
        this.T = (int) (System.currentTimeMillis() / 1000);
        if (l4dVar.bound && l4dVar.primary) {
            nm.h3(new yt6((byte) 26));
        }
        if ((l4dVar2 != null && l4dVar2.primary && !l4dVar.primary) || !l4dVar.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (l4dVar.bound && l4dVar.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        nm.h3(new zsa(this, (byte) 4));
        if (l4dVar.restricted != this.a) {
            F(l4dVar.restricted);
        }
        if (this.U != null && !this.a && !p() && (zocVar = l4dVar.prompt) != zoc.simBindPromptBind && zocVar != zoc.simBindPromptPermission) {
            if (this.V) {
                str2 = "cleared_tap";
            } else {
                str2 = "cleared_auto";
            }
            h("recovery", str2, this.U);
            this.U = null;
            D();
        }
        if (l4dVar2 != null && l4dVar2.prompt == zocVar2) {
            z = true;
        } else {
            z = false;
        }
        if (l4dVar.prompt == zocVar2 && !z && r() && e()) {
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
                e51 m = t4.m(this.d, a.b, a());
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
                    String C = C((s7c) m.c);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        s7c s7cVar = (s7c) m.c;
                        s7cVar.trigger = str;
                        s7cVar.seq = w();
                        s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        s7cVar.fresh = true;
                        this.n = C;
                        StringBuilder p = vs8.p("check (", str, "): ");
                        p.append(f(s7cVar));
                        v(p.toString());
                        k(s7cVar, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return s7cVar.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        l4d l4dVar = this.c;
        if (!getMessagesController().r4.B.f) {
            if (l4dVar == null || !l4dVar.required) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void h(String str, String str2, String str3) {
        gta gtaVar = this.R;
        if (!gtaVar.f()) {
            return;
        }
        n7c j = j(str);
        j.ui_event = str2;
        j.correlation_id = str3;
        gtaVar.a(j);
    }

    public final void i(String str, String str2) {
        if (!this.R.f()) {
            return;
        }
        n7c j = j("bind");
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

    public final n7c j(String str) {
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
        q7c q7cVar = null;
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
        p68 q = u4.q(context);
        int[] iArr = new int[1];
        tLObject.subscriptions = u4.r(context, iArr);
        tLObject.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        tLObject.active_subscription_count = iArr[0];
        tLObject.flags |= 10;
        l4d l4dVar = this.c;
        if (l4dVar != null && l4dVar.bound && l4dVar.primary) {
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
                q7cVar = tLObject2;
            }
            tLObject.sim = q7cVar;
        }
        int i7 = this.d;
        if (i7 > 0) {
            tLObject.local_bound_subscription_id = i7;
            tLObject.flags |= 64;
        }
        if (l4dVar != null && (i = this.T) > 0) {
            tLObject.cached_state_age_seconds = Math.max(0, Math.min(31536000, tLObject.client_date - i));
            tLObject.flags |= 512;
        }
        tLObject.last_server_outcome = this.S;
        return tLObject;
    }

    public final void k(s7c s7cVar, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((s7c) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(s7cVar);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, d8f d8fVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        nm.h3(new jx1(d8fVar, i, (byte) 5));
    }

    public final void m() {
        int currentTime;
        if (!this.y) {
            ArrayList arrayList = this.f;
            if (!arrayList.isEmpty() && (currentTime = getConnectionsManager().getCurrentTime()) >= this.s && currentTime >= this.w) {
                this.y = true;
                s7c s7cVar = (s7c) arrayList.get(0);
                ?? tLMethod = new TLMethod();
                tLMethod.status = s7cVar;
                getConnectionsManager().sendRequest(tLMethod, new eh7(this, s7cVar, (byte) 29), 2);
            }
        }
    }

    public final boolean p() {
        l4d l4dVar = this.c;
        if (l4dVar != null && l4dVar.limited && !this.a) {
            return true;
        }
        return false;
    }

    public final boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : (Set) getMessagesController().r4.D.g) {
            if (!str2.isEmpty() && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        l4d l4dVar = this.c;
        if (l4dVar != null && l4dVar.bound && l4dVar.primary) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        l4d l4dVar = this.c;
        if (l4dVar != null && l4dVar.bound && !l4dVar.primary) {
            return true;
        }
        return false;
    }

    public final void u(zsa zsaVar) {
        Utilities.d.b(new mda(this, zsaVar, (byte) 20));
    }

    public final void v(String str) {
        if (y21.a) {
            tg4.b("simbind" + this.currentAccount + ": " + str);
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
        l4d l4dVar = this.c;
        if (l4dVar != null) {
            long j2 = l4dVar.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new zsa(this, (byte) 11));
    }

    public final void y() {
        if (!p() && B() < 0) {
            return;
        }
        nm.h3(new zsa(this, (byte) 5));
    }

    public final SharedPreferences z() {
        return gj7.w1(this.currentAccount).d4;
    }
}
