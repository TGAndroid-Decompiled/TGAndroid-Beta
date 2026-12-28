package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hi1 implements RequestDelegate {
    public final byte a;
    public final d8f b;

    public hi1(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChannelParticipant channelParticipant;
        byte b = this.a;
        final d8f d8fVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new ii1(tLObject, d8fVar, tL_error));
                return;
            case 1:
                if (tLObject instanceof k6d) {
                    channelParticipant = ((k6d) tLObject).participant;
                } else {
                    channelParticipant = null;
                }
                d8fVar.a(channelParticipant);
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        d8f d8fVar2 = d8fVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof m3d) {
                                    d8fVar2.a(Long.valueOf(((m3d) tLObject2).stars_amount));
                                    return;
                                } else {
                                    d8fVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sy6.e0(b6f.w0).N1(tL_messages_stickerSet, true);
                                    if (!sy6.e0(b6f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        sy6.e0(b6f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                d8fVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        d8f d8fVar2 = d8fVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof m3d) {
                                    d8fVar2.a(Long.valueOf(((m3d) tLObject2).stars_amount));
                                    return;
                                } else {
                                    d8fVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sy6.e0(b6f.w0).N1(tL_messages_stickerSet, true);
                                    if (!sy6.e0(b6f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        sy6.e0(b6f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                d8fVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
