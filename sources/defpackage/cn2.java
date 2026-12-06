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
                ufb ufbVar = en2Var.n;
                if (ufbVar != null) {
                    if (ufbVar.k0 != i3 || ufbVar.l0 != i2 || ufbVar.Q != i) {
                        ufbVar.k0 = i3;
                        ufbVar.l0 = i2;
                        ufbVar.Q = i;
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
                gk7 gk7Var = (gk7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = gk7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        gk7Var.p(e, true);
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
                op9 op9Var = (op9) obj;
                View J4 = op9Var.J4(i3);
                if (J4 instanceof stb) {
                    op9Var.w3.a0(i2, i, (stb) J4);
                    return;
                }
                return;
            default:
                ((ep9) obj).b.F4(i3, i2, i);
                return;
        }
    }
}
