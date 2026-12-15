package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class o73 extends ContentObserver {
    public final byte a;
    public final Object b;

    public o73(lpb lpbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = lpbVar;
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
                lpb lpbVar = (lpb) this.b;
                if (lpbVar.b && (cursor = lpbVar.c) != null && !cursor.isClosed()) {
                    lpbVar.a = lpbVar.c.requery();
                    return;
                }
                return;
            case 1:
                bm.f3(new ll4(this, (byte) 14));
                return;
            default:
                kld kldVar = (kld) this.b;
                synchronized (kldVar.d) {
                    kldVar.e = null;
                }
                ((kld) this.b).b();
                return;
        }
    }

    public o73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
