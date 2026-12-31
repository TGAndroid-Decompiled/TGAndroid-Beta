package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class th1 implements RequestDelegate {
    public final byte a;
    public final yjf b;

    public th1(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        TLRPC.ChannelParticipant channelParticipant;
        byte b = this.a;
        final yjf yjfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new uh1(tLObject, yjfVar, jxbVar));
                return;
            case 1:
                if (tLObject instanceof ghd) {
                    channelParticipant = ((ghd) tLObject).participant;
                } else {
                    channelParticipant = null;
                }
                yjfVar.a(channelParticipant);
                return;
            case 2:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        yjf yjfVar2 = yjfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof ied) {
                                    yjfVar2.a(Long.valueOf(((ied) tLObject2).stars_amount));
                                    return;
                                } else {
                                    yjfVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    z = true;
                                    cw6.e0(zhf.w0).N1(dpdVar, true);
                                    if (!cw6.e0(zhf.w0).E0(dpdVar.set.id, true)) {
                                        cw6.e0(zhf.w0).j2(null, dpdVar, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                yjfVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        yjf yjfVar2 = yjfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof ied) {
                                    yjfVar2.a(Long.valueOf(((ied) tLObject2).stars_amount));
                                    return;
                                } else {
                                    yjfVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    z = true;
                                    cw6.e0(zhf.w0).N1(dpdVar, true);
                                    if (!cw6.e0(zhf.w0).E0(dpdVar.set.id, true)) {
                                        cw6.e0(zhf.w0).j2(null, dpdVar, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                yjfVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
