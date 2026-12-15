package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class o73 extends ContentObserver {
    public final byte a;
    public final Object b;

    public o73(apb apbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = apbVar;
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
                apb apbVar = (apb) this.b;
                if (apbVar.b && (cursor = apbVar.c) != null && !cursor.isClosed()) {
                    apbVar.a = apbVar.c.requery();
                    return;
                }
                return;
            case 1:
                bm.f3(new il4(this, (byte) 14));
                return;
            default:
                zkd zkdVar = (zkd) this.b;
                synchronized (zkdVar.d) {
                    zkdVar.e = null;
                }
                ((zkd) this.b).b();
                return;
        }
    }

    public o73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
