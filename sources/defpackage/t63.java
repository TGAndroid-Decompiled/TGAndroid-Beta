package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class t63 extends ContentObserver {
    public final byte a;
    public final Object b;

    public t63(clb clbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = clbVar;
    }

    @Override
    public final boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                clb clbVar = (clb) this.b;
                if (clbVar.b && (cursor = clbVar.c) != null && !cursor.isClosed()) {
                    clbVar.a = clbVar.c.requery();
                    return;
                }
                return;
            case 1:
                pl.e3(new vl4(this, (byte) 13));
                return;
            default:
                zgd zgdVar = (zgd) this.b;
                synchronized (zgdVar.d) {
                    zgdVar.e = null;
                }
                ((zgd) this.b).b();
                return;
        }
    }

    public t63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
