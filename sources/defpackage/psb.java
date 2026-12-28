package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class psb extends esb {
    public TLRPC.Photo new_photo;
    public TLRPC.Photo prev_photo;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangePhoto";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1129042607);
        this.prev_photo.serializeToStream(outputSerializedData);
        this.new_photo.serializeToStream(outputSerializedData);
    }
}
