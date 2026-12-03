package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class sv6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final byte c;
    public final Object d;

    public sv6(n1a n1aVar, int i, boolean z) {
        this.a = (byte) 2;
        this.d = n1aVar;
        this.c = i;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        boolean z = this.b;
        byte b2 = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                gw6 gw6Var = (gw6) obj;
                if (z) {
                    i = 2;
                } else {
                    i = 3;
                    if (b2 != 0) {
                        if (b2 == 1) {
                            i = 4;
                        } else if (b2 == 3) {
                            i = 6;
                        } else {
                            i = 7;
                            if (b2 != 5) {
                                if (b2 == 7) {
                                    i = 8;
                                } else {
                                    i = 5;
                                }
                            }
                        }
                    }
                }
                try {
                    SQLiteCursor queryFinalized = gw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE type = " + i + " ORDER BY date DESC", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    while (queryFinalized.next()) {
                        if (!queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                            TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                arrayList.add(TLdeserialize);
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                    ol.d3(new yv6(gw6Var, z, arrayList, b2));
                    return;
                } catch (Throwable th) {
                    gw6Var.getMessagesStorage().p(th, true);
                    return;
                }
            case 1:
                ((ri8) obj).a.b.M2(b2, z);
                return;
            default:
                n1a n1aVar = (n1a) obj;
                n1aVar.o = null;
                n1aVar.c(b2, z, true);
                return;
        }
    }

    public sv6(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
