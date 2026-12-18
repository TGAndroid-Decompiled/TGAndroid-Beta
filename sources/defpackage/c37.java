package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class c37 implements Runnable {
    public final l47 a;
    public final long b;
    public final byte c;
    public final double d;

    public c37(l47 l47Var, long j, int i, double d) {
        this.a = l47Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        l47 l47Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = l47Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
