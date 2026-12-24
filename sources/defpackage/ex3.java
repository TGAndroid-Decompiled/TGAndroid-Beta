package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ex3 implements Runnable {
    public final byte a;
    public final ix3 b;

    public ex3(ix3 ix3Var, byte b) {
        this.a = b;
        this.b = ix3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix3 ix3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ix3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ix3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, hwc.h(ix3Var.currentAccount).n);
                                fi7 fi7Var = new fi7(ix3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(fi7Var);
                                if (intValue == 0) {
                                    arrayList.add(fi7Var);
                                } else {
                                    arrayList2.add(fi7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                ix3Var.getFileLoader().m(arrayList);
                ix3Var.getFileLoader().m(arrayList2);
                cn.g3(new x33(ix3Var, arrayList, arrayList2, (byte) 12));
                return;
            case 1:
                ix3Var.getNotificationCenter().a(ix3Var, 146);
                ix3Var.getNotificationCenter().a(ix3Var, 145);
                ix3Var.getNotificationCenter().a(ix3Var, 144);
                ix3Var.getNotificationCenter().a(ix3Var, 143);
                ix3Var.getNotificationCenter().a(ix3Var, 138);
                ix3Var.getNotificationCenter().a(ix3Var, 139);
                ix3Var.s(false);
                return;
            default:
                try {
                    ix3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
