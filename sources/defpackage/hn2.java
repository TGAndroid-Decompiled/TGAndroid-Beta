package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class hn2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public hn2(Object obj, int i, int i2, int i3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                jn2 jn2Var = (jn2) ((in2) obj).b;
                pgb pgbVar = jn2Var.n;
                if (pgbVar != null) {
                    if (pgbVar.k0 != i3 || pgbVar.l0 != i2 || pgbVar.Q != i) {
                        pgbVar.k0 = i3;
                        pgbVar.l0 = i2;
                        pgbVar.Q = i;
                        TextureView textureView = jn2Var.e;
                        if (textureView != null) {
                            textureView.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ml7 ml7Var = (ml7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = ml7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        ml7Var.p(e, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 2:
                jq9 jq9Var = (jq9) obj;
                View J4 = jq9Var.J4(i3);
                if (J4 instanceof oub) {
                    jq9Var.w3.a0(i2, i, (oub) J4);
                    return;
                }
                return;
            default:
                ((zp9) obj).b.F4(i3, i2, i);
                return;
        }
    }
}
