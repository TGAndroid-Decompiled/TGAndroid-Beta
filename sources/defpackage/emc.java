package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class emc extends dmc {
    private int flags;

    @Override
    public final String getName() {
        return "phoneConnection";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.tcp = TLObject.hasFlag(readInt32, 1);
        this.id = inputSerializedData.readInt64(z);
        this.ip = inputSerializedData.readString(z);
        this.ipv6 = inputSerializedData.readString(z);
        this.port = inputSerializedData.readInt32(z);
        this.peer_tag = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1665063993);
        int flag = TLObject.setFlag(this.flags, 1, this.tcp);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.ip);
        outputSerializedData.writeString(this.ipv6);
        outputSerializedData.writeInt32(this.port);
        outputSerializedData.writeByteArray(this.peer_tag);
    }
}
