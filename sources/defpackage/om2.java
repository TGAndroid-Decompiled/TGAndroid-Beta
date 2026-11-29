package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class om2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public om2(Object obj, int i, int i2, int i3, byte b) {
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
                qm2 qm2Var = (qm2) ((pm2) obj).b;
                zab zabVar = qm2Var.n;
                if (zabVar != null) {
                    if (zabVar.k0 != i3 || zabVar.l0 != i2 || zabVar.Q != i) {
                        zabVar.k0 = i3;
                        zabVar.l0 = i2;
                        zabVar.Q = i;
                        TextureView textureView = qm2Var.e;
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
                nh7 nh7Var = (nh7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = nh7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        nh7Var.p(e, true);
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
                hl9 hl9Var = (hl9) obj;
                View E4 = hl9Var.E4(i3);
                if (E4 instanceof bpb) {
                    hl9Var.v3.a0(i2, i, (bpb) E4);
                    return;
                }
                return;
            default:
                ((xk9) obj).b.A4(i3, i2, i);
                return;
        }
    }
}
