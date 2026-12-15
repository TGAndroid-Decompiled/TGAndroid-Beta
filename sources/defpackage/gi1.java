package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class gi1 implements RequestDelegate {
    public final byte a;
    public final cnc b;

    public gi1(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChannelParticipant channelParticipant;
        byte b = this.a;
        final cnc cncVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new hi1(tLObject, cncVar, tL_error));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipant) {
                    channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                } else {
                    channelParticipant = null;
                }
                cncVar.a(channelParticipant);
                return;
            case 2:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        cnc cncVar2 = cncVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_account.paidMessagesRevenue) {
                                    cncVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    return;
                                } else {
                                    cncVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sy6.d0(ilc.t0).M1(tL_messages_stickerSet, true);
                                    if (!sy6.d0(ilc.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        sy6.d0(ilc.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                cncVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        cnc cncVar2 = cncVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_account.paidMessagesRevenue) {
                                    cncVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    return;
                                } else {
                                    cncVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sy6.d0(ilc.t0).M1(tL_messages_stickerSet, true);
                                    if (!sy6.d0(ilc.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        sy6.d0(ilc.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                cncVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
