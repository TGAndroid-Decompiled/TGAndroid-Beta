package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class tcd extends scd {
    public long hash2;
    public ArrayList<TLRPC.StickerSet> sets = new ArrayList<>();

    @Override
    public final String getName() {
        return "messages.allStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash2 = inputSerializedData.readInt64(z);
        this.sets = Vector.deserialize(inputSerializedData, new u9d((byte) 16), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-843329861);
        outputSerializedData.writeInt64(this.hash2);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
