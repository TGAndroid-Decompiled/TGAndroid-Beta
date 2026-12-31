package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class bg7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public bg7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        z77 z77Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (z77Var = (z77) arrayList.get(0)) == null) {
            return null;
        }
        return z77Var.I0();
    }

    public final void b() {
        if (!this.f && !this.e) {
            this.f = true;
            ?? tLMethod = new TLMethod();
            int i = this.a;
            tLMethod.id = gg7.w1(i).s1(this.b);
            tLMethod.offset = this.c.size();
            tLMethod.limit = 30;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zg5(this, (byte) 12));
        }
    }

    public final void c(int i, int i2) {
        z77 z77Var;
        TLRPC.Document I0;
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        z77 z77Var2 = (z77) arrayList.get(i);
        arrayList.set(i, (z77) arrayList.get(i2));
        arrayList.set(i2, z77Var2);
        if (a() != a) {
            e();
        }
        if (i2 == 0) {
            z77Var = null;
        } else {
            z77Var = (z77) arrayList.get(i2 - 1);
        }
        TLRPC.Document I02 = z77Var2.I0();
        if (z77Var == null) {
            I0 = null;
        } else {
            I0 = z77Var.I0();
        }
        ?? tLMethod = new TLMethod();
        if (I02 == null) {
            return;
        }
        d1c d1cVar = new d1c((byte) 0);
        tLMethod.id = d1cVar;
        d1cVar.id = I02.id;
        d1cVar.access_hash = I02.access_hash;
        byte[] bArr = I02.file_reference;
        d1cVar.file_reference = bArr;
        if (bArr == null) {
            d1cVar.file_reference = new byte[0];
        }
        if (I0 != null) {
            d1c d1cVar2 = new d1c((byte) 0);
            tLMethod.after_id = d1cVar2;
            d1cVar2.id = I0.id;
            d1cVar2.access_hash = I0.access_hash;
            byte[] bArr2 = I0.file_reference;
            d1cVar2.file_reference = bArr2;
            if (bArr2 == null) {
                d1cVar2.file_reference = new byte[0];
            }
        }
        tLMethod.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, null);
    }

    public final z77 d(TLRPC.Document document) {
        fac facVar = new fac();
        facVar.id = oia.p();
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.b;
        facVar.peer_id = w1.C1(j);
        facVar.from_id = gg7.w1(i).C1(j);
        mfc mfcVar = new mfc();
        facVar.media = mfcVar;
        mfcVar.document = document;
        z77 z77Var = new z77(i, facVar, false, false);
        z77Var.L(true);
        return z77Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.b;
        t8d c2 = w1.c2(j);
        if (c2 == null) {
            return;
        }
        int i2 = c2.flags2;
        if (a == null) {
            c2.flags2 = i2 & (-2097153);
            c2.saved_music = null;
        } else {
            c2.flags2 = i2 | 2097152;
            c2.saved_music = a;
        }
        wi7.c0(i).r2(c2, false);
        zhf.h(i).u(true);
        ws7.f(i).k(ws7.c4, Long.valueOf(j));
    }
}
