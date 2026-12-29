package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class py6 implements Runnable {
    public final zz6 a;
    public final long b;
    public final byte c;
    public final double d;

    public py6(zz6 zz6Var, long j, int i, double d) {
        this.a = zz6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        zz6 zz6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
