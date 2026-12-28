package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class q63 extends ContentObserver {
    public final byte a;
    public final Object b;

    public q63(knb knbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = knbVar;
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
                knb knbVar = (knb) this.b;
                if (knbVar.b && (cursor = knbVar.c) != null && !cursor.isClosed()) {
                    knbVar.a = knbVar.c.requery();
                    return;
                }
                return;
            case 1:
                nm.h3(new zk4(this, (byte) 21));
                return;
            default:
                b8g b8gVar = (b8g) this.b;
                synchronized (b8gVar.d) {
                    b8gVar.e = null;
                }
                ((b8g) this.b).b();
                return;
        }
    }

    public q63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
