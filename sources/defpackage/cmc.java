package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class cmc extends bmc {
    public long hash;
    public ArrayList<TLRPC.StickerSetCovered> sets;

    @Override
    public final String getName() {
        return "messages.foundStickerSets";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.sets = Vector.deserialize(inputSerializedData, new fjc((byte) 7), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1963942446);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
