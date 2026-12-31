package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class gr7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final yjf c;

    public gr7(int i, yjf yjfVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = yjfVar;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final yjf yjfVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        ayb aybVar;
                        boolean z;
                        byte b2 = r4;
                        yjf yjfVar2 = yjfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof tid) {
                                    aybVar = ir7.p((tid) tLObject2);
                                } else {
                                    aybVar = null;
                                }
                                ir7.a(i2, aybVar);
                                if (aybVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                yjfVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof ayb;
                                if (z2) {
                                    ir7.a(i2, (ayb) tLObject2);
                                }
                                if (yjfVar2 != null) {
                                    yjfVar2.a(Boolean.valueOf(z2));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        ayb aybVar;
                        boolean z;
                        byte b2 = r4;
                        yjf yjfVar2 = yjfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof tid) {
                                    aybVar = ir7.p((tid) tLObject2);
                                } else {
                                    aybVar = null;
                                }
                                ir7.a(i2, aybVar);
                                if (aybVar != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                yjfVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof ayb;
                                if (z2) {
                                    ir7.a(i2, (ayb) tLObject2);
                                }
                                if (yjfVar2 != null) {
                                    yjfVar2.a(Boolean.valueOf(z2));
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
