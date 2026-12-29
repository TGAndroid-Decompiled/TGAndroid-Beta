package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class r63 extends ContentObserver {
    public final byte a;
    public final Object b;

    public r63(spb spbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = spbVar;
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
                spb spbVar = (spb) this.b;
                if (spbVar.b && (cursor = spbVar.c) != null && !cursor.isClosed()) {
                    spbVar.a = spbVar.c.requery();
                    return;
                }
                return;
            case 1:
                nm.h3(new al4(this, (byte) 21));
                return;
            default:
                vbg vbgVar = (vbg) this.b;
                synchronized (vbgVar.d) {
                    vbgVar.e = null;
                }
                ((vbg) this.b).b();
                return;
        }
    }

    public r63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
