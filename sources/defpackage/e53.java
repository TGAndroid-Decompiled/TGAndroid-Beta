package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class e53 extends ContentObserver {
    public final byte a;
    public final Object b;

    public e53(djb djbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = djbVar;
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
                djb djbVar = (djb) this.b;
                if (djbVar.b && (cursor = djbVar.c) != null && !cursor.isClosed()) {
                    djbVar.a = djbVar.c.requery();
                    return;
                }
                return;
            case 1:
                hl.d3(new qm4(this, (byte) 11));
                return;
            default:
                xed xedVar = (xed) this.b;
                synchronized (xedVar.d) {
                    xedVar.e = null;
                }
                ((xed) this.b).b();
                return;
        }
    }

    public e53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
