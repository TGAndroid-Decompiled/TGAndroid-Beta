package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class v3c extends q3c {
    public boolean big;
    private int flags;
    public p5c peer;
    public long photo_id;

    @Override
    public final String getName() {
        return "inputPeerPhotoFileLocation";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.big = TLObject.hasFlag(readInt32, 1);
        this.peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.photo_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(925204121);
        int flag = TLObject.setFlag(this.flags, 1, this.big);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.photo_id);
    }
}
