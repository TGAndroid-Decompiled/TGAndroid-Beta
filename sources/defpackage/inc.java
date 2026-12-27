package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class inc extends TLObject {
    public int count;
    public ArrayList<t7c> positions;

    @Override
    public final String getName() {
        return "messages.searchResultsPositions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.positions = Vector.deserialize(inputSerializedData, new fjc((byte) 17), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1404185519);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.positions);
    }
}
