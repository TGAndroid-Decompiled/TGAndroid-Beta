package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class s63 extends ContentObserver {
    public final byte a;
    public final Object b;

    public s63(blb blbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = blbVar;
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
                blb blbVar = (blb) this.b;
                if (blbVar.b && (cursor = blbVar.c) != null && !cursor.isClosed()) {
                    blbVar.a = blbVar.c.requery();
                    return;
                }
                return;
            case 1:
                ol.d3(new ul4(this, (byte) 13));
                return;
            default:
                zgd zgdVar = (zgd) this.b;
                synchronized (zgdVar.d) {
                    zgdVar.e = null;
                }
                ((zgd) this.b).b();
                return;
        }
    }

    public s63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
