package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class c73 extends ContentObserver {
    public final byte a;
    public final Object b;

    public c73(tnb tnbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = tnbVar;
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
                tnb tnbVar = (tnb) this.b;
                if (tnbVar.b && (cursor = tnbVar.c) != null && !cursor.isClosed()) {
                    tnbVar.a = tnbVar.c.requery();
                    return;
                }
                return;
            case 1:
                bm.f3(new ok4(this, (byte) 16));
                return;
            default:
                njd njdVar = (njd) this.b;
                synchronized (njdVar.d) {
                    njdVar.e = null;
                }
                ((njd) this.b).b();
                return;
        }
    }

    public c73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
