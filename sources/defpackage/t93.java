package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class t93 extends ContentObserver {
    public final byte a;
    public final Object b;

    public t93(iyb iybVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = iybVar;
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
                iyb iybVar = (iyb) this.b;
                if (iybVar.b && (cursor = iybVar.c) != null && !cursor.isClosed()) {
                    iybVar.a = iybVar.c.requery();
                    return;
                }
                return;
            case 1:
                cn.g3(new yo4(this, (byte) 21));
                return;
            default:
                exd exdVar = (exd) this.b;
                synchronized (exdVar.d) {
                    exdVar.e = null;
                }
                ((exd) this.b).b();
                return;
        }
    }

    public t93(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
