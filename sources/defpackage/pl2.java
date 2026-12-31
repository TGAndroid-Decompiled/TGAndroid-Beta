package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class pl2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public pl2(Object obj, int i, int i2, int i3, byte b) {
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
                ql2 ql2Var = (ql2) ((bx) obj).b;
                bbb bbbVar = ql2Var.n;
                if (bbbVar != null) {
                    if (bbbVar.k0 != i3 || bbbVar.l0 != i2 || bbbVar.Q != i) {
                        bbbVar.k0 = i3;
                        bbbVar.l0 = i2;
                        bbbVar.Q = i;
                        TextureView textureView = ql2Var.e;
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
                wi7 wi7Var = (wi7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = wi7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        wi7Var.p(e, true);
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
                om9 om9Var = (om9) obj;
                View L4 = om9Var.L4(i3);
                if (L4 instanceof zse) {
                    om9Var.y3.a0(i2, i, (zse) L4);
                    return;
                }
                return;
            default:
                ((em9) obj).b.H4(i3, i2, i);
                return;
        }
    }
}
