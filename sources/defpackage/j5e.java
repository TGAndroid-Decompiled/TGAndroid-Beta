package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class j5e extends TLMethod {
    public boolean attached;
    private int flags;
    public y5c id;
    public boolean unsave;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "messages.saveRecentSticker";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(958863608);
        int flag = TLObject.setFlag(this.flags, 1, this.attached);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.unsave);
    }
}
