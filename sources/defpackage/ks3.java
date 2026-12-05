package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ks3 implements Runnable {
    public final byte a;
    public final os3 b;

    public ks3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    os3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = os3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, nic.h(os3Var.currentAccount).n);
                                e97 e97Var = new e97(os3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(e97Var);
                                if (intValue == 0) {
                                    arrayList.add(e97Var);
                                } else {
                                    arrayList2.add(e97Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                os3Var.getFileLoader().m(arrayList);
                os3Var.getFileLoader().m(arrayList2);
                pl.e3(new dx2(os3Var, arrayList, arrayList2, (byte) 13));
                return;
            case 1:
                os3Var.getNotificationCenter().a(os3Var, 146);
                os3Var.getNotificationCenter().a(os3Var, 145);
                os3Var.getNotificationCenter().a(os3Var, 144);
                os3Var.getNotificationCenter().a(os3Var, 143);
                os3Var.getNotificationCenter().a(os3Var, 138);
                os3Var.getNotificationCenter().a(os3Var, 139);
                os3Var.s(false);
                return;
            default:
                try {
                    os3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}
