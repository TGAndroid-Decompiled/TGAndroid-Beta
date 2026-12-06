package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class os3 implements Runnable {
    public final byte a;
    public final ss3 b;

    public os3(ss3 ss3Var, byte b) {
        this.a = b;
        this.b = ss3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss3 ss3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ss3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ss3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, uic.h(ss3Var.currentAccount).n);
                                k97 k97Var = new k97(ss3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(k97Var);
                                if (intValue == 0) {
                                    arrayList.add(k97Var);
                                } else {
                                    arrayList2.add(k97Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                ss3Var.getFileLoader().m(arrayList);
                ss3Var.getFileLoader().m(arrayList2);
                ul.e3(new ix2(ss3Var, arrayList, arrayList2, (byte) 13));
                return;
            case 1:
                ss3Var.getNotificationCenter().a(ss3Var, 146);
                ss3Var.getNotificationCenter().a(ss3Var, 145);
                ss3Var.getNotificationCenter().a(ss3Var, 144);
                ss3Var.getNotificationCenter().a(ss3Var, 143);
                ss3Var.getNotificationCenter().a(ss3Var, 138);
                ss3Var.getNotificationCenter().a(ss3Var, 139);
                ss3Var.s(false);
                return;
            default:
                try {
                    ss3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
