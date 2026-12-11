package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class jw6 implements Runnable {
    public final rx6 a;
    public final long b;
    public final byte c;
    public final double d;

    public jw6(rx6 rx6Var, long j, int i, double d) {
        this.a = rx6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        rx6 rx6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = rx6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
