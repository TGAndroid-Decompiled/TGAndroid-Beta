package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class fq7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public fq7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        vh7 vh7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (vh7Var = (vh7) arrayList.get(0)) == null) {
            return null;
        }
        return vh7Var.I0();
    }

    public final void b() {
        if (!this.f && !this.e) {
            this.f = true;
            ?? tLMethod = new TLMethod();
            int i = this.a;
            tLMethod.id = kq7.w1(i).s1(this.b);
            tLMethod.offset = this.c.size();
            tLMethod.limit = 30;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new lk5(this, (byte) 13));
        }
    }

    public final void c(int i, int i2) {
        vh7 vh7Var;
        TLRPC.Document I0;
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        vh7 vh7Var2 = (vh7) arrayList.get(i);
        arrayList.set(i, (vh7) arrayList.get(i2));
        arrayList.set(i2, vh7Var2);
        if (a() != a) {
            e();
        }
        if (i2 == 0) {
            vh7Var = null;
        } else {
            vh7Var = (vh7) arrayList.get(i2 - 1);
        }
        TLRPC.Document I02 = vh7Var2.I0();
        if (vh7Var == null) {
            I0 = null;
        } else {
            I0 = vh7Var.I0();
        }
        ?? tLMethod = new TLMethod();
        if (I02 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tLMethod.id = tL_inputDocument;
        tL_inputDocument.id = I02.id;
        tL_inputDocument.access_hash = I02.access_hash;
        byte[] bArr = I02.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (I0 != null) {
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            tLMethod.after_id = tL_inputDocument2;
            tL_inputDocument2.id = I0.id;
            tL_inputDocument2.access_hash = I0.access_hash;
            byte[] bArr2 = I0.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        tLMethod.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, null);
    }

    public final vh7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = pxa.p();
        int i = this.a;
        kq7 w1 = kq7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.from_id = kq7.w1(i).C1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        vh7 vh7Var = new vh7(i, tL_message, false, false);
        vh7Var.L(true);
        return vh7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        kq7 w1 = kq7.w1(i);
        long j = this.b;
        TLRPC.UserFull c2 = w1.c2(j);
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
        at7.b0(i).q2(c2, false);
        mfe.h(i).u(true);
        e38.f(i).k(e38.c4, Long.valueOf(j));
    }
}
