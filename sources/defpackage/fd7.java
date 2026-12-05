package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class fd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fd7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        ak7 ak7Var = (ak7) this.b;
        String str = (String) this.c;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                sQLitePreparedStatement = ak7Var.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                sQLitePreparedStatement.bindString(1, str);
                sQLitePreparedStatement.step();
                sQLitePreparedStatement.dispose();
            } catch (Exception e) {
                ak7Var.p(e, true);
                if (sQLitePreparedStatement != null) {
                    sQLitePreparedStatement.dispose();
                }
            }
        } catch (Throwable th) {
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd7.run():void");
    }
}
