package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class tn2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public tn2(Object obj, int i, int i2, int i3, byte b) {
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
                vn2 vn2Var = (vn2) ((un2) obj).b;
                dib dibVar = vn2Var.n;
                if (dibVar != null) {
                    if (dibVar.k0 != i3 || dibVar.l0 != i2 || dibVar.Q != i) {
                        dibVar.k0 = i3;
                        dibVar.l0 = i2;
                        dibVar.Q = i;
                        TextureView textureView = vn2Var.e;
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
                zl7 zl7Var = (zl7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = zl7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        zl7Var.p(e, true);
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
                jr9 jr9Var = (jr9) obj;
                View J4 = jr9Var.J4(i3);
                if (J4 instanceof ewb) {
                    jr9Var.w3.a0(i2, i, (ewb) J4);
                    return;
                }
                return;
            default:
                ((zq9) obj).b.F4(i3, i2, i);
                return;
        }
    }
}
