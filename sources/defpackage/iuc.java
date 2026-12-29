package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class iuc extends TLObject {
    public ArrayList<Long> documents = new ArrayList<>();
    public String emoticon;

    public static iuc a(InputSerializedData inputSerializedData, int i, boolean z) {
        iuc iucVar;
        if (313694676 != i) {
            iucVar = null;
        } else {
            iucVar = new iuc();
        }
        return (iuc) TLObject.TLdeserialize("stickerPack", iucVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickerPack";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
        this.documents = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(313694676);
        outputSerializedData.writeString(this.emoticon);
        Vector.serializeLong(outputSerializedData, this.documents);
    }
}
