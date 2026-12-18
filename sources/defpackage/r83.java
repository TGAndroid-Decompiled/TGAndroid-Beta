package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class r83 extends ContentObserver {
    public final byte a;
    public final Object b;

    public r83(mxb mxbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = mxbVar;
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
                mxb mxbVar = (mxb) this.b;
                if (mxbVar.b && (cursor = mxbVar.c) != null && !cursor.isClosed()) {
                    mxbVar.a = mxbVar.c.requery();
                    return;
                }
                return;
            case 1:
                cm.f3(new cp4(this, (byte) 15));
                return;
            default:
                zvd zvdVar = (zvd) this.b;
                synchronized (zvdVar.d) {
                    zvdVar.e = null;
                }
                ((zvd) this.b).b();
                return;
        }
    }

    public r83(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
