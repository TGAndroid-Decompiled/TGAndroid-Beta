package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ht3 implements Runnable {
    public final byte a;
    public final lt3 b;

    public ht3(lt3 lt3Var, byte b) {
        this.a = b;
        this.b = lt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lt3 lt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    lt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = lt3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, glc.h(lt3Var.currentAccount).n);
                                bb7 bb7Var = new bb7(lt3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(bb7Var);
                                if (intValue == 0) {
                                    arrayList.add(bb7Var);
                                } else {
                                    arrayList2.add(bb7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                lt3Var.getFileLoader().m(arrayList);
                lt3Var.getFileLoader().m(arrayList2);
                bm.f3(new g33(lt3Var, arrayList, arrayList2, (byte) 11));
                return;
            case 1:
                lt3Var.getNotificationCenter().a(lt3Var, 146);
                lt3Var.getNotificationCenter().a(lt3Var, 145);
                lt3Var.getNotificationCenter().a(lt3Var, 144);
                lt3Var.getNotificationCenter().a(lt3Var, 143);
                lt3Var.getNotificationCenter().a(lt3Var, 138);
                lt3Var.getNotificationCenter().a(lt3Var, 139);
                lt3Var.s(false);
                return;
            default:
                try {
                    lt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }
}
