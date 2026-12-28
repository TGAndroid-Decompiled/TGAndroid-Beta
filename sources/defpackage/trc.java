package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class trc extends rrc {
    public static final int constructor = 1087454222;
    public ArrayList<qrc> packs = new ArrayList<>();
    public ArrayList<prc> keywords = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    @Override
    public String getName() {
        return "stickerSetFullCovered";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = TLRPC.StickerSet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.packs = Vector.deserialize(inputSerializedData, new wbe((byte) 24), z);
        this.keywords = Vector.deserialize(inputSerializedData, new wbe((byte) 25), z);
        this.documents = Vector.deserialize(inputSerializedData, new wbe((byte) 11), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1087454222);
        this.set.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.keywords);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
