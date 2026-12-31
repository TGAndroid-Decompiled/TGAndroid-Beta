package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class trc extends TLObject {
    private int flags;
    public boolean part;
    public boolean rtl;
    public ArrayList<wjc> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static trc a(InputSerializedData inputSerializedData, int i, boolean z) {
        trc trcVar;
        if (-1158439541 != i) {
            trcVar = null;
        } else {
            trcVar = new trc();
        }
        return (trc) TLObject.TLdeserialize("richMessage", trcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "richMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.rtl = TLObject.hasFlag(readInt32, 1);
        this.part = TLObject.hasFlag(this.flags, 2);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
        this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1158439541);
        int flag = TLObject.setFlag(this.flags, 1, this.rtl);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.part);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.blocks);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
