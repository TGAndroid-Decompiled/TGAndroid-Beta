package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sj1 implements RequestDelegate {
    public final byte a;
    public final qhe b;

    public sj1(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChannelParticipant channelParticipant;
        byte b = this.a;
        final qhe qheVar = this.b;
        switch (b) {
            case 0:
                an.h3(new tj1(tLObject, qheVar, tL_error));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipant) {
                    channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                } else {
                    channelParticipant = null;
                }
                qheVar.a(channelParticipant);
                return;
            case 2:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        qhe qheVar2 = qheVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof ehc) {
                                    qheVar2.a(Long.valueOf(((ehc) tLObject2).stars_amount));
                                    return;
                                } else {
                                    qheVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    q57.e0(mfe.w0).N1(tL_messages_stickerSet, true);
                                    if (!q57.e0(mfe.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        q57.e0(mfe.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                qheVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        qhe qheVar2 = qheVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof ehc) {
                                    qheVar2.a(Long.valueOf(((ehc) tLObject2).stars_amount));
                                    return;
                                } else {
                                    qheVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    q57.e0(mfe.w0).N1(tL_messages_stickerSet, true);
                                    if (!q57.e0(mfe.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        q57.e0(mfe.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                qheVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
