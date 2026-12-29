package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rsd extends TLMethod {
    public sbc bot;
    public TLRPC.TL_textWithEntities custom_description;
    public boolean enabled;
    private int flags;
    public g8c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "bots.setCustomVerification";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-191600809);
        int flag = TLObject.setFlag(this.flags, 2, this.enabled);
        this.flags = flag;
        boolean z2 = false;
        if (this.bot != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.custom_description != null) {
            z2 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.custom_description.serializeToStream(outputSerializedData);
        }
    }
}
