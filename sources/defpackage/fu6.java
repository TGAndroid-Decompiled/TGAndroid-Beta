package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class fu6 implements Runnable {
    public final nv6 a;
    public final long b;
    public final byte c;
    public final double d;

    public fu6(nv6 nv6Var, long j, int i, double d) {
        this.a = nv6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        nv6 nv6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = nv6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
