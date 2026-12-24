package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class rn2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public rn2(Object obj, int i, int i2, int i3, byte b) {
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
                tn2 tn2Var = (tn2) ((sn2) obj).b;
                hkb hkbVar = tn2Var.n;
                if (hkbVar != null) {
                    if (hkbVar.k0 != i3 || hkbVar.l0 != i2 || hkbVar.Q != i) {
                        hkbVar.k0 = i3;
                        hkbVar.l0 = i2;
                        hkbVar.Q = i;
                        TextureView textureView = tn2Var.e;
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
                en7 en7Var = (en7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = en7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        en7Var.p(e, true);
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
                ht9 ht9Var = (ht9) obj;
                View K4 = ht9Var.K4(i3);
                if (K4 instanceof pyb) {
                    ht9Var.v3.a0(i2, i, (pyb) K4);
                    return;
                }
                return;
            default:
                ((xs9) obj).b.G4(i3, i2, i);
                return;
        }
    }
}
