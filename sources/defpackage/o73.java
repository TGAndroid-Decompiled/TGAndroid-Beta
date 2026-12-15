package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class o73 extends ContentObserver {
    public final byte a;
    public final Object b;

    public o73(hpb hpbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = hpbVar;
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
                hpb hpbVar = (hpb) this.b;
                if (hpbVar.b && (cursor = hpbVar.c) != null && !cursor.isClosed()) {
                    hpbVar.a = hpbVar.c.requery();
                    return;
                }
                return;
            case 1:
                bm.f3(new kl4(this, (byte) 14));
                return;
            default:
                ild ildVar = (ild) this.b;
                synchronized (ildVar.d) {
                    ildVar.e = null;
                }
                ((ild) this.b).b();
                return;
        }
    }

    public o73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
