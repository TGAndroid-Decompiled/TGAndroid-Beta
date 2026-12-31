package defpackage;

import android.content.SharedPreferences;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class joa {
    public static final String[] j = {"AUTH_KEY_UNREGISTERED", "SESSION_REVOKED", "USER_DEACTIVATED", "BAD_REQUEST", "UNAUTHORIZED", "INTERNAL"};
    public final int a;
    public boolean b;
    public final ArrayList c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public Object i;

    public joa(int i, boolean z) {
        this.c = new ArrayList();
        this.i = new ArrayList();
        this.d = 1;
        this.e = 10;
        this.a = i;
        this.b = z;
    }

    public static String h(jxb jxbVar) {
        String str;
        boolean z;
        if (jxbVar != null && (str = jxbVar.text) != null) {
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

    public final void a(g6c g6cVar) {
        if (!this.g && f()) {
            d(g6cVar);
            l();
        }
    }

    public final void b() {
        this.c.clear();
        this.h = false;
        this.b = true;
        i().edit().remove("queue").remove("flush").apply();
    }

    public final void c() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            long j2 = currentTimeMillis - ((ioa) arrayList.get(size)).a;
            if (j2 > 2592000000L || j2 < -2592000000L) {
                arrayList.remove(size);
            }
        }
    }

    public final void d(g6c g6cVar) {
        String str;
        e();
        c();
        ioa ioaVar = new ioa(System.currentTimeMillis(), g6cVar);
        ArrayList arrayList = this.c;
        arrayList.add(ioaVar);
        while (arrayList.size() > 20) {
            arrayList.remove(0);
        }
        String str2 = g6cVar.trigger;
        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
            this.h = true;
        }
        j();
        StringBuilder sb = new StringBuilder("queued ");
        sb.append(g6cVar.trigger);
        String str3 = "";
        if (g6cVar.ui_event == null) {
            str = "";
        } else {
            str = "/" + g6cVar.ui_event;
        }
        sb.append(str);
        if (g6cVar.reason != null) {
            str3 = " reason=" + g6cVar.reason;
        }
        sb.append(str3);
        sb.append(", pending ");
        sb.append(arrayList.size());
        g(sb.toString());
    }

    public final void e() {
        TLObject tLObject;
        ArrayList arrayList = this.c;
        if (!this.b) {
            this.b = true;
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
                        int readInt322 = serializedData2.readInt32(true);
                        if (-900221194 != readInt322) {
                            int i2 = g6c.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        g6c g6cVar = (g6c) TLObject.TLdeserialize("inputSimBindDiagnosticEvent", tLObject, (InputSerializedData) serializedData2, readInt322, true);
                        if (g6cVar != null) {
                            arrayList.add(new ioa(readInt64, g6cVar));
                        }
                    }
                    serializedData2.cleanup();
                } catch (Throwable th) {
                    th = th;
                    serializedData = serializedData2;
                    try {
                        qe4.g(th, true);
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
        return gg7.w1(this.a).r4.B.f;
    }

    public final void g(String str) {
        if (n21.a) {
            qe4.b("simbind" + this.a + " diag: " + str);
        }
    }

    public final SharedPreferences i() {
        return vp1.l(new StringBuilder("simbind_diag"), this.a, a.b, 0);
    }

    public final void j() {
        ArrayList arrayList = this.c;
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
            ioa ioaVar = (ioa) obj;
            serializedData.writeInt64(ioaVar.a);
            ioaVar.b.serializeToStream(serializedData);
        }
        i().edit().putString("queue", Base64.encodeToString(serializedData.toByteArray(), 2)).putBoolean("flush", this.h).apply();
        serializedData.cleanup();
    }

    public final boolean k(lea leaVar) {
        c();
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return false;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.events = new ArrayList<>();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < arrayList.size() && i < 20; i++) {
            tLMethod.events.add(((ioa) arrayList.get(i)).b);
            hashSet.add(((ioa) arrayList.get(i)).b.event_id);
        }
        this.f = true;
        g("upload " + tLMethod.events.size());
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new z78(this, hashSet, leaVar, (byte) 18), 2);
        return true;
    }

    public final void l() {
        int currentTime;
        if (!this.f && !this.g && f()) {
            e();
            ArrayList arrayList = this.c;
            if (!arrayList.isEmpty() && (currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime()) >= this.e && currentTime >= this.d) {
                if (this.h || arrayList.size() >= 20 || System.currentTimeMillis() - ((ioa) arrayList.get(0)).a >= 86400000) {
                    k(null);
                }
            }
        }
    }

    public joa(int i) {
        this.c = new ArrayList();
        this.a = i;
    }
}
