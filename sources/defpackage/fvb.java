package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class fvb extends mub {
    public TLRPC.TL_chatBannedRights new_banned_rights;
    public TLRPC.TL_chatBannedRights prev_banned_rights;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionDefaultBannedRights";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(771095562);
        this.prev_banned_rights.serializeToStream(outputSerializedData);
        this.new_banned_rights.serializeToStream(outputSerializedData);
    }
}
