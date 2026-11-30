package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class gs6 implements Runnable {
    public final ot6 a;
    public final long b;
    public final byte c;
    public final double d;

    public gs6(ot6 ot6Var, long j, int i, double d) {
        this.a = ot6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        ot6 ot6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = ot6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
