package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class gu6 implements Runnable {
    public final ov6 a;
    public final long b;
    public final byte c;
    public final double d;

    public gu6(ov6 ov6Var, long j, int i, double d) {
        this.a = ov6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        ov6 ov6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = ov6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
