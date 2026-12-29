package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pv7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final ubf c;

    public pv7(int i, ubf ubfVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = ubfVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ubf ubfVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        d3c d3cVar;
                        boolean z;
                        byte b2 = r4;
                        ubf ubfVar2 = ubfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof qad) {
                                    d3cVar = rv7.p((qad) tLObject2);
                                } else {
                                    d3cVar = null;
                                }
                                rv7.a(i2, d3cVar);
                                if (d3cVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ubfVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof d3c;
                                if (z2) {
                                    rv7.a(i2, (d3c) tLObject2);
                                }
                                if (ubfVar2 != null) {
                                    ubfVar2.a(Boolean.valueOf(z2));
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
                        d3c d3cVar;
                        boolean z;
                        byte b2 = r4;
                        ubf ubfVar2 = ubfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof qad) {
                                    d3cVar = rv7.p((qad) tLObject2);
                                } else {
                                    d3cVar = null;
                                }
                                rv7.a(i2, d3cVar);
                                if (d3cVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ubfVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof d3c;
                                if (z2) {
                                    rv7.a(i2, (d3c) tLObject2);
                                }
                                if (ubfVar2 != null) {
                                    ubfVar2.a(Boolean.valueOf(z2));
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
