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
import org.telegram.tgnet.TLRPC;
public final class gta {
    public static final String[] j = {"AUTH_KEY_UNREGISTERED", "SESSION_REVOKED", "USER_DEACTIVATED", "BAD_REQUEST", "UNAUTHORIZED", "INTERNAL"};
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public n7c i;

    public gta(int i) {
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

    public final void a(n7c n7cVar) {
        if (!this.g && f()) {
            d(n7cVar);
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
            long j2 = currentTimeMillis - ((fta) arrayList.get(size)).a;
            if (j2 > 2592000000L || j2 < -2592000000L) {
                arrayList.remove(size);
            }
        }
    }

    public final void d(n7c n7cVar) {
        String str;
        e();
        c();
        fta ftaVar = new fta(System.currentTimeMillis(), n7cVar);
        ArrayList arrayList = this.b;
        arrayList.add(ftaVar);
        while (arrayList.size() > 20) {
            arrayList.remove(0);
        }
        String str2 = n7cVar.trigger;
        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
            this.h = true;
        }
        j();
        StringBuilder sb = new StringBuilder("queued ");
        sb.append(n7cVar.trigger);
        String str3 = "";
        if (n7cVar.ui_event == null) {
            str = "";
        } else {
            str = "/" + n7cVar.ui_event;
        }
        sb.append(str);
        if (n7cVar.reason != null) {
            str3 = " reason=" + n7cVar.reason;
        }
        sb.append(str3);
        sb.append(", pending ");
        sb.append(arrayList.size());
        g(sb.toString());
    }

    public final void e() {
        TLObject tLObject;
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
                        int readInt322 = serializedData2.readInt32(true);
                        if (-900221194 != readInt322) {
                            int i2 = n7c.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        n7c n7cVar = (n7c) TLObject.TLdeserialize("inputSimBindDiagnosticEvent", tLObject, (InputSerializedData) serializedData2, readInt322, true);
                        if (n7cVar != null) {
                            arrayList.add(new fta(readInt64, n7cVar));
                        }
                    }
                    serializedData2.cleanup();
                } catch (Throwable th) {
                    th = th;
                    serializedData = serializedData2;
                    try {
                        tg4.g(th, true);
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
        return gj7.w1(this.a).r4.A.f;
    }

    public final void g(String str) {
        if (y21.a) {
            tg4.b("simbind" + this.a + " diag: " + str);
        }
    }

    public final SharedPreferences i() {
        return mq1.l(new StringBuilder("simbind_diag"), this.a, a.b, 0);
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
            fta ftaVar = (fta) obj;
            serializedData.writeInt64(ftaVar.a);
            ftaVar.b.serializeToStream(serializedData);
        }
        i().edit().putString("queue", Base64.encodeToString(serializedData.toByteArray(), 2)).putBoolean("flush", this.h).apply();
        serializedData.cleanup();
    }

    public final boolean k(xna xnaVar) {
        c();
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return false;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.events = new ArrayList<>();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < arrayList.size() && i < 20; i++) {
            tLMethod.events.add(((fta) arrayList.get(i)).b);
            hashSet.add(((fta) arrayList.get(i)).b.event_id);
        }
        this.d = true;
        g("upload " + tLMethod.events.size());
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zv8(this, hashSet, xnaVar, (byte) 15), 2);
        return true;
    }

    public final void l() {
        int currentTime;
        if (!this.d && !this.g && f()) {
            e();
            ArrayList arrayList = this.b;
            if (!arrayList.isEmpty() && (currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime()) >= this.f && currentTime >= this.e) {
                if (this.h || arrayList.size() >= 20 || System.currentTimeMillis() - ((fta) arrayList.get(0)).a >= 86400000) {
                    k(null);
                }
            }
        }
    }
}
