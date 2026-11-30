package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class c53 extends ContentObserver {
    public final byte a = 1;
    public final Object b;

    public c53(whb whbVar) {
        super(new Handler());
        this.b = whbVar;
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
                whb whbVar = (whb) this.b;
                if (whbVar.b && (cursor = whbVar.c) != null && !cursor.isClosed()) {
                    whbVar.a = whbVar.c.requery();
                    return;
                }
                return;
            default:
                fdd fddVar = (fdd) this.b;
                synchronized (fddVar.d) {
                    fddVar.e = null;
                }
                ((fdd) this.b).b();
                return;
        }
    }

    public c53(fdd fddVar) {
        super(null);
        this.b = fddVar;
    }
}
