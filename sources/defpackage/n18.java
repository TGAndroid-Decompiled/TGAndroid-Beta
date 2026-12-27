package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n18 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final qhe c;

    public n18(int i, qhe qheVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = qheVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qhe qheVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        i3c i3cVar;
                        boolean z;
                        byte b2 = r4;
                        qhe qheVar2 = qheVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof tjc) {
                                    i3cVar = p18.p((tjc) tLObject2);
                                } else {
                                    i3cVar = null;
                                }
                                p18.a(i2, i3cVar);
                                if (i3cVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                qheVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof i3c;
                                if (z2) {
                                    p18.a(i2, (i3c) tLObject2);
                                }
                                if (qheVar2 != null) {
                                    qheVar2.a(Boolean.valueOf(z2));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        i3c i3cVar;
                        boolean z;
                        byte b2 = r4;
                        qhe qheVar2 = qheVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof tjc) {
                                    i3cVar = p18.p((tjc) tLObject2);
                                } else {
                                    i3cVar = null;
                                }
                                p18.a(i2, i3cVar);
                                if (i3cVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                qheVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof i3c;
                                if (z2) {
                                    p18.a(i2, (i3c) tLObject2);
                                }
                                if (qheVar2 != null) {
                                    qheVar2.a(Boolean.valueOf(z2));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
