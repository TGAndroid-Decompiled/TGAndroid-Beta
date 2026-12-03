package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class is3 implements Runnable {
    public final byte a;
    public final ms3 b;

    public is3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ms3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ms3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, xgc.h(ms3Var.currentAccount).n);
                                s87 s87Var = new s87(ms3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(s87Var);
                                if (intValue == 0) {
                                    arrayList.add(s87Var);
                                } else {
                                    arrayList2.add(s87Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                ms3Var.getFileLoader().m(arrayList);
                ms3Var.getFileLoader().m(arrayList2);
                ol.d3(new dx2(ms3Var, arrayList, arrayList2, (byte) 13));
                return;
            case 1:
                ms3Var.getNotificationCenter().a(ms3Var, 144);
                ms3Var.getNotificationCenter().a(ms3Var, 143);
                ms3Var.getNotificationCenter().a(ms3Var, 142);
                ms3Var.getNotificationCenter().a(ms3Var, 141);
                ms3Var.getNotificationCenter().a(ms3Var, 136);
                ms3Var.getNotificationCenter().a(ms3Var, 137);
                ms3Var.s(false);
                return;
            default:
                try {
                    ms3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
