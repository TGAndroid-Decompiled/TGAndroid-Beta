package defpackage;

import android.content.SharedPreferences;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_account;
public final class jta {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public TL_account.inputSimBindDiagnosticEvent i;

    public jta(int i) {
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
            long j = currentTimeMillis - ((ita) arrayList.get(size)).a;
            if (j > 2592000000L || j < -2592000000L) {
                arrayList.remove(size);
            }
        }
    }

    public final void c(TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent) {
        String str;
        d();
        b();
        ita itaVar = new ita(System.currentTimeMillis(), inputsimbinddiagnosticevent);
        ArrayList arrayList = this.b;
        arrayList.add(itaVar);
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
                            arrayList.add(new ita(readInt64, TLdeserialize));
                        }
                    }
                    serializedData2.cleanup();
                } catch (Throwable th) {
                    th = th;
                    serializedData = serializedData2;
                    try {
                        lf4.g(th, true);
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
        return li7.s1(this.a).n4.A.f;
    }

    public final void f(String str) {
        if (o21.a) {
            lf4.b("simbind" + this.a + " diag: " + str);
        }
    }

    public final SharedPreferences g() {
        return kq1.m(new StringBuilder("simbind_diag"), this.a, a.b, 0);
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
            ita itaVar = (ita) obj;
            serializedData.writeInt64(itaVar.a);
            itaVar.b.serializeToStream(serializedData);
        }
        g().edit().putString("queue", Base64.encodeToString(serializedData.toByteArray(), 2)).putBoolean("flush", this.h).apply();
        serializedData.cleanup();
    }

    public final boolean i(ep9 ep9Var) {
        b();
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return false;
        }
        TL_account.reportSimBindDiagnostics reportsimbinddiagnostics = new TL_account.reportSimBindDiagnostics();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < arrayList.size() && i < 20; i++) {
            reportsimbinddiagnostics.events.add(((ita) arrayList.get(i)).b);
            hashSet.add(((ita) arrayList.get(i)).b.event_id);
        }
        this.d = true;
        f("upload " + reportsimbinddiagnostics.events.size());
        ConnectionsManager.getInstance(this.a).sendRequest(reportsimbinddiagnostics, new fv8(this, hashSet, ep9Var, (byte) 16), 2);
        return true;
    }

    public final void j() {
        int currentTime;
        if (!this.d && !this.g && e()) {
            d();
            ArrayList arrayList = this.b;
            if (!arrayList.isEmpty() && (currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime()) >= this.f && currentTime >= this.e) {
                if (this.h || arrayList.size() >= 20 || System.currentTimeMillis() - ((ita) arrayList.get(0)).a >= 86400000) {
                    i(null);
                }
            }
        }
    }
}
