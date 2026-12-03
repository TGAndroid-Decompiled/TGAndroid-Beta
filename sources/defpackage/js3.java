package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class js3 implements Runnable {
    public final byte a;
    public final ns3 b;

    public js3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ns3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ns3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, ygc.h(ns3Var.currentAccount).n);
                                u87 u87Var = new u87(ns3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(u87Var);
                                if (intValue == 0) {
                                    arrayList.add(u87Var);
                                } else {
                                    arrayList2.add(u87Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                ns3Var.getFileLoader().m(arrayList);
                ns3Var.getFileLoader().m(arrayList2);
                pl.e3(new ex2(ns3Var, arrayList, arrayList2, (byte) 13));
                return;
            case 1:
                ns3Var.getNotificationCenter().a(ns3Var, 144);
                ns3Var.getNotificationCenter().a(ns3Var, 143);
                ns3Var.getNotificationCenter().a(ns3Var, 142);
                ns3Var.getNotificationCenter().a(ns3Var, 141);
                ns3Var.getNotificationCenter().a(ns3Var, 136);
                ns3Var.getNotificationCenter().a(ns3Var, 137);
                ns3Var.s(false);
                return;
            default:
                try {
                    ns3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
