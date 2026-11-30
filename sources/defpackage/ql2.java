package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class ql2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public ql2(Object obj, int i, int i2, int i3, byte b) {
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
                sl2 sl2Var = (sl2) ((rl2) obj).b;
                rab rabVar = sl2Var.n;
                if (rabVar != null) {
                    if (rabVar.k0 != i3 || rabVar.l0 != i2 || rabVar.Q != i) {
                        rabVar.k0 = i3;
                        rabVar.l0 = i2;
                        rabVar.Q = i;
                        TextureView textureView = sl2Var.e;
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
                rg7 rg7Var = (rg7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = rg7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        rg7Var.p(e, true);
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
                xk9 xk9Var = (xk9) obj;
                View F4 = xk9Var.F4(i3);
                if (F4 instanceof pob) {
                    xk9Var.v3.a0(i2, i, (pob) F4);
                    return;
                }
                return;
            default:
                ((nk9) obj).b.B4(i3, i2, i);
                return;
        }
    }
}
