package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class or3 implements Runnable {
    public final byte a;
    public final sr3 b;

    public or3(sr3 sr3Var, byte b) {
        this.a = b;
        this.b = sr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sr3 sr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    sr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = sr3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, aec.h(sr3Var.currentAccount).n);
                                s67 s67Var = new s67(sr3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(s67Var);
                                if (intValue == 0) {
                                    arrayList.add(s67Var);
                                } else {
                                    arrayList2.add(s67Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                sr3Var.getFileLoader().l(arrayList);
                sr3Var.getFileLoader().l(arrayList2);
                hm.c3(new iw2(sr3Var, arrayList, arrayList2, (byte) 14));
                return;
            case 1:
                sr3Var.getNotificationCenter().a(sr3Var, 144);
                sr3Var.getNotificationCenter().a(sr3Var, 143);
                sr3Var.getNotificationCenter().a(sr3Var, 142);
                sr3Var.getNotificationCenter().a(sr3Var, 141);
                sr3Var.getNotificationCenter().a(sr3Var, 136);
                sr3Var.getNotificationCenter().a(sr3Var, 137);
                sr3Var.s(false);
                return;
            default:
                try {
                    sr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
