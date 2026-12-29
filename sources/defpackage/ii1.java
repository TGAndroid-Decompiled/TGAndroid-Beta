package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ii1 implements RequestDelegate {
    public final byte a;
    public final ubf b;

    public ii1(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChannelParticipant channelParticipant;
        byte b = this.a;
        final ubf ubfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new ji1(tLObject, ubfVar, tL_error));
                return;
            case 1:
                if (tLObject instanceof e9d) {
                    channelParticipant = ((e9d) tLObject).participant;
                } else {
                    channelParticipant = null;
                }
                ubfVar.a(channelParticipant);
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z;
                        byte b2 = r3;
                        ubf ubfVar2 = ubfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof g6d) {
                                    ubfVar2.a(Long.valueOf(((g6d) tLObject2).stars_amount));
                                    return;
                                } else {
                                    ubfVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    zz6.e0(t9f.w0).N1(tL_messages_stickerSet, true);
                                    if (!zz6.e0(t9f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        zz6.e0(t9f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                ubfVar2.a(Boolean.valueOf(z));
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
                        ubf ubfVar2 = ubfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof g6d) {
                                    ubfVar2.a(Long.valueOf(((g6d) tLObject2).stars_amount));
                                    return;
                                } else {
                                    ubfVar2.a(0L);
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    zz6.e0(t9f.w0).N1(tL_messages_stickerSet, true);
                                    if (!zz6.e0(t9f.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        zz6.e0(t9f.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                ubfVar2.a(Boolean.valueOf(z));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
