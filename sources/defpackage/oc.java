package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class oc {
    public static final String[] i = {"fast", "medium", "expert", "ultra"};
    public final int a;
    public int b;
    public int c;
    public long d;
    public boolean e;
    public long f;
    public Object g;
    public Object h;

    public oc(int i2) {
        this.g = new ArrayList();
        this.b = -1;
        this.c = -1;
        this.a = i2;
        String string = gg7.w1(i2).d4.getString("agentSettings", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            this.h = agd.a(serializedData, serializedData.readInt32(false), false);
            serializedData.cleanup();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public static oc c(int i2) {
        return gg7.w1(i2).E0();
    }

    public final void a(agd agdVar) {
        String str;
        this.h = agdVar;
        if (agdVar != null) {
            SerializedData serializedData = new SerializedData(agdVar.getObjectSize());
            ((agd) this.h).serializeToStream(serializedData);
            str = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
        } else {
            str = null;
        }
        gg7.w1(this.a).d4.edit().putString("agentSettings", str).apply();
        i();
    }

    public final String b() {
        agd agdVar = (agd) this.h;
        if (agdVar != null && !TextUtils.isEmpty(agdVar.effort)) {
            return ((agd) this.h).effort;
        }
        return "medium";
    }

    public final vfd d(String str) {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (TextUtils.equals(((vfd) arrayList.get(i2)).id, str)) {
                return (vfd) arrayList.get(i2);
            }
        }
        return null;
    }

    public final ArrayList e(String str) {
        TLObject tLObject;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String string = gg7.w1(this.a).d4.getString("agentRecentModels_" + str, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        int readInt322 = serializedData.readInt32(false);
                        if (-707511254 != readInt322) {
                            int i3 = tfd.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        tfd tfdVar = (tfd) TLObject.TLdeserialize("agentModel", tLObject, (InputSerializedData) serializedData, readInt322, false);
                        if (tfdVar != null && !TextUtils.isEmpty(tfdVar.id)) {
                            arrayList.add(tfdVar);
                        }
                    }
                    serializedData.cleanup();
                    return arrayList;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public final boolean f(long j) {
        return ((Set) gg7.w1(this.a).r4.I0.g).contains(Long.valueOf(j));
    }

    public final void g() {
        if (this.b < 0) {
            if (!((ArrayList) this.g).isEmpty() && System.currentTimeMillis() - this.f < 1800000) {
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.hash = this.d;
            this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new mc((byte) 0), new nc(this, (byte) 1));
        }
    }

    public final void h() {
        if (this.c >= 0) {
            return;
        }
        this.c = ConnectionsManager.getInstance(this.a).sendRequestTyped(new ewd((byte) 15), new mc((byte) 0), new nc(this, (byte) 0));
    }

    public final void i() {
        ws7.f(this.a).k(ws7.g4, new Object[0]);
    }

    public final void j() {
        Object l;
        nb0 nb0Var = (nb0) this.h;
        zjb zjbVar = (zjb) nb0Var.f;
        e84 e84Var = (e84) nb0Var.a;
        if (!e84Var.g()) {
            if (this.e) {
                zjbVar.i(2);
            }
            this.e = false;
            return;
        }
        zye y0 = e84Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(e84Var.A());
        }
        int k0 = e84Var.k0();
        int L = e84Var.L();
        long k = e84Var.k();
        if (l != null && k0 == -1) {
            k -= pjf.n0(y0.g(l, (wye) nb0Var.e).e);
        }
        ((xjb) nb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i2 = this.a;
        if (z && Objects.equals(l, this.g) && k0 == this.b && L == this.c && k == this.d) {
            if (elapsedRealtime - this.f >= i2) {
                ((y74) nb0Var.c).a.w1(new n74(2, new tgb(2, i2), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.g = l;
        this.b = k0;
        this.c = L;
        this.d = k;
        zjbVar.i(2);
        zjbVar.k(2, i2);
    }

    public oc(nb0 nb0Var, int i2) {
        this.h = nb0Var;
        this.a = i2;
    }
}
