package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class km2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public km2(Object obj, int i, int i2, int i3, byte b) {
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
                mm2 mm2Var = (mm2) ((lm2) obj).b;
                cdb cdbVar = mm2Var.n;
                if (cdbVar != null) {
                    if (cdbVar.k0 != i3 || cdbVar.l0 != i2 || cdbVar.Q != i) {
                        cdbVar.k0 = i3;
                        cdbVar.l0 = i2;
                        cdbVar.Q = i;
                        TextureView textureView = mm2Var.e;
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
                vi7 vi7Var = (vi7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = vi7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        vi7Var.p(e, true);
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
                hn9 hn9Var = (hn9) obj;
                View I4 = hn9Var.I4(i3);
                if (I4 instanceof drb) {
                    hn9Var.v3.a0(i2, i, (drb) I4);
                    return;
                }
                return;
            default:
                ((xm9) obj).b.E4(i3, i2, i);
                return;
        }
    }
}
