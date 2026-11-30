package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class uq3 implements Runnable {
    public final byte a;
    public final yq3 b;

    public uq3(yq3 yq3Var, byte b) {
        this.a = b;
        this.b = yq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yq3 yq3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    yq3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = yq3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, wec.h(yq3Var.currentAccount).n);
                                a77 a77Var = new a77(yq3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(a77Var);
                                if (intValue == 0) {
                                    arrayList.add(a77Var);
                                } else {
                                    arrayList2.add(a77Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                yq3Var.getFileLoader().m(arrayList);
                yq3Var.getFileLoader().m(arrayList2);
                hl.d3(new nv2(yq3Var, arrayList, arrayList2, (byte) 14));
                return;
            case 1:
                yq3Var.getNotificationCenter().a(yq3Var, 144);
                yq3Var.getNotificationCenter().a(yq3Var, 143);
                yq3Var.getNotificationCenter().a(yq3Var, 142);
                yq3Var.getNotificationCenter().a(yq3Var, 141);
                yq3Var.getNotificationCenter().a(yq3Var, 136);
                yq3Var.getNotificationCenter().a(yq3Var, 137);
                yq3Var.s(false);
                return;
            default:
                try {
                    yq3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }
}
