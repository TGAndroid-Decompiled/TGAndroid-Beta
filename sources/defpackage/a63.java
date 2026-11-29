package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class a63 extends ContentObserver {
    public final byte a;
    public final Object b;

    public a63(gib gibVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = gibVar;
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
                gib gibVar = (gib) this.b;
                if (gibVar.b && (cursor = gibVar.c) != null && !cursor.isClosed()) {
                    gibVar.a = gibVar.c.requery();
                    return;
                }
                return;
            case 1:
                hm.c3(new qi4(this, (byte) 14));
                return;
            default:
                rdd rddVar = (rdd) this.b;
                synchronized (rddVar.d) {
                    rddVar.e = null;
                }
                ((rdd) this.b).b();
                return;
        }
    }

    public a63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
