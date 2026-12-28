package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hu7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final d8f c;

    public hu7(int i, d8f d8fVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = d8fVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d8f d8fVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        m0c m0cVar;
                        boolean z;
                        byte b2 = r4;
                        d8f d8fVar2 = d8fVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof w7d) {
                                    m0cVar = ju7.p((w7d) tLObject2);
                                } else {
                                    m0cVar = null;
                                }
                                ju7.a(i2, m0cVar);
                                if (m0cVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                d8fVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof m0c;
                                if (z2) {
                                    ju7.a(i2, (m0c) tLObject2);
                                }
                                if (d8fVar2 != null) {
                                    d8fVar2.a(Boolean.valueOf(z2));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        m0c m0cVar;
                        boolean z;
                        byte b2 = r4;
                        d8f d8fVar2 = d8fVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof w7d) {
                                    m0cVar = ju7.p((w7d) tLObject2);
                                } else {
                                    m0cVar = null;
                                }
                                ju7.a(i2, m0cVar);
                                if (m0cVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                d8fVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof m0c;
                                if (z2) {
                                    ju7.a(i2, (m0c) tLObject2);
                                }
                                if (d8fVar2 != null) {
                                    d8fVar2.a(Boolean.valueOf(z2));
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
