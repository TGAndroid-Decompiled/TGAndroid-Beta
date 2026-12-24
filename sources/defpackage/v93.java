package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class v93 extends ContentObserver {
    public final byte a;
    public final Object b;

    public v93(pzb pzbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = pzbVar;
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
                pzb pzbVar = (pzb) this.b;
                if (pzbVar.b && (cursor = pzbVar.c) != null && !cursor.isClosed()) {
                    pzbVar.a = pzbVar.c.requery();
                    return;
                }
                return;
            case 1:
                cn.g3(new dp4(this, (byte) 20));
                return;
            default:
                nyd nydVar = (nyd) this.b;
                synchronized (nydVar.d) {
                    nydVar.e = null;
                }
                ((nyd) this.b).b();
                return;
        }
    }

    public v93(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
