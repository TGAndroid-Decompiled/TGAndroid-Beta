package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class m93 extends ContentObserver {
    public final byte a;
    public final Object b;

    public m93(izb izbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = izbVar;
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
                izb izbVar = (izb) this.b;
                if (izbVar.b && (cursor = izbVar.c) != null && !cursor.isClosed()) {
                    izbVar.a = izbVar.c.requery();
                    return;
                }
                return;
            case 1:
                an.h3(new bp4(this, (byte) 19));
                return;
            default:
                uhf uhfVar = (uhf) this.b;
                synchronized (uhfVar.d) {
                    uhfVar.e = null;
                }
                ((uhf) this.b).b();
                return;
        }
    }

    public m93(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
