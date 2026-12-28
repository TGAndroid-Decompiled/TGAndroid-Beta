package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class bn2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public bn2(Object obj, int i, int i2, int i3, byte b) {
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
                dn2 dn2Var = (dn2) ((cn2) obj).b;
                kgb kgbVar = dn2Var.n;
                if (kgbVar != null) {
                    if (kgbVar.k0 != i3 || kgbVar.l0 != i2 || kgbVar.Q != i) {
                        kgbVar.k0 = i3;
                        kgbVar.l0 = i2;
                        kgbVar.Q = i;
                        TextureView textureView = dn2Var.e;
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
                xl7 xl7Var = (xl7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = xl7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        xl7Var.p(e, true);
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
                mq9 mq9Var = (mq9) obj;
                View L4 = mq9Var.L4(i3);
                if (L4 instanceof bhe) {
                    mq9Var.y3.a0(i2, i, (bhe) L4);
                    return;
                }
                return;
            default:
                ((cq9) obj).b.H4(i3, i2, i);
                return;
        }
    }
}
