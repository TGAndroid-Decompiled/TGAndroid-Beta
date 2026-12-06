package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class qv6 implements Runnable {
    public final yw6 a;
    public final long b;
    public final byte c;
    public final double d;

    public qv6(yw6 yw6Var, long j, int i, double d) {
        this.a = yw6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        yw6 yw6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = yw6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
