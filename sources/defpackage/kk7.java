package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.tlgen.TLMethod_users_getSavedMusic;
public final class kk7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public kk7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        fc7 fc7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (fc7Var = (fc7) arrayList.get(0)) == null) {
            return null;
        }
        return fc7Var.I0();
    }

    public final void b() {
        if (!this.f && !this.e) {
            this.f = true;
            TLMethod_users_getSavedMusic tLMethod_users_getSavedMusic = new TLMethod_users_getSavedMusic();
            int i = this.a;
            tLMethod_users_getSavedMusic.id = pk7.u1(i).q1(this.b);
            tLMethod_users_getSavedMusic.offset = this.c.size();
            tLMethod_users_getSavedMusic.limit = 30;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_users_getSavedMusic, new ef5(this, (byte) 13));
        }
    }

    public final void c(int i, int i2) {
        fc7 fc7Var;
        TLRPC.Document I0;
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        fc7 fc7Var2 = (fc7) arrayList.get(i);
        arrayList.set(i, (fc7) arrayList.get(i2));
        arrayList.set(i2, fc7Var2);
        if (a() != a) {
            e();
        }
        if (i2 == 0) {
            fc7Var = null;
        } else {
            fc7Var = (fc7) arrayList.get(i2 - 1);
        }
        TLRPC.Document I02 = fc7Var2.I0();
        if (fc7Var == null) {
            I0 = null;
        } else {
            I0 = fc7Var.I0();
        }
        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
        if (I02 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tLMethod_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = I02.id;
        tL_inputDocument.access_hash = I02.access_hash;
        byte[] bArr = I02.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (I0 != null) {
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            tLMethod_account_saveMusic.after_id = tL_inputDocument2;
            tL_inputDocument2.id = I0.id;
            tL_inputDocument2.access_hash = I0.access_hash;
            byte[] bArr2 = I0.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        tLMethod_account_saveMusic.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, null);
    }

    public final fc7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = hqa.p();
        int i = this.a;
        pk7 u1 = pk7.u1(i);
        long j = this.b;
        tL_message.peer_id = u1.A1(j);
        tL_message.from_id = pk7.u1(i).A1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        fc7 fc7Var = new fc7(i, tL_message, false, false);
        fc7Var.L(true);
        return fc7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        pk7 u1 = pk7.u1(i);
        long j = this.b;
        TLRPC.UserFull a2 = u1.a2(j);
        if (a2 == null) {
            return;
        }
        int i2 = a2.flags2;
        if (a == null) {
            a2.flags2 = i2 & (-2097153);
            a2.saved_music = null;
        } else {
            a2.flags2 = i2 | 2097152;
            a2.saved_music = a;
        }
        en7.a0(i).p2(a2, false);
        znc.h(i).u(true);
        xw7.f(i).k(xw7.c4, Long.valueOf(j));
    }
}
