package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class o73 extends ContentObserver {
    public final byte a;
    public final Object b;

    public o73(npb npbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = npbVar;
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
                npb npbVar = (npb) this.b;
                if (npbVar.b && (cursor = npbVar.c) != null && !cursor.isClosed()) {
                    npbVar.a = npbVar.c.requery();
                    return;
                }
                return;
            case 1:
                bm.f3(new ll4(this, (byte) 15));
                return;
            default:
                mld mldVar = (mld) this.b;
                synchronized (mldVar.d) {
                    mldVar.e = null;
                }
                ((mld) this.b).b();
                return;
        }
    }

    public o73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
