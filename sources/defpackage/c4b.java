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
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class c4b extends ii0 {
    public static final c4b[] a0 = new c4b[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public y47 J;
    public long K;
    public qhe L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final e4b R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public y3b W;
    public String X;
    public TL_account.inputSimInfo Y;
    public TL_account.inputSimStatus Z;
    public volatile boolean a;
    public boolean b;
    public volatile TL_account.simBindState c;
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

    public c4b(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4b.<init>(int):void");
    }

    public static String C(TL_account.inputSimStatus inputsimstatus) {
        StringBuilder sb = new StringBuilder();
        sb.append(inputsimstatus.status);
        sb.append(':');
        sb.append(inputsimstatus.matched_subscription_id);
        sb.append(':');
        sb.append(inputsimstatus.ambiguous);
        sb.append(':');
        sb.append(inputsimstatus.active_subscription_count);
        ArrayList<TL_account.inputSimSlot> arrayList = inputsimstatus.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_account.inputSimSlot inputsimslot = arrayList.get(i);
                i++;
                TL_account.inputSimSlot inputsimslot2 = inputsimslot;
                sb.append('/');
                sb.append(inputsimslot2.slot_index);
                sb.append(',');
                sb.append(inputsimslot2.subscription_id);
                sb.append(',');
                sb.append(inputsimslot2.number_readable);
                sb.append(',');
                sb.append(inputsimslot2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(TL_account.inputSimStatus inputsimstatus) {
        StringBuilder sb = new StringBuilder();
        sb.append(inputsimstatus.status);
        sb.append(" seq=");
        sb.append(inputsimstatus.seq);
        sb.append(" matched=");
        sb.append(inputsimstatus.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(inputsimstatus.ambiguous);
        sb.append(" count=");
        sb.append(inputsimstatus.active_subscription_count);
        ArrayList<TL_account.inputSimSlot> arrayList = inputsimstatus.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_account.inputSimSlot inputsimslot = arrayList.get(i);
                i++;
                TL_account.inputSimSlot inputsimslot2 = inputsimslot;
                sb.append(" [slot ");
                sb.append(inputsimslot2.slot_index);
                sb.append(" sub=");
                sb.append(inputsimslot2.subscription_id);
                sb.append(" readable=");
                sb.append(inputsimslot2.number_readable);
                sb.append(" matches=");
                sb.append(inputsimslot2.number_matches);
                sb.append(" mcc=");
                sb.append(inputsimslot2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (inputsimstatus.env != null) {
            sb.append(" env wifi=");
            sb.append(inputsimstatus.env.wifi);
            sb.append(" cell=");
            sb.append(inputsimstatus.env.cellular);
            sb.append(" vpn=");
            sb.append(inputsimstatus.env.vpn);
            sb.append(" airplane=");
            sb.append(inputsimstatus.env.airplane);
        }
        return sb.toString();
    }

    public static String g(TL_account.simBindState simbindstate) {
        if (simbindstate == null) {
            return "null";
        }
        return "bound=" + simbindstate.bound + " primary=" + simbindstate.primary + " weak=" + simbindstate.weak + " required=" + simbindstate.required + " restricted=" + simbindstate.restricted + " limited=" + simbindstate.limited + " until=" + simbindstate.until_date + " prompt=" + simbindstate.prompt + " next_check=" + simbindstate.next_check + " last_seq=" + simbindstate.last_seq;
    }

    public static c4b n(int i) {
        c4b c4bVar;
        c4b[] c4bVarArr = a0;
        c4b c4bVar2 = c4bVarArr[i];
        if (c4bVar2 == null) {
            synchronized (c4b.class) {
                c4bVar = c4bVarArr[i];
                if (c4bVar == null) {
                    c4bVar = new c4b(i);
                    c4bVarArr[i] = c4bVar;
                }
            }
            return c4bVar;
        }
        return c4bVar2;
    }

    public static boolean o(int i) {
        return n(i).a;
    }

    public static void t() {
        if (!c0) {
            c0 = true;
            Context context = a.b;
            if (f4b.d(context)) {
                try {
                    te.w(context, new st((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
                } catch (Throwable th) {
                    mk4.g(th, true);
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
                    mk4.g(th2, true);
                }
            }
        }
    }

    public final void A(afc afcVar) {
        if (afcVar.state == null) {
            return;
        }
        Utilities.d.b(new tja(this, afcVar, (byte) 19));
    }

    public final int B() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4b.B():int");
    }

    public final void D() {
        String encodeToString;
        SharedPreferences.Editor edit = z().edit();
        edit.putBoolean("simb_frozen", this.a);
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(simbindstate.getObjectSize());
            simbindstate.serializeToStream(serializedData);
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
                ((TL_account.inputSimStatus) obj).serializeToStream(serializedData2);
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
        this.J = new y47(this, str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            an.h3(new y3b(this, (byte) 4));
            if (!z) {
                v("unfrozen");
                an.h3(new y3b(this, (byte) 3));
            }
        }
    }

    public final String a() {
        TLRPC.User f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(TLRPC.Updates updates, String str) {
        ArrayList z0 = kq7.z0(updates, afc.class);
        if (!z0.isEmpty()) {
            c(((afc) w50.g(1, z0)).state, str);
        }
        getMessagesController().f4(updates, false);
    }

    public final void c(TL_account.simBindState simbindstate, String str) {
        boolean z;
        v8c v8cVar;
        String str2;
        int i;
        v8c v8cVar2 = v8c.simBindPromptWarning;
        StringBuilder p = g19.p("state from ", str, ": ");
        p.append(g(simbindstate));
        v(p.toString());
        TL_account.simBindState simbindstate2 = this.c;
        this.c = simbindstate;
        this.T = (int) (System.currentTimeMillis() / 1000);
        if (simbindstate.bound && simbindstate.primary) {
            an.h3(new w07((byte) 26));
        }
        if ((simbindstate2 != null && simbindstate2.primary && !simbindstate.primary) || !simbindstate.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (simbindstate.bound && simbindstate.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        an.h3(new y3b(this, (byte) 4));
        if (simbindstate.restricted != this.a) {
            F(simbindstate.restricted);
        }
        if (this.U != null && !this.a && !p() && (v8cVar = simbindstate.prompt) != v8c.simBindPromptBind && v8cVar != v8c.simBindPromptPermission) {
            if (this.V) {
                str2 = "cleared_tap";
            } else {
                str2 = "cleared_auto";
            }
            h("recovery", str2, this.U);
            this.U = null;
            D();
        }
        if (simbindstate2 != null && simbindstate2.prompt == v8cVar2) {
            z = true;
        } else {
            z = false;
        }
        if (simbindstate.prompt == v8cVar2 && !z && r() && e()) {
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
                g4b d = h4b.d(this.d, a.b, a());
                if (d.b) {
                    v("check (" + str + "): transitional SIM state");
                    int i = this.I;
                    this.I = i + 1;
                    if (i < 6) {
                        E(10000L, str, z);
                        return 0L;
                    }
                } else {
                    this.I = 0;
                    String C = C(d.a);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        TL_account.inputSimStatus inputsimstatus = d.a;
                        inputsimstatus.trigger = str;
                        inputsimstatus.seq = w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        this.n = C;
                        StringBuilder p = g19.p("check (", str, "): ");
                        p.append(f(inputsimstatus));
                        v(p.toString());
                        k(inputsimstatus, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return inputsimstatus.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        TL_account.simBindState simbindstate = this.c;
        if (!getMessagesController().r4.C.f) {
            if (simbindstate == null || !simbindstate.required) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void h(String str, String str2, String str3) {
        e4b e4bVar = this.R;
        if (!e4bVar.f()) {
            return;
        }
        TL_account.inputSimBindDiagnosticEvent j = j(str);
        j.ui_event = str2;
        j.correlation_id = str3;
        e4bVar.a(j);
    }

    public final void i(String str, String str2) {
        if (!this.R.f()) {
            return;
        }
        TL_account.inputSimBindDiagnosticEvent j = j("bind");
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

    public final TL_account.inputSimBindDiagnosticEvent j(String str) {
        String str2;
        boolean z;
        int i;
        int i2;
        String str3;
        boolean z2;
        Network network;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = new TL_account.inputSimBindDiagnosticEvent();
        inputsimbinddiagnosticevent.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        inputsimbinddiagnosticevent.trigger = str;
        String str4 = "other";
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
        inputsimbinddiagnosticevent.network = str2;
        inputsimbinddiagnosticevent.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        je8 e = f4b.e(context);
        int[] iArr = new int[1];
        inputsimbinddiagnosticevent.subscriptions = f4b.f(context, iArr);
        inputsimbinddiagnosticevent.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        inputsimbinddiagnosticevent.active_subscription_count = iArr[0];
        inputsimbinddiagnosticevent.flags |= 10;
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null && simbindstate.bound && simbindstate.primary) {
            byte b = e.b;
            if (b != 1) {
                if (b == 2) {
                    str4 = "no_subscription";
                }
            } else if (((int[]) e.c).length == 0) {
                if (Build.VERSION.SDK_INT < 29 && context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
                    str4 = "permission_missing";
                }
            } else {
                int i3 = this.d;
                str4 = i3 <= 0 ? "bound_missing" : e.b(i3) ? "bound_ready" : "different_subscription";
            }
            inputsimbinddiagnosticevent.reason = str4;
            int i4 = this.d;
            if (i4 > 0 && ((int[]) e.c).length > 0 && !e.b(i4)) {
                z2 = true;
            } else {
                z2 = false;
            }
            inputsimbinddiagnosticevent.sim_changed = z2;
        }
        byte b2 = e.b;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        inputsimbinddiagnosticevent.sim_present = z;
        if (b2 == 1) {
            TL_account.inputSimInfo inputsiminfo2 = new TL_account.inputSimInfo();
            int i5 = this.d;
            if (i5 > 0 && e.b(i5)) {
                i2 = this.d;
            } else {
                i2 = -1;
            }
            if (i2 < 0) {
                int[] iArr2 = (int[]) e.c;
                if (iArr2.length == 1) {
                    i2 = iArr2[0];
                }
            }
            if (i2 > 0) {
                inputsiminfo2.subscription_id = i2;
                inputsiminfo2.flags |= 1;
            } else if (((int[]) e.c).length > 1) {
                inputsiminfo2.ambiguous = true;
            }
            if (i2 > 0) {
                int i6 = 0;
                while (true) {
                    int[] iArr3 = (int[]) e.c;
                    if (i6 < iArr3.length) {
                        if (iArr3[i6] == i2) {
                            str3 = ((String[]) e.d)[i6];
                            break;
                        }
                        i6++;
                    } else {
                        str3 = null;
                        break;
                    }
                }
            } else {
                str3 = (String) e.e;
            }
            inputsiminfo2.carrier = str3;
            if ((inputsiminfo2.flags & 1) != 0 || inputsiminfo2.ambiguous || !TextUtils.isEmpty(str3)) {
                inputsiminfo = inputsiminfo2;
            }
            inputsimbinddiagnosticevent.sim = inputsiminfo;
        }
        int i7 = this.d;
        if (i7 > 0) {
            inputsimbinddiagnosticevent.local_bound_subscription_id = i7;
            inputsimbinddiagnosticevent.flags |= 64;
        }
        if (simbindstate != null && (i = this.T) > 0) {
            inputsimbinddiagnosticevent.cached_state_age_seconds = Math.max(0, Math.min(31536000, inputsimbinddiagnosticevent.client_date - i));
            inputsimbinddiagnosticevent.flags |= 512;
        }
        inputsimbinddiagnosticevent.last_server_outcome = this.S;
        return inputsimbinddiagnosticevent;
    }

    public final void k(TL_account.inputSimStatus inputsimstatus, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((TL_account.inputSimStatus) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(inputsimstatus);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, qhe qheVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        an.h3(new dz1(qheVar, i, (byte) 5));
    }

    public final void m() {
        int currentTime;
        if (!this.y) {
            ArrayList arrayList = this.f;
            if (!arrayList.isEmpty() && (currentTime = getConnectionsManager().getCurrentTime()) >= this.s && currentTime >= this.w) {
                this.y = true;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) arrayList.get(0);
                ?? tLMethod = new TLMethod();
                tLMethod.status = inputsimstatus;
                getConnectionsManager().sendRequest(tLMethod, new x3b(this, inputsimstatus, (byte) 0), 2);
            }
        }
    }

    public final boolean p() {
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null && simbindstate.limited && !this.a) {
            return true;
        }
        return false;
    }

    public final boolean q(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : getMessagesController().r4.E.f) {
                if (!str2.isEmpty() && str.startsWith(str2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean r() {
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null && simbindstate.bound && simbindstate.primary) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null && simbindstate.bound && !simbindstate.primary) {
            return true;
        }
        return false;
    }

    public final void u(y3b y3bVar) {
        Utilities.d.b(new tja(this, y3bVar, (byte) 23));
    }

    public final void v(String str) {
        if (a41.a) {
            mk4.b("simbind" + this.currentAccount + ": " + str);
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
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null) {
            long j2 = simbindstate.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new y3b(this, (byte) 11));
    }

    public final void y() {
        if (!p() && B() < 0) {
            return;
        }
        an.h3(new y3b(this, (byte) 5));
    }

    public final SharedPreferences z() {
        return kq7.w1(this.currentAccount).d4;
    }
}
