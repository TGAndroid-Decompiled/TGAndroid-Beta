package defpackage;

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
public final class bv6 implements Runnable {
    public final byte a;
    public final cw6 b;
    public final String c;
    public final boolean d;

    public bv6(cw6 cw6Var, String str, boolean z, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = str;
        this.d = z;
    }

    @Override
    public final void run() {
        dpd dpdVar;
        int i = 0;
        switch (this.a) {
            case 0:
                cw6 cw6Var = this.b;
                String str = this.c;
                SQLiteCursor sQLiteCursor = null;
                r5 = null;
                r5 = null;
                dpd dpdVar2 = null;
                try {
                    SQLiteCursor queryFinalized = cw6Var.getMessagesStorage().b.queryFinalized("SELECT data, date FROM stickers_dice WHERE emoji = ?", str);
                    try {
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                dpdVar2 = dpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                            }
                            i = queryFinalized.intValue(1);
                        }
                        queryFinalized.dispose();
                        dpdVar = dpdVar2;
                    } catch (Throwable th) {
                        th = th;
                        dpdVar = dpdVar2;
                        sQLiteCursor = queryFinalized;
                        try {
                            qe4.g(th, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            cw6Var.v1(str, this.d, dpdVar, true, i);
                            return;
                        } catch (Throwable th2) {
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dpdVar = null;
                }
                cw6Var.v1(str, this.d, dpdVar, true, i);
                return;
            default:
                this.b.f1(this.c, this.d, false);
                return;
        }
    }
}
