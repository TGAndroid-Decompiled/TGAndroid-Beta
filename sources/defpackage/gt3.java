package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class gt3 implements Runnable {
    public final byte a;
    public final kt3 b;

    public gt3(kt3 kt3Var, byte b) {
        this.a = b;
        this.b = kt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kt3 kt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    kt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = kt3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, dlc.h(kt3Var.currentAccount).n);
                                ab7 ab7Var = new ab7(kt3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(ab7Var);
                                if (intValue == 0) {
                                    arrayList.add(ab7Var);
                                } else {
                                    arrayList2.add(ab7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                kt3Var.getFileLoader().m(arrayList);
                kt3Var.getFileLoader().m(arrayList2);
                bm.f3(new g33(kt3Var, arrayList, arrayList2, (byte) 11));
                return;
            case 1:
                kt3Var.getNotificationCenter().a(kt3Var, 146);
                kt3Var.getNotificationCenter().a(kt3Var, 145);
                kt3Var.getNotificationCenter().a(kt3Var, 144);
                kt3Var.getNotificationCenter().a(kt3Var, 143);
                kt3Var.getNotificationCenter().a(kt3Var, 138);
                kt3Var.getNotificationCenter().a(kt3Var, 139);
                kt3Var.s(false);
                return;
            default:
                try {
                    kt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
