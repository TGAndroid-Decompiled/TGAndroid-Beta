package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class s63 extends ContentObserver {
    public final byte a;
    public final Object b;

    public s63(pmb pmbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = pmbVar;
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
                pmb pmbVar = (pmb) this.b;
                if (pmbVar.b && (cursor = pmbVar.c) != null && !cursor.isClosed()) {
                    pmbVar.a = pmbVar.c.requery();
                    return;
                }
                return;
            case 1:
                pl.e3(new qk4(this, (byte) 14));
                return;
            default:
                oid oidVar = (oid) this.b;
                synchronized (oidVar.d) {
                    oidVar.e = null;
                }
                ((oid) this.b).b();
                return;
        }
    }

    public s63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
