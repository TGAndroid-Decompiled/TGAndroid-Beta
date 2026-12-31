package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class bdd extends ucd {
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();
    public d1d settings;

    @Override
    public final String getName() {
        return "webPageAttributeTheme";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.settings = d1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1421174295);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.documents);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.settings.serializeToStream(outputSerializedData);
        }
    }
}
