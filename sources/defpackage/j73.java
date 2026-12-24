package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class j73 extends ContentObserver {
    public final byte a;
    public final Object b;

    public j73(trb trbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = trbVar;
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
                trb trbVar = (trb) this.b;
                if (trbVar.b && (cursor = trbVar.c) != null && !cursor.isClosed()) {
                    trbVar.a = trbVar.c.requery();
                    return;
                }
                return;
            case 1:
                bm.g3(new mn4(this, (byte) 14));
                return;
            default:
                uod uodVar = (uod) this.b;
                synchronized (uodVar.d) {
                    uodVar.e = null;
                }
                ((uod) this.b).b();
                return;
        }
    }

    public j73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
