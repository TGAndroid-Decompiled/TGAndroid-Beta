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
    public y7d d;
    public boolean e;
    public long g;
    public final ArrayList b = new ArrayList();
    public int f = -1;
    public int h = -1;

    public nc(int i2) {
        this.a = i2;
        String string = mk7.w1(i2).d4.getString("agentSettings", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            this.d = y7d.a(serializedData, serializedData.readInt32(false), false);
            serializedData.cleanup();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public static nc c(int i2) {
        return mk7.w1(i2).E0();
    }

    public final void a(y7d y7dVar) {
        String str;
        this.d = y7dVar;
        if (y7dVar != null) {
            SerializedData serializedData = new SerializedData(y7dVar.getObjectSize());
            this.d.serializeToStream(serializedData);
            str = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
        } else {
            str = null;
        }
        mk7.w1(this.a).d4.edit().putString("agentSettings", str).apply();
        i();
    }

    public final String b() {
        y7d y7dVar = this.d;
        if (y7dVar != null && !TextUtils.isEmpty(y7dVar.effort)) {
            return this.d.effort;
        }
        return "medium";
    }

    public final t7d d(String str) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 < arrayList.size()) {
                if (TextUtils.equals(((t7d) arrayList.get(i2)).id, str)) {
                    return (t7d) arrayList.get(i2);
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
            String string = mk7.w1(this.a).d4.getString("agentRecentModels_" + str, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        int readInt322 = serializedData.readInt32(false);
                        if (-707511254 != readInt322) {
                            int i3 = r7d.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        r7d r7dVar = (r7d) TLObject.TLdeserialize("agentModel", tLObject, (InputSerializedData) serializedData, readInt322, false);
                        if (r7dVar != null && !TextUtils.isEmpty(r7dVar.id)) {
                            arrayList.add(r7dVar);
                        }
                    }
                    serializedData.cleanup();
                    return arrayList;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public final boolean f(long j) {
        return ((Set) mk7.w1(this.a).r4.I0.g).contains(Long.valueOf(j));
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
        this.h = ConnectionsManager.getInstance(this.a).sendRequestTyped(new cnd((byte) 15), new lc((byte) 0), new mc(this, (byte) 0));
    }

    public final void i() {
        ex7.f(this.a).k(ex7.g4, new Object[0]);
    }
}
