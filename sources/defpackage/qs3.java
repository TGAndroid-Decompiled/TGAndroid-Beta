package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class qs3 implements Runnable {
    public final byte a;
    public final us3 b;

    public qs3(us3 us3Var, byte b) {
        this.a = b;
        this.b = us3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        us3 us3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    us3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = us3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, djc.h(us3Var.currentAccount).n);
                                ca7 ca7Var = new ca7(us3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(ca7Var);
                                if (intValue == 0) {
                                    arrayList.add(ca7Var);
                                } else {
                                    arrayList2.add(ca7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                us3Var.getFileLoader().m(arrayList);
                us3Var.getFileLoader().m(arrayList2);
                am.f3(new d13(us3Var, arrayList, arrayList2, (byte) 12));
                return;
            case 1:
                us3Var.getNotificationCenter().a(us3Var, 146);
                us3Var.getNotificationCenter().a(us3Var, 145);
                us3Var.getNotificationCenter().a(us3Var, 144);
                us3Var.getNotificationCenter().a(us3Var, 143);
                us3Var.getNotificationCenter().a(us3Var, 138);
                us3Var.getNotificationCenter().a(us3Var, 139);
                us3Var.s(false);
                return;
            default:
                try {
                    us3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}
