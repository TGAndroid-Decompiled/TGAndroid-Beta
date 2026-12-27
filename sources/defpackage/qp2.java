package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class qp2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public qp2(Object obj, int i, int i2, int i3, byte b) {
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
                sp2 sp2Var = (sp2) ((rp2) obj).b;
                urb urbVar = sp2Var.n;
                if (urbVar != null) {
                    if (urbVar.k0 != i3 || urbVar.l0 != i2 || urbVar.Q != i) {
                        urbVar.k0 = i3;
                        urbVar.l0 = i2;
                        urbVar.Q = i;
                        TextureView textureView = sp2Var.e;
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
                at7 at7Var = (at7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = at7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        at7Var.p(e, true);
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
                uz9 uz9Var = (uz9) obj;
                View L4 = uz9Var.L4(i3);
                if (L4 instanceof ppd) {
                    uz9Var.y3.a0(i2, i, (ppd) L4);
                    return;
                }
                return;
            default:
                ((kz9) obj).b.H4(i3, i2, i);
                return;
        }
    }
}
