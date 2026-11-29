package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class uh1 implements RequestDelegate {
    public final byte a;
    public final rfc b;

    public uh1(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChannelParticipant channelParticipant;
        byte b = this.a;
        final rfc rfcVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new vh1(tLObject, rfcVar, tL_error));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipant) {
                    channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                } else {
                    channelParticipant = null;
                }
                rfcVar.a(channelParticipant);
                return;
            case 2:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        rfc rfcVar2 = rfcVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_account.paidMessagesRevenue) {
                                    rfcVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    return;
                                } else {
                                    rfcVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    iu6.d0(aec.t0).M1(tL_messages_stickerSet, true);
                                    if (!iu6.d0(aec.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        iu6.d0(aec.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                rfcVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        rfc rfcVar2 = rfcVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_account.paidMessagesRevenue) {
                                    rfcVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    return;
                                } else {
                                    rfcVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    iu6.d0(aec.t0).M1(tL_messages_stickerSet, true);
                                    if (!iu6.d0(aec.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        iu6.d0(aec.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                rfcVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
