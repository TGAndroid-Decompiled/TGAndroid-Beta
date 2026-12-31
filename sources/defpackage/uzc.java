package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class uzc extends szc {
    public ArrayList<qzc> packs = new ArrayList<>();
    public ArrayList<pzc> keywords = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    @Override
    public final String getName() {
        return "stickerSetFullCovered";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.packs = Vector.deserialize(inputSerializedData, new zgc((byte) 16), z);
        this.keywords = Vector.deserialize(inputSerializedData, new zgc((byte) 17), z);
        this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1087454222);
        this.set.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.keywords);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
