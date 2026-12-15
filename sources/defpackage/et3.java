package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class et3 implements Runnable {
    public final byte a;
    public final it3 b;

    public et3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    it3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = it3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, wkc.h(it3Var.currentAccount).n);
                                xa7 xa7Var = new xa7(it3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(xa7Var);
                                if (intValue == 0) {
                                    arrayList.add(xa7Var);
                                } else {
                                    arrayList2.add(xa7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                it3Var.getFileLoader().m(arrayList);
                it3Var.getFileLoader().m(arrayList2);
                bm.f3(new g33(it3Var, arrayList, arrayList2, (byte) 11));
                return;
            case 1:
                it3Var.getNotificationCenter().a(it3Var, 146);
                it3Var.getNotificationCenter().a(it3Var, 145);
                it3Var.getNotificationCenter().a(it3Var, 144);
                it3Var.getNotificationCenter().a(it3Var, 143);
                it3Var.getNotificationCenter().a(it3Var, 138);
                it3Var.getNotificationCenter().a(it3Var, 139);
                it3Var.s(false);
                return;
            default:
                try {
                    it3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
