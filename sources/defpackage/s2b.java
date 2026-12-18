package defpackage;

import android.content.SharedPreferences;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_account;
public final class s2b {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public TL_account.inputSimBindDiagnosticEvent i;

    public s2b(int i) {
        this.a = i;
    }

    public final void a() {
        this.b.clear();
        this.h = false;
        this.c = true;
        g().edit().remove("queue").remove("flush").apply();
    }

    public final void b() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            long j = currentTimeMillis - ((r2b) arrayList.get(size)).a;
            if (j > 2592000000L || j < -2592000000L) {
                arrayList.remove(size);
            }
        }
    }

    public final void c(TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent) {
        String str;
        d();
        b();
        r2b r2bVar = new r2b(System.currentTimeMillis(), inputsimbinddiagnosticevent);
        ArrayList arrayList = this.b;
        arrayList.add(r2bVar);
        while (arrayList.size() > 20) {
            arrayList.remove(0);
        }
        String str2 = inputsimbinddiagnosticevent.trigger;
        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
            this.h = true;
        }
        h();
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
        f(sb.toString());
    }

    public final void d() {
        ArrayList arrayList = this.b;
        if (!this.c) {
            this.c = true;
            this.h = g().getBoolean("flush", false);
            SerializedData serializedData = null;
            String string = g().getString("queue", null);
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
                            arrayList.add(new r2b(readInt64, TLdeserialize));
                        }
                    }
                    serializedData2.cleanup();
                } catch (Throwable th) {
                    th = th;
                    serializedData = serializedData2;
                    try {
                        pj4.g(th, true);
                        arrayList.clear();
                        b();
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            b();
        }
    }

    public final boolean e() {
        return ep7.s1(this.a).q4.B.f;
    }

    public final void f(String str) {
        if (g31.a) {
            pj4.b("simbind" + this.a + " diag: " + str);
        }
    }

    public final SharedPreferences g() {
        return fr1.l(new StringBuilder("simbind_diag"), this.a, a.b, 0);
    }

    public final void h() {
        ArrayList arrayList = this.b;
        int i = 0;
        if (arrayList.isEmpty()) {
            this.h = false;
            g().edit().remove("queue").remove("flush").apply();
            return;
        }
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(arrayList.size());
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r2b r2bVar = (r2b) obj;
            serializedData.writeInt64(r2bVar.a);
            r2bVar.b.serializeToStream(serializedData);
        }
        g().edit().putString("queue", Base64.encodeToString(serializedData.toByteArray(), 2)).putBoolean("flush", this.h).apply();
        serializedData.cleanup();
    }

    public final boolean i(eza ezaVar) {
        b();
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return false;
        }
        TL_account.reportSimBindDiagnostics reportsimbinddiagnostics = new TL_account.reportSimBindDiagnostics();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < arrayList.size() && i < 20; i++) {
            reportsimbinddiagnostics.events.add(((r2b) arrayList.get(i)).b);
            hashSet.add(((r2b) arrayList.get(i)).b.event_id);
        }
        this.d = true;
        f("upload " + reportsimbinddiagnostics.events.size());
        ConnectionsManager.getInstance(this.a).sendRequest(reportsimbinddiagnostics, new nh8(this, hashSet, ezaVar, (byte) 19), 2);
        return true;
    }

    public final void j() {
        int currentTime;
        if (!this.d && !this.g && e()) {
            d();
            ArrayList arrayList = this.b;
            if (!arrayList.isEmpty() && (currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime()) >= this.f && currentTime >= this.e) {
                if (this.h || arrayList.size() >= 20 || System.currentTimeMillis() - ((r2b) arrayList.get(0)).a >= 86400000) {
                    i(null);
                }
            }
        }
    }
}
