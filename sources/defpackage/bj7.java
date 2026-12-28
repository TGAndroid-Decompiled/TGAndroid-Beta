package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class bj7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public bj7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        xa7 xa7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (xa7Var = (xa7) arrayList.get(0)) == null) {
            return null;
        }
        return xa7Var.I0();
    }

    public final void b() {
        if (!this.f && !this.e) {
            this.f = true;
            ?? tLMethod = new TLMethod();
            int i = this.a;
            tLMethod.id = gj7.w1(i).s1(this.b);
            tLMethod.offset = this.c.size();
            tLMethod.limit = 30;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new wj5(this, (byte) 12));
        }
    }

    public final void c(int i, int i2) {
        xa7 xa7Var;
        TLRPC.Document I0;
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        xa7 xa7Var2 = (xa7) arrayList.get(i);
        arrayList.set(i, (xa7) arrayList.get(i2));
        arrayList.set(i2, xa7Var2);
        if (a() != a) {
            e();
        }
        if (i2 == 0) {
            xa7Var = null;
        } else {
            xa7Var = (xa7) arrayList.get(i2 - 1);
        }
        TLRPC.Document I02 = xa7Var2.I0();
        if (xa7Var == null) {
            I0 = null;
        } else {
            I0 = xa7Var.I0();
        }
        ?? tLMethod = new TLMethod();
        if (I02 == null) {
            return;
        }
        i3c i3cVar = new i3c((byte) 0);
        tLMethod.id = i3cVar;
        i3cVar.id = I02.id;
        i3cVar.access_hash = I02.access_hash;
        byte[] bArr = I02.file_reference;
        i3cVar.file_reference = bArr;
        if (bArr == null) {
            i3cVar.file_reference = new byte[0];
        }
        if (I0 != null) {
            i3c i3cVar2 = new i3c((byte) 0);
            tLMethod.after_id = i3cVar2;
            i3cVar2.id = I0.id;
            i3cVar2.access_hash = I0.access_hash;
            byte[] bArr2 = I0.file_reference;
            i3cVar2.file_reference = bArr2;
            if (bArr2 == null) {
                i3cVar2.file_reference = new byte[0];
            }
        }
        tLMethod.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, null);
    }

    public final xa7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = fna.p();
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.from_id = gj7.w1(i).C1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        xa7 xa7Var = new xa7(i, tL_message, false, false);
        xa7Var.L(true);
        return xa7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.b;
        rzc c2 = w1.c2(j);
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
        xl7.b0(i).q2(c2, false);
        b6f.h(i).u(true);
        yv7.f(i).k(yv7.c4, Long.valueOf(j));
    }
}
