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
                whb whbVar = vn2Var.n;
                if (whbVar != null) {
                    if (whbVar.k0 != i3 || whbVar.l0 != i2 || whbVar.Q != i) {
                        whbVar.k0 = i3;
                        whbVar.l0 = i2;
                        whbVar.Q = i;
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
                wl7 wl7Var = (wl7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = wl7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        wl7Var.p(e, true);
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
                gr9 gr9Var = (gr9) obj;
                View J4 = gr9Var.J4(i3);
                if (J4 instanceof xvb) {
                    gr9Var.w3.a0(i2, i, (xvb) J4);
                    return;
                }
                return;
            default:
                ((wq9) obj).b.F4(i3, i2, i);
                return;
        }
    }
}
