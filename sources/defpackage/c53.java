package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class c53 extends ContentObserver {
    public final byte a;
    public final Object b;

    public c53(hib hibVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = hibVar;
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
                hib hibVar = (hib) this.b;
                if (hibVar.b && (cursor = hibVar.c) != null && !cursor.isClosed()) {
                    hibVar.a = hibVar.c.requery();
                    return;
                }
                return;
            case 1:
                pm.h3(new lj4(this, (byte) 18));
                return;
            default:
                kjg kjgVar = (kjg) this.b;
                synchronized (kjgVar.d) {
                    kjgVar.e = null;
                }
                ((kjg) this.b).b();
                return;
        }
    }

    public c53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
