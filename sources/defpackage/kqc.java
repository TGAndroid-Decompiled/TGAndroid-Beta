package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class kqc extends jqc {
    public int count;
    public ArrayList<TLRPC.Document> documents;

    @Override
    public final String getName() {
        return "users.savedMusic";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.documents = Vector.deserialize(inputSerializedData, new akd((byte) 24), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(883094167);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
