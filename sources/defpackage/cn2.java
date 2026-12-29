package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class cn2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public cn2(Object obj, int i, int i2, int i3, byte b) {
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
                en2 en2Var = (en2) ((dn2) obj).b;
                fib fibVar = en2Var.n;
                if (fibVar != null) {
                    if (fibVar.k0 != i3 || fibVar.l0 != i2 || fibVar.Q != i) {
                        fibVar.k0 = i3;
                        fibVar.l0 = i2;
                        fibVar.Q = i;
                        TextureView textureView = en2Var.e;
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
                cn7 cn7Var = (cn7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = cn7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        cn7Var.p(e, true);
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
                fs9 fs9Var = (fs9) obj;
                View L4 = fs9Var.L4(i3);
                if (L4 instanceof xje) {
                    fs9Var.y3.a0(i2, i, (xje) L4);
                    return;
                }
                return;
            default:
                ((vr9) obj).b.H4(i3, i2, i);
                return;
        }
    }
}
