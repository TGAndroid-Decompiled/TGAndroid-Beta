package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
public final class hs3 implements Runnable {
    public final byte a;
    public final ls3 b;

    public hs3(ls3 ls3Var, byte b) {
        this.a = b;
        this.b = ls3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ls3 ls3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ls3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ls3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                kvd.b(TLdeserialize, byteBufferValue, zhf.h(ls3Var.currentAccount).n);
                                z77 z77Var = new z77(ls3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(z77Var);
                                if (intValue == 0) {
                                    arrayList.add(z77Var);
                                } else {
                                    arrayList2.add(z77Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                ls3Var.getFileLoader().m(arrayList);
                ls3Var.getFileLoader().m(arrayList2);
                pm.h3(new ov2(ls3Var, arrayList, arrayList2, (byte) 13));
                return;
            case 1:
                ls3Var.getNotificationCenter().a(ls3Var, 146);
                ls3Var.getNotificationCenter().a(ls3Var, 145);
                ls3Var.getNotificationCenter().a(ls3Var, 144);
                ls3Var.getNotificationCenter().a(ls3Var, 143);
                ls3Var.getNotificationCenter().a(ls3Var, 138);
                ls3Var.getNotificationCenter().a(ls3Var, 139);
                ls3Var.s(false);
                return;
            default:
                try {
                    ls3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
