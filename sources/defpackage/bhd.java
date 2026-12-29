package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class bhd extends TLObject {
    public ArrayList<qoc> result;

    @Override
    public final String getName() {
        return "messages.translatedRichMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.result = Vector.deserialize(inputSerializedData, new bgd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1107532175);
        Vector.serialize(outputSerializedData, this.result);
    }
}
