package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class te7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public te7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        s67 s67Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (s67Var = (s67) arrayList.get(0)) == null) {
            return null;
        }
        return s67Var.F0();
    }

    public final void b() {
        if (!this.f && !this.e) {
            this.f = true;
            TLRPC.TL_getSavedMusic tL_getSavedMusic = new TLRPC.TL_getSavedMusic();
            int i = this.a;
            tL_getSavedMusic.id = ye7.t1(i).p1(this.b);
            tL_getSavedMusic.offset = this.c.size();
            tL_getSavedMusic.limit = 30;
            ConnectionsManager.getInstance(i).sendRequest(tL_getSavedMusic, new o35(this, (byte) 14));
        }
    }

    public final void c(int i, int i2) {
        s67 s67Var;
        TLRPC.Document F0;
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        s67 s67Var2 = (s67) arrayList.get(i);
        arrayList.set(i, (s67) arrayList.get(i2));
        arrayList.set(i2, s67Var2);
        if (a() != a) {
            e();
        }
        if (i2 == 0) {
            s67Var = null;
        } else {
            s67Var = (s67) arrayList.get(i2 - 1);
        }
        TLRPC.Document F02 = s67Var2.F0();
        if (s67Var == null) {
            F0 = null;
        } else {
            F0 = s67Var.F0();
        }
        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
        if (F02 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = F02.id;
        tL_inputDocument.access_hash = F02.access_hash;
        byte[] bArr = F02.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (F0 != null) {
            tL_account_saveMusic.flags |= 2;
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            tL_account_saveMusic.after_id = tL_inputDocument2;
            tL_inputDocument2.id = F0.id;
            tL_inputDocument2.access_hash = F0.access_hash;
            byte[] bArr2 = F0.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        tL_account_saveMusic.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, null);
    }

    public final s67 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = rha.p();
        int i = this.a;
        ye7 t1 = ye7.t1(i);
        long j = this.b;
        tL_message.peer_id = t1.z1(j);
        tL_message.from_id = ye7.t1(i).z1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        s67 s67Var = new s67(i, tL_message, false, false);
        s67Var.K(true);
        return s67Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        ye7 t1 = ye7.t1(i);
        long j = this.b;
        TLRPC.UserFull Z1 = t1.Z1(j);
        if (Z1 == null) {
            return;
        }
        int i2 = Z1.flags2;
        if (a == null) {
            Z1.flags2 = i2 & (-2097153);
            Z1.saved_music = null;
        } else {
            Z1.flags2 = i2 | 2097152;
            Z1.saved_music = a;
        }
        nh7.a0(i).l2(Z1, false);
        aec.h(i).u(true);
        op7.f(i).k(op7.X3, Long.valueOf(j));
    }
}
