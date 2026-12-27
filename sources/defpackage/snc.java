package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class snc extends TLObject {
    public ArrayList<r7c> result;

    @Override
    public final String getName() {
        return "messages.translatedRichMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.result = Vector.deserialize(inputSerializedData, new fjc((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1107532175);
        Vector.serialize(outputSerializedData, this.result);
    }
}
