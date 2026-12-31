package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class tad extends TLObject {
    public ArrayList<wad> events = new ArrayList<>();

    @Override
    public final String getName() {
        return "videoMessageDisplayMetadata";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.events = Vector.deserialize(inputSerializedData, new zgc((byte) 29), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-735180565);
        Vector.serialize(outputSerializedData, this.events);
    }
}
