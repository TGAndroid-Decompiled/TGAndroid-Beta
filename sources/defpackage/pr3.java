package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class pr3 implements Runnable {
    public final byte a;
    public final tr3 b;

    public pr3(tr3 tr3Var, byte b) {
        this.a = b;
        this.b = tr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tr3 tr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    tr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = tr3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, bgc.h(tr3Var.currentAccount).n);
                                a87 a87Var = new a87(tr3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(a87Var);
                                if (intValue == 0) {
                                    arrayList.add(a87Var);
                                } else {
                                    arrayList2.add(a87Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                tr3Var.getFileLoader().m(arrayList);
                tr3Var.getFileLoader().m(arrayList2);
                gl.d3(new kw2(tr3Var, arrayList, arrayList2, (byte) 13));
                return;
            case 1:
                tr3Var.getNotificationCenter().a(tr3Var, 144);
                tr3Var.getNotificationCenter().a(tr3Var, 143);
                tr3Var.getNotificationCenter().a(tr3Var, 142);
                tr3Var.getNotificationCenter().a(tr3Var, 141);
                tr3Var.getNotificationCenter().a(tr3Var, 136);
                tr3Var.getNotificationCenter().a(tr3Var, 137);
                tr3Var.s(false);
                return;
            default:
                try {
                    tr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
        }
    }
}
