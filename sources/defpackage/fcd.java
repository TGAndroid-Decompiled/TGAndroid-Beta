package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class fcd extends ecd {
    public int flags;
    public long hash;
    public int next_offset;
    public ArrayList<TLRPC.Document> stickers;

    @Override
    public final String getName() {
        return "messages.foundStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.next_offset = inputSerializedData.readInt32(z);
        }
        this.hash = inputSerializedData.readInt64(z);
        this.stickers = Vector.deserialize(inputSerializedData, new wbe((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2100698480);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.next_offset);
        }
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.stickers);
    }
}
