package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class cx3 implements Runnable {
    public final byte a;
    public final gx3 b;

    public cx3(gx3 gx3Var, byte b) {
        this.a = b;
        this.b = gx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gx3 gx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    gx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = gx3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, yuc.h(gx3Var.currentAccount).n);
                                qh7 qh7Var = new qh7(gx3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(qh7Var);
                                if (intValue == 0) {
                                    arrayList.add(qh7Var);
                                } else {
                                    arrayList2.add(qh7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                gx3Var.getFileLoader().m(arrayList);
                gx3Var.getFileLoader().m(arrayList2);
                cn.g3(new v33(gx3Var, arrayList, arrayList2, (byte) 12));
                return;
            case 1:
                gx3Var.getNotificationCenter().a(gx3Var, 146);
                gx3Var.getNotificationCenter().a(gx3Var, 145);
                gx3Var.getNotificationCenter().a(gx3Var, 144);
                gx3Var.getNotificationCenter().a(gx3Var, 143);
                gx3Var.getNotificationCenter().a(gx3Var, 138);
                gx3Var.getNotificationCenter().a(gx3Var, 139);
                gx3Var.s(false);
                return;
            default:
                try {
                    gx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
