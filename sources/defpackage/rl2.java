package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class rl2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public rl2(Object obj, int i, int i2, int i3, byte b) {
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
                tl2 tl2Var = (tl2) ((sl2) obj).b;
                zbb zbbVar = tl2Var.n;
                if (zbbVar != null) {
                    if (zbbVar.k0 != i3 || zbbVar.l0 != i2 || zbbVar.Q != i) {
                        zbbVar.k0 = i3;
                        zbbVar.l0 = i2;
                        zbbVar.Q = i;
                        TextureView textureView = tl2Var.e;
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
                uh7 uh7Var = (uh7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = uh7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        uh7Var.p(e, true);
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
                em9 em9Var = (em9) obj;
                View F4 = em9Var.F4(i3);
                if (F4 instanceof xpb) {
                    em9Var.v3.a0(i2, i, (xpb) F4);
                    return;
                }
                return;
            default:
                ((ul9) obj).b.B4(i3, i2, i);
                return;
        }
    }
}
