package defpackage;

import android.content.SharedPreferences;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_reportSimBindDiagnostics;
public final class m4b {
    public static final String[] j = {"AUTH_KEY_UNREGISTERED", "SESSION_REVOKED", "USER_DEACTIVATED", "BAD_REQUEST", "UNAUTHORIZED", "INTERNAL"};
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public TL_account.inputSimBindDiagnosticEvent i;

    public m4b(int i) {
        this.a = i;
    }

    public static String h(TLRPC.TL_error tL_error) {
        String str;
        boolean z;
        if (tL_error != null && (str = tL_error.text) != null) {
            int i = 0;
            if (!str.matches("FLOOD_WAIT_[0-9]{1,9}") && !str.matches("(SIM_BIND|PHONE_CODE)_[A-Z0-9_]{1,25}")) {
                z = false;
            } else {
                z = true;
            }
            while (!z) {
                if (i < 6) {
                    z = j[i].equals(str);
                    i++;
                } else {
                    return "other";
                }
            }
            return "error:".concat(str);
        }
        return null;
    }

    public final void a(TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent) {
        if (!this.g && f()) {
            d(inputsimbinddiagnosticevent);
            l();
        }
    }

    public final void b() {
        this.b.clear();
        this.h = false;
        this.c = true;
        i().edit().remove("queue").remove("flush").apply();
    }

    public final void c() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            long j2 = currentTimeMillis - ((l4b) arrayList.get(size)).a;
            if (j2 > 2592000000L || j2 < -2592000000L) {
                arrayList.remove(size);
            }
        }
    }

    public final void d(TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent) {
        String str;
        e();
        c();
        l4b l4bVar = new l4b(System.currentTimeMillis(), inputsimbinddiagnosticevent);
        ArrayList arrayList = this.b;
        arrayList.add(l4bVar);
        while (arrayList.size() > 20) {
            arrayList.remove(0);
        }
        String str2 = inputsimbinddiagnosticevent.trigger;
        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
            this.h = true;
        }
        j();
        StringBuilder sb = new StringBuilder("queued ");
        sb.append(inputsimbinddiagnosticevent.trigger);
        String str3 = "";
        if (inputsimbinddiagnosticevent.ui_event == null) {
            str = "";
        } else {
            str = "/" + inputsimbinddiagnosticevent.ui_event;
        }
        sb.append(str);
        if (inputsimbinddiagnosticevent.reason != null) {
            str3 = " reason=" + inputsimbinddiagnosticevent.reason;
        }
        sb.append(str3);
        sb.append(", pending ");
        sb.append(arrayList.size());
        g(sb.toString());
    }

    public final void e() {
        ArrayList arrayList = this.b;
        if (!this.c) {
            this.c = true;
            this.h = i().getBoolean("flush", false);
            SerializedData serializedData = null;
            String string = i().getString("queue", null);
            if (string == null) {
                return;
            }
            try {
                SerializedData serializedData2 = new SerializedData(Base64.decode(string, 0));
                try {
                    int readInt32 = serializedData2.readInt32(true);
                    for (int i = 0; i < readInt32; i++) {
                        long readInt64 = serializedData2.readInt64(true);
                        TL_account.inputSimBindDiagnosticEvent TLdeserialize = TL_account.inputSimBindDiagnosticEvent.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(new l4b(readInt64, TLdeserialize));
                        }
                    }
                    serializedData2.cleanup();
                } catch (Throwable th) {
                    th = th;
                    serializedData = serializedData2;
                    try {
                        tk4.g(th, true);
                        arrayList.clear();
                        c();
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            c();
        }
    }

    public final boolean f() {
        return pq7.v1(this.a).r4.B.f;
    }

    public final void g(String str) {
        if (g41.a) {
            tk4.b("simbind" + this.a + " diag: " + str);
        }
    }

    public final SharedPreferences i() {
        return ds1.l(new StringBuilder("simbind_diag"), this.a, a.b, 0);
    }

    public final void j() {
        ArrayList arrayList = this.b;
        int i = 0;
        if (arrayList.isEmpty()) {
            this.h = false;
            i().edit().remove("queue").remove("flush").apply();
            return;
        }
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(arrayList.size());
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l4b l4bVar = (l4b) obj;
            serializedData.writeInt64(l4bVar.a);
            l4bVar.b.serializeToStream(serializedData);
        }
        i().edit().putString("queue", Base64.encodeToString(serializedData.toByteArray(), 2)).putBoolean("flush", this.h).apply();
        serializedData.cleanup();
    }

    public final boolean k(sta staVar) {
        c();
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return false;
        }
        TLMethod_account_reportSimBindDiagnostics tLMethod_account_reportSimBindDiagnostics = new TLMethod_account_reportSimBindDiagnostics();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < arrayList.size() && i < 20; i++) {
            tLMethod_account_reportSimBindDiagnostics.events.add(((l4b) arrayList.get(i)).b);
            hashSet.add(((l4b) arrayList.get(i)).b.event_id);
        }
        this.d = true;
        g("upload " + tLMethod_account_reportSimBindDiagnostics.events.size());
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_reportSimBindDiagnostics, new zi8(this, hashSet, staVar, (byte) 19), 2);
        return true;
    }

    public final void l() {
        int currentTime;
        if (!this.d && !this.g && f()) {
            e();
            ArrayList arrayList = this.b;
            if (!arrayList.isEmpty() && (currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime()) >= this.f && currentTime >= this.e) {
                if (this.h || arrayList.size() >= 20 || System.currentTimeMillis() - ((l4b) arrayList.get(0)).a >= 86400000) {
                    k(null);
                }
            }
        }
    }
}
