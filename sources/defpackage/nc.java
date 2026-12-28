package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nc {
    public static final String[] i = {"fast", "medium", "expert", "ultra"};
    public final int a;
    public long c;
    public e5d d;
    public boolean e;
    public long g;
    public final ArrayList b = new ArrayList();
    public int f = -1;
    public int h = -1;

    public nc(int i2) {
        this.a = i2;
        String string = gj7.w1(i2).d4.getString("agentSettings", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            this.d = e5d.a(serializedData, serializedData.readInt32(false), false);
            serializedData.cleanup();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public static nc c(int i2) {
        return gj7.w1(i2).E0();
    }

    public final void a(e5d e5dVar) {
        String str;
        this.d = e5dVar;
        if (e5dVar != null) {
            SerializedData serializedData = new SerializedData(e5dVar.getObjectSize());
            this.d.serializeToStream(serializedData);
            str = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
        } else {
            str = null;
        }
        gj7.w1(this.a).d4.edit().putString("agentSettings", str).apply();
        i();
    }

    public final String b() {
        e5d e5dVar = this.d;
        if (e5dVar != null && !TextUtils.isEmpty(e5dVar.effort)) {
            return this.d.effort;
        }
        return "medium";
    }

    public final z4d d(String str) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 < arrayList.size()) {
                if (TextUtils.equals(((z4d) arrayList.get(i2)).id, str)) {
                    return (z4d) arrayList.get(i2);
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final ArrayList e(String str) {
        TLObject tLObject;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String string = gj7.w1(this.a).d4.getString("agentRecentModels_" + str, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        int readInt322 = serializedData.readInt32(false);
                        if (-707511254 != readInt322) {
                            int i3 = x4d.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        x4d x4dVar = (x4d) TLObject.TLdeserialize("agentModel", tLObject, (InputSerializedData) serializedData, readInt322, false);
                        if (x4dVar != null && !TextUtils.isEmpty(x4dVar.id)) {
                            arrayList.add(x4dVar);
                        }
                    }
                    serializedData.cleanup();
                    return arrayList;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public final boolean f(long j) {
        return ((Set) gj7.w1(this.a).r4.H0.g).contains(Long.valueOf(j));
    }

    public final void g() {
        if (this.f < 0) {
            if (!this.b.isEmpty() && System.currentTimeMillis() - this.g < 1800000) {
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.hash = this.c;
            this.f = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new mc(this, (byte) 1));
        }
    }

    public final void h() {
        if (this.h >= 0) {
            return;
        }
        this.h = ConnectionsManager.getInstance(this.a).sendRequestTyped(new hkd((byte) 15), new lc((byte) 0), new mc(this, (byte) 0));
    }

    public final void i() {
        yv7.f(this.a).k(yv7.g4, new Object[0]);
    }
}
