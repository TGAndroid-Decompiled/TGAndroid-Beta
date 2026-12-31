package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class pwb extends owb {
    public ArrayList<Long> document_id = new ArrayList<>();
    public long hash;

    @Override
    public final String getName() {
        return "emojiList";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.document_id = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2048790993);
        outputSerializedData.writeInt64(this.hash);
        Vector.serializeLong(outputSerializedData, this.document_id);
    }
}
