package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class og7 implements Runnable {
    public final byte a;
    public final uh7 b;
    public final ArrayList c;
    public final ArrayList d;

    public og7(uh7 uh7Var, ArrayList arrayList, ArrayList arrayList2, byte b) {
        this.a = b;
        this.b = uh7Var;
        this.c = arrayList;
        this.d = arrayList2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.c;
        uh7 uh7Var = this.b;
        switch (b) {
            case 0:
                if (!arrayList2.isEmpty()) {
                    uh7Var.getMessagesController().j4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    uh7Var.getMessagesController().c4(arrayList, true);
                    return;
                }
                return;
            default:
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = uh7Var.b.executeFast("UPDATE dialogs SET pinned = ? WHERE did = ?");
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, ((Integer) arrayList.get(i)).intValue());
                            sQLitePreparedStatement.bindLong(2, ((Long) arrayList2.get(i)).longValue());
                            sQLitePreparedStatement.step();
                        }
                        sQLitePreparedStatement.dispose();
                        return;
                    } catch (Exception e) {
                        uh7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
        }
    }
}
