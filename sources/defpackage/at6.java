package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class at6 implements Runnable {
    public final iu6 a;
    public final long b;
    public final byte c;
    public final double d;

    public at6(iu6 iu6Var, long j, int i, double d) {
        this.a = iu6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        iu6 iu6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = iu6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
