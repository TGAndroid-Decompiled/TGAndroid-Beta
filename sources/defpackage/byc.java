package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class byc extends rvc {
    public ArrayList<byte[]> blocks;
    public y6c call;
    public int next_offset;
    public int sub_chain_id;

    @Override
    public final String getName() {
        return "updateGroupCallChainBlocks";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = y6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.sub_chain_id = inputSerializedData.readInt32(z);
        this.blocks = Vector.deserializeByteArray(inputSerializedData, z);
        this.next_offset = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1535694705);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.sub_chain_id);
        Vector.serializeByteArray(outputSerializedData, this.blocks);
        outputSerializedData.writeInt32(this.next_offset);
    }
}
