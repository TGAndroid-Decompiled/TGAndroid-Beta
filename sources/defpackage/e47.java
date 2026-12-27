package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class e47 implements Runnable {
    public final q57 a;
    public final long b;
    public final byte c;
    public final double d;

    public e47(q57 q57Var, long j, int i, double d) {
        this.a = q57Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        q57 q57Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = q57Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
