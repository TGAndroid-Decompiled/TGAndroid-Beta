package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class a73 extends ContentObserver {
    public final byte a;
    public final Object b;

    public a73(pnb pnbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = pnbVar;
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
                pnb pnbVar = (pnb) this.b;
                if (pnbVar.b && (cursor = pnbVar.c) != null && !cursor.isClosed()) {
                    pnbVar.a = pnbVar.c.requery();
                    return;
                }
                return;
            case 1:
                am.f3(new wk4(this, (byte) 14));
                return;
            default:
                fjd fjdVar = (fjd) this.b;
                synchronized (fjdVar.d) {
                    fjdVar.e = null;
                }
                ((fjd) this.b).b();
                return;
        }
    }

    public a73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
